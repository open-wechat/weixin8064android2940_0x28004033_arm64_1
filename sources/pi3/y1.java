package pi3;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import vj.b8;
import vj.k6;

/* loaded from: classes3.dex */
public final class y1 implements b8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q2 f327713a;

    public y1(q2 q2Var) {
        this.f327713a = q2Var;
    }

    @Override // vj.b8
    public void a(k6 features) {
        v65.f baseBoardView;
        kotlin.jvm.internal.o.g(features, "features");
        if (features == k6.DOODLE || features == k6.TEXT || features == k6.MOSAIC) {
            q2 q2Var = this.f327713a;
            if (!q2Var.f327662w) {
                s65.v2 v2Var = q2Var.f327659t;
                if ((v2Var == null || (baseBoardView = v2Var.getBaseBoardView()) == null || !baseBoardView.f()) ? false : true) {
                    q2Var.f327662w = true;
                    ViewGroup viewGroup = q2Var.f327648f;
                    Context context = viewGroup.getContext();
                    int i16 = c4.f198366n;
                    b4 b4Var = new b4(context);
                    b4Var.f198353c = viewGroup.getContext().getResources().getString(R.string.o3m);
                    b4Var.c();
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "[onSelectedFeature] features:%s", features.name());
    }

    @Override // vj.b8
    public void b(k6 features, int i16, Object obj) {
        kotlin.jvm.internal.o.g(features, "features");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "[onSelectedDetailFeature] features:%s index:%s", features.name(), Integer.valueOf(i16));
    }

    @Override // vj.b8
    public void c(boolean z16) {
    }
}
