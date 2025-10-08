package cp3;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import r53.i3;
import rg0.j1;
import wq4.b4;
import wq4.ym3;

/* loaded from: classes7.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ym3 f205224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f205225e;

    public d(ym3 ym3Var, LinkedList linkedList) {
        this.f205224d = ym3Var;
        this.f205225e = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map;
        i8 i8Var;
        f0 f0Var;
        ym3 ym3Var = this.f205224d;
        f fVar = new f(ym3Var);
        fVar.f205228b = 0;
        LinkedList linkedList = fVar.f205229c;
        LinkedList linkedList2 = this.f205225e;
        linkedList.addAll(linkedList2);
        fVar.f205231e = ym3Var.f415330g - 1;
        Iterator it = linkedList2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = fVar.f205230d;
            if (!zHasNext) {
                break;
            }
            i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(ym3Var.f415331h, ((b4) it.next()).f395294r);
            if (i8VarH2.getMsgId() != 0) {
                map.put(Long.valueOf(i8VarH2.P0()), i8VarH2);
            }
        }
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        String str = ym3Var.f415331h;
        long j16 = ym3Var.f415330g;
        k8VarKa.getClass();
        if (x8.K0(str)) {
            i8Var = null;
        } else {
            Cursor cursorA = k8VarKa.f183579r.a("select * from message where" + k8VarKa.Ba(str) + " and createTime < " + j16 + " order by createTime DESC LIMIT 1 ", null, 0);
            if (cursorA == null) {
                m2.e("MicroMsg.MsgInfoStorage", "getBeforeMsgq failed " + str, null);
            } else if (cursorA.moveToFirst()) {
                i8Var = new i8();
                i8Var.convertFrom(cursorA);
                cursorA.close();
            } else {
                cursorA.close();
            }
            i8Var = null;
        }
        if (i8Var != null) {
            fVar.f205232f = i8Var.getCreateTime();
            m2.j("MicroMsg.selectRecord.HistoryRecordUnPackMsgLogic", "getBeforeMsg talker:" + ym3Var.f415331h + ", msgCreateTime:" + ym3Var.f415330g + ", msgMinCreateTime:" + fVar.f205232f + ", msgMaxCreateTime:" + fVar.f205231e + " existSize:" + map.size() + " lastContent:" + i8Var.j(), null);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            fVar.f205232f = ((com.tencent.mm.storage.b4) ((u1) ((i3) j1.s(i3.class))).ma()).e0(ym3Var.f415331h);
            m2.j("MicroMsg.selectRecord.HistoryRecordUnPackMsgLogic", "no before msg, talker:" + ym3Var.f415331h + ", createTime:" + ym3Var.f415330g + ", msgMinCreateTime:" + fVar.f205232f + ", msgMaxCreateTime:" + fVar.f205231e + " existSize:" + map.size(), null);
        }
        j1.e().j(new c(fVar));
    }
}
