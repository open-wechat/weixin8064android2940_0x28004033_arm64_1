package s72;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.LinkedList;
import nt0.kc;
import wq4.g21;
import wq4.ku1;

/* loaded from: classes2.dex */
public final class r1 extends u42.c implements u42.h {

    /* renamed from: e */
    public ViewGroup f353276e;

    /* renamed from: f */
    public kotlinx.coroutines.q2 f353277f;

    /* renamed from: g */
    public int f353278g;

    /* renamed from: h */
    public boolean f353279h;

    /* renamed from: i */
    public boolean f353280i;

    /* renamed from: m */
    public int f353281m;

    /* renamed from: n */
    public final ArrayList f353282n;

    /* renamed from: o */
    public String f353283o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353278g = -1;
        this.f353281m = 1;
        this.f353282n = new ArrayList();
        this.f353283o = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object M3(s72.r1 r11, android.view.View r12, android.view.View r13, android.view.ViewGroup r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.r1.M3(s72.r1, android.view.View, android.view.View, android.view.ViewGroup, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0104  */
    @Override // u42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D3() {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.r1.D3():void");
    }

    @Override // u42.c
    public void I3() {
        kotlinx.coroutines.q2 q2Var = this.f353277f;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        ViewGroup viewGroup = this.f353276e;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.f353276e = null;
        this.f353279h = false;
        this.f353280i = false;
        this.f353281m = 1;
        this.f353282n.clear();
        this.f353278g = -1;
    }

    public final k1 N3() {
        k1 k1Var;
        ku1 ku1Var;
        synchronized (this.f353282n) {
            ArrayList arrayList = this.f353282n;
            if (arrayList.size() > 1) {
                ph5.g0.t(arrayList, new l1());
            }
            k1Var = this.f353280i ? (k1) ph5.h0.D(this.f353282n) : (k1) ph5.n0.i0(this.f353282n);
            String string = (k1Var == null || (ku1Var = k1Var.f353070a) == null) ? null : ku1Var.getString(2);
            if (string == null) {
                string = "";
            }
            this.f353283o = string;
        }
        return k1Var;
    }

    public final void O3() {
        kotlinx.coroutines.q2 q2Var = this.f353277f;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.x0 x0Var = this.f369882d.f369888g;
        this.f353277f = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new q1(this, null), 3, null) : null;
    }

    @Override // u42.h
    public void onLiveMsg(g21 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        if (this.f353279h) {
            ArrayList arrayList = new ArrayList();
            long jE = kc.e();
            LinkedList<ku1> list = resp.getList(2);
            if (list != null) {
                for (ku1 ku1Var : list) {
                    String string = ku1Var.getString(2);
                    boolean z16 = true;
                    if (ku1Var.getInteger(3) == 1) {
                        if (string != null && string.length() != 0) {
                            z16 = false;
                        }
                        if (!z16) {
                            int iE = com.tencent.mm.ui.tools.q3.e(string, com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2);
                            if (iE >= this.f353281m) {
                                arrayList.add(new k1(ku1Var, jE, iE));
                            } else if (md2.j4.f304079a.E()) {
                                com.tencent.mm.sdk.platformtools.m2.j("LiveConvertLoopPlayController", "filter textCount:" + iE + ", content:" + string, null);
                            }
                        }
                    }
                }
            }
            synchronized (this.f353282n) {
                this.f353282n.addAll(arrayList);
            }
        }
    }
}
