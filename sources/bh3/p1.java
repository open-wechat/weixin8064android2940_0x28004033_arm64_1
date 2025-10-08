package bh3;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xg3.v0 f16073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CdnLogic.C2CUploadResult f16074e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s1 f16075f;

    public p1(s1 s1Var, xg3.v0 v0Var, CdnLogic.C2CUploadResult c2CUploadResult) {
        this.f16075f = s1Var;
        this.f16073d = v0Var;
        this.f16074e = c2CUploadResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        r1 r1Var;
        xg3.v0 v0Var = this.f16073d;
        if (v0Var != null) {
            int i16 = this.f16074e.errorCode;
            s1 s1Var = this.f16075f;
            if (i16 != 0) {
                v0Var.f423526g = 3;
            } else {
                v0Var.f423526g = 2;
                boolean zF = s1Var.f();
                Map map = s1Var.f16109h;
                if (zF) {
                    HashMap map2 = (HashMap) map;
                    Iterator it = map2.keySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z16 = true;
                            break;
                        } else if (((xg3.v0) map2.get((String) it.next())).f423526g != 2) {
                            z16 = false;
                            break;
                        }
                    }
                    if (z16 && (r1Var = s1Var.f16112n) != null) {
                        ComposeUI composeUI = ((x) r1Var).f16143a.f16153d;
                        composeUI.E = ComposeUI.L6(composeUI);
                    }
                } else {
                    r1 r1Var2 = s1Var.f16112n;
                    if (r1Var2 != null) {
                        HashMap map3 = (HashMap) map;
                        map3.size();
                        Iterator it5 = map3.keySet().iterator();
                        while (it5.hasNext() && ((xg3.v0) map3.get((String) it5.next())).f423526g == 2) {
                        }
                        ComposeUI composeUI2 = ((x) r1Var2).f16143a.f16153d;
                        composeUI2.B.setMessage(composeUI2.getString(R.string.hjm));
                    }
                }
            }
            s1Var.g(v0Var);
        }
    }
}
