package fm1;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import rg0.j1;

/* loaded from: classes9.dex */
public class c0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public List f231655d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f231656e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f231657f;

    /* renamed from: g, reason: collision with root package name */
    public final q3 f231658g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f231659h;

    public c0() {
        ArrayList arrayList = new ArrayList();
        this.f231656e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f231657f = arrayList2;
        this.f231658g = new q3();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f231659h = linkedHashMap;
        j1.n().f345592b.a(1078, this);
        arrayList.clear();
        arrayList2.clear();
        linkedHashMap.clear();
    }

    public final void a(String str) {
        m2.j("MicroMsg.CardMarkCodeMgr", "cancelUnmark()", null);
        ArrayList arrayList = this.f231657f;
        if (arrayList.contains(str)) {
            arrayList.remove(str);
            m2.j("MicroMsg.CardMarkCodeMgr", "remove unmark card id in mUnMarkList. card is " + str, null);
        }
        HashMap map = this.f231659h;
        if (map.containsKey(str)) {
            m2.j("MicroMsg.CardMarkCodeMgr", "remove unmark card mask id in mId2Runner. card is " + str, null);
            Runnable runnable = (Runnable) map.get(str);
            map.remove(str);
            this.f231658g.removeCallbacks(runnable);
        }
    }

    public void b(String str, int i16, int i17, int i18) {
        m2.j("MicroMsg.CardMarkCodeMgr", "doMarkCode()", null);
        a(str);
        ArrayList arrayList = this.f231656e;
        if (!arrayList.contains(str)) {
            arrayList.add(str);
        }
        c(str, i16, i17, i18);
    }

    public final void c(String str, int i16, int i17, int i18) {
        if (TextUtils.isEmpty(str)) {
            m2.j("MicroMsg.CardMarkCodeMgr", "card_id is empty, don't call NetSceneMarkShareCard cgi", null);
            return;
        }
        m2.j("MicroMsg.CardMarkCodeMgr", "doMarkNetscene()", null);
        j1.n().f345592b.g(new om1.d(str, i16, i17, i18));
    }

    public void d(String str, int i16, int i17, int i18) {
        m2.j("MicroMsg.CardMarkCodeMgr", "doUnmarkCode()", null);
        a(str);
        this.f231657f.add(str);
        z zVar = new z(this, str, i16, i17, i18);
        this.f231658g.postDelayed(zVar, x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).a().b(1, "ShareCard", "UnMarkDelay"), 0) * 1000);
        this.f231659h.put(str, zVar);
        m2.j("MicroMsg.CardMarkCodeMgr", "add unmark card mask id in mId2Runner. card is " + str + " system.time:" + System.currentTimeMillis(), null);
    }

    public final void e(String str) {
        m2.j("MicroMsg.CardMarkCodeMgr", "removeId()", null);
        ArrayList arrayList = this.f231656e;
        boolean zContains = arrayList.contains(str);
        ArrayList arrayList2 = this.f231657f;
        if (zContains && !arrayList2.contains(str)) {
            arrayList.remove(str);
            m2.j("MicroMsg.CardMarkCodeMgr", "remove mark card id in mMarkList. card is " + str, null);
        }
        if (arrayList.contains(str) || !arrayList2.contains(str)) {
            return;
        }
        arrayList2.remove(str);
        HashMap map = this.f231659h;
        Runnable runnable = (Runnable) map.get(str);
        map.remove(str);
        this.f231658g.removeCallbacks(runnable);
        m2.j("MicroMsg.CardMarkCodeMgr", "remove unmark card id in mUnMarkList. card is " + str, null);
        m2.j("MicroMsg.CardMarkCodeMgr", "remove unmark card mask id in mId2Runner. card is " + str, null);
    }

    public void f(a0 a0Var) {
        a0 a0Var2;
        if (this.f231655d == null || a0Var == null) {
            return;
        }
        for (int i16 = 0; i16 < this.f231655d.size(); i16++) {
            WeakReference weakReference = (WeakReference) this.f231655d.get(i16);
            if (weakReference != null && (a0Var2 = (a0) weakReference.get()) != null && a0Var2.equals(a0Var)) {
                this.f231655d.remove(weakReference);
                return;
            }
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        a0 a0Var;
        a0 a0Var2;
        m2.j("MicroMsg.CardMarkCodeMgr", "onSceneEnd, errType = " + i16 + " errCode = " + i17, null);
        int i18 = 0;
        ArrayList arrayList = this.f231657f;
        ArrayList arrayList2 = this.f231656e;
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof om1.d) {
                om1.d dVar = (om1.d) n1Var;
                m2.j("MicroMsg.CardMarkCodeMgr", "onSceneEnd, markFail original_card_id = " + dVar.f320860n, null);
                m2.j("MicroMsg.CardMarkCodeMgr", "onMarkFail()", null);
                List list = this.f231655d;
                String str2 = dVar.f320860n;
                if (list != null) {
                    if (!arrayList2.contains(str2) || arrayList.contains(str2)) {
                        m2.j("MicroMsg.CardMarkCodeMgr", "markSuccess the card is not in mark list", null);
                    } else {
                        while (i18 < ((ArrayList) this.f231655d).size()) {
                            WeakReference weakReference = (WeakReference) ((ArrayList) this.f231655d).get(i18);
                            if (weakReference != null && (a0Var = (a0) weakReference.get()) != null) {
                                a0Var.N2(str2, null, str);
                            }
                            i18++;
                        }
                    }
                }
                e(str2);
                return;
            }
            return;
        }
        if (n1Var instanceof om1.d) {
            om1.d dVar2 = (om1.d) n1Var;
            b0 b0Var = new b0();
            b0Var.f231645a = dVar2.f320855f;
            b0Var.f231646b = dVar2.f320856g;
            b0Var.f231647c = dVar2.f320857h;
            b0Var.f231648d = dVar2.f320858i;
            b0Var.f231649e = dVar2.f320859m;
            StringBuilder sb6 = new StringBuilder("onSceneEnd, markSuccess original_card_id = ");
            String str3 = dVar2.f320860n;
            sb6.append(str3);
            m2.j("MicroMsg.CardMarkCodeMgr", sb6.toString(), null);
            m2.j("MicroMsg.CardMarkCodeMgr", "mark_user:" + b0Var.f231645a + " mark_succ:" + b0Var.f231646b + " mark_card_id:" + b0Var.f231647c + " expire_time:" + b0Var.f231648d + " pay_qrcode_wording:" + b0Var.f231649e, null);
            m2.j("MicroMsg.CardMarkCodeMgr", "markSuccess()", null);
            if (this.f231655d != null) {
                if (arrayList2.contains(str3) || arrayList.contains(str3)) {
                    while (i18 < ((ArrayList) this.f231655d).size()) {
                        WeakReference weakReference2 = (WeakReference) ((ArrayList) this.f231655d).get(i18);
                        if (weakReference2 != null && (a0Var2 = (a0) weakReference2.get()) != null) {
                            if (arrayList2.contains(str3)) {
                                a0Var2.i4(str3, b0Var);
                            } else if (arrayList.contains(str3)) {
                                a0Var2.q3(str3, b0Var);
                            }
                        }
                        i18++;
                    }
                } else {
                    m2.j("MicroMsg.CardMarkCodeMgr", "markSuccess the card id is not in mark list and un mark list.", null);
                }
            }
            e(str3);
        }
    }
}
