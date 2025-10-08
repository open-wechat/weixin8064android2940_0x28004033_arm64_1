package vi2;

import android.app.ProgressDialog;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f382264d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar) {
        super(1);
        this.f382264d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        o oVar = this.f382264d;
        o9.i iVar = oVar.f382323h;
        if (iVar != null) {
            iVar.hide();
        }
        ProgressDialog progressDialog = oVar.f382322g;
        if (progressDialog != null) {
            progressDialog.hide();
        }
        oVar.f382322g = null;
        if ((fVar != null && fVar.f66520a == 0) && fVar.f66521b == 0) {
            tw4.e1.r(oVar.getContext(), oVar.getContext().getResources().getString(R.string.cjz), "");
        }
        return oh5.f0.f319900a;
    }
}
