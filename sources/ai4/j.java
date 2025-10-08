package ai4;

import android.graphics.Bitmap;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.x;
import d30.l0;
import rn0.d1;
import rn0.e1;
import rn0.q;
import wq4.be3;
import ww.w0;

/* loaded from: classes7.dex */
public final class j implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f3673a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f3674b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ be3 f3675c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3676d;

    public j(q qVar, l lVar, be3 be3Var, String str) {
        this.f3673a = qVar;
        this.f3674b = lVar;
        this.f3675c = be3Var;
        this.f3676d = str;
    }

    @Override // d30.l0
    public final void a(String str, Bitmap bitmap, String str2) {
        byte[] bArrA = x.a(bitmap);
        e1 e1VarA = d1.a();
        q qVar = this.f3673a;
        l lVar = this.f3674b;
        String str3 = lVar.f3679f.f411380o;
        ((w0) e1VarA).getClass();
        t0.I(qVar, "", "", str3, "", bArrA);
        lVar.x(this.f3675c, this.f3676d);
    }
}
