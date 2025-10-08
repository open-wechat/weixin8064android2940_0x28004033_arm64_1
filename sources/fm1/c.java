package fm1;

import android.database.Cursor;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.fs;

/* loaded from: classes8.dex */
public class c implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public final List f231651e;

    /* renamed from: f */
    public final List f231652f;

    /* renamed from: g */
    public gm1.a0 f231653g;

    /* renamed from: d */
    public final byte[] f231650d = new byte[0];

    /* renamed from: h */
    public List f231654h = new ArrayList();

    public c() {
        gm1.s0 s0VarNa = gm1.t0.Na();
        s0VarNa.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = s0VarNa.f254511d.a("select * from PendingCardId where retryCount < 10", null, 2);
        while (cursorA.moveToNext()) {
            gm1.r0 r0Var = new gm1.r0();
            r0Var.convertFrom(cursorA);
            arrayList.add(r0Var);
        }
        cursorA.close();
        arrayList.size();
        this.f231651e = arrayList;
        this.f231652f = new ArrayList();
        m2.j("MicroMsg.BatchGetCardMgr", "<init>, init pending list size = %d", Integer.valueOf(arrayList.size()));
        j1.n().f345592b.a(1074, this);
    }

    public void a(int i16) {
        j1.n().f345592b.g(new gm1.e0(1, i16));
    }

    public void b() {
        List list = this.f231651e;
        if (((ArrayList) list).size() == 0) {
            m2.j("MicroMsg.BatchGetCardMgr", "getNow, no pending cardinfo ,no need to get", null);
            return;
        }
        if (this.f231653g != null) {
            m2.j("MicroMsg.BatchGetCardMgr", "getNow, already doing scene, not trigger now", null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        if (((ArrayList) list).size() <= 10) {
            linkedList.addAll(list);
        } else {
            linkedList.addAll(((ArrayList) list).subList(0, 10));
        }
        this.f231653g = new gm1.a0(linkedList);
        j1.n().f345592b.g(this.f231653g);
    }

    public void c(fs fsVar) {
        if (fsVar == null) {
            m2.e("MicroMsg.BatchGetCardMgr", "push fail, CardUserItem is null", null);
            return;
        }
        CardInfo cardInfoG0 = gm1.t0.Ka().G0("" + fsVar.f399341d);
        Object[] objArr = new Object[3];
        objArr[0] = fsVar.f399341d;
        objArr[1] = Long.valueOf(cardInfoG0 == null ? 0L : cardInfoG0.field_updateSeq);
        objArr[2] = Long.valueOf(fsVar.f399342e);
        m2.j("MicroMsg.BatchGetCardMgr", "pushCardUserItem, cardUserId = %s, localSeq = %d, svrSeq = %d", objArr);
        if (cardInfoG0 != null && cardInfoG0.field_updateSeq == fsVar.f399342e) {
            m2.e("MicroMsg.BatchGetCardMgr", "push CardUserItem fail, card.field_updateSeq == item.UpdateSequence", null);
            return;
        }
        gm1.r0 r0Var = new gm1.r0();
        r0Var.field_cardUserId = fsVar.f399341d;
        synchronized (this.f231650d) {
            if (((ArrayList) this.f231651e).contains(r0Var)) {
                return;
            }
            if (((ArrayList) this.f231652f).contains(r0Var)) {
                return;
            }
            ((ArrayList) this.f231651e).add(r0Var);
            m2.j("MicroMsg.BatchGetCardMgr", "pushCardUserItem, insertRet = %b", Boolean.valueOf(gm1.t0.Na().insert(r0Var)));
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        cm1.l lVar;
        m2.j("MicroMsg.BatchGetCardMgr", "onSceneEnd, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f231653g = null;
        LinkedList<gm1.r0> linkedList = ((gm1.a0) n1Var).f254379g;
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.BatchGetCardMgr", "onSceneEnd fail, stop batch get, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
            synchronized (this.f231650d) {
                if (linkedList != null) {
                    if (linkedList.size() > 0) {
                        ((ArrayList) this.f231651e).removeAll(linkedList);
                        ((ArrayList) this.f231652f).addAll(linkedList);
                    }
                }
            }
            gm1.s0 s0VarNa = gm1.t0.Na();
            s0VarNa.getClass();
            if (linkedList == null || linkedList.size() == 0) {
                m2.e("MicroMsg.PendingCardIdInfoStorage", "increaseRetryCount fail, list is empty", null);
                return;
            }
            for (gm1.r0 r0Var : linkedList) {
                if (r0Var != null) {
                    r0Var.field_retryCount++;
                    s0VarNa.update(r0Var, new String[0]);
                }
            }
            return;
        }
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(linkedList == null ? 0 : linkedList.size());
        m2.j("MicroMsg.BatchGetCardMgr", "onSceneEnd, batch get succ, remove succ id list, size = %d", objArr);
        if (linkedList != null) {
            synchronized (this.f231650d) {
                ((ArrayList) this.f231651e).removeAll(linkedList);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = j1.u().f345459f.b(Thread.currentThread().getId());
        gm1.s0 s0VarNa2 = gm1.t0.Na();
        s0VarNa2.getClass();
        if (linkedList == null || linkedList.size() == 0) {
            m2.e("MicroMsg.PendingCardIdInfoStorage", "deleteList fail, list is empty", null);
        } else {
            for (gm1.r0 r0Var2 : linkedList) {
                if (r0Var2 != null) {
                    s0VarNa2.delete(r0Var2, new String[0]);
                }
            }
        }
        j1.u().f345459f.h(jB);
        m2.j("MicroMsg.BatchGetCardMgr", "onSceneEnd do transaction use time %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        b();
        if (this.f231654h == null) {
            return;
        }
        for (int i18 = 0; i18 < ((ArrayList) this.f231654h).size(); i18++) {
            WeakReference weakReference = (WeakReference) ((ArrayList) this.f231654h).get(i18);
            if (weakReference != null && (lVar = (cm1.l) weakReference.get()) != null) {
                lVar.X0();
            }
        }
    }
}
