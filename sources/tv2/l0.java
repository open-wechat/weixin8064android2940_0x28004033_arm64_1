package tv2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public class l0 implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f367255a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f367256b;

    public l0(u0 u0Var, int i16) {
        this.f367256b = u0Var;
        this.f367255a = i16;
    }

    @Override // tv2.s0
    public void a(t0 t0Var) {
        u0 u0Var = this.f367256b;
        u0Var.getClass();
        Intent intent = new Intent();
        intent.putExtra("Ksnsupload_title", t0Var.f367274a);
        intent.putExtra("Ksnsupload_imgurl", t0Var.f367276c);
        intent.putExtra("Ksnsupload_link", t0Var.f367277d);
        String string = t0Var.f367275b;
        boolean zK0 = x8.K0(string);
        Context context = u0Var.f367281a;
        if (zK0) {
            string = context.getString(R.string.fpd);
        }
        intent.putExtra("KContentObjDesc", string);
        intent.putExtra("Ksnsupload_source", 1);
        intent.putExtra("Ksnsupload_type", 1);
        intent.putExtra("need_result", true);
        intent.putExtra("src_username", context.getString(R.string.fpd));
        intent.putExtra("src_displayname", context.getString(R.string.fpd));
        oq4.l.n(context, "sns", ".ui.SnsUploadUI", intent, this.f367255a);
    }
}
