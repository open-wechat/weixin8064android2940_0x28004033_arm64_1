package bh3;

import android.app.Activity;
import com.tencent.mm.plugin.qqmail.ui.CompressPreviewUI;

/* loaded from: classes6.dex */
public class m3 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: f */
    public static long f16052f;

    /* renamed from: d */
    public l3 f16053d;

    /* renamed from: e */
    public final Activity f16054e;

    public m3(Activity activity) {
        rg0.j1.n().f345592b.a(138, this);
        this.f16054e = activity;
    }

    public void finalize() throws Throwable {
        rg0.j1.n().f345592b.s(138, this);
        super.finalize();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            l3 l3Var = this.f16053d;
            if (l3Var != null) {
                CompressPreviewUI compressPreviewUI = ((v0) l3Var).f16132a.f16139a;
                int i18 = CompressPreviewUI.f145642t;
                compressPreviewUI.K6();
                this.f16053d = null;
            }
        } else {
            l3 l3Var2 = this.f16053d;
            if (l3Var2 != null) {
                l3Var2.getClass();
                this.f16053d = null;
            }
        }
        f16052f = System.currentTimeMillis();
    }
}
