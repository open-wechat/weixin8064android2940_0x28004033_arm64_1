package ai4;

import android.graphics.Bitmap;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.x;
import d30.l0;
import rn0.d1;
import rn0.e1;
import rn0.q;
import wq4.be3;
import wq4.cl5;
import ww.w0;

/* loaded from: classes7.dex */
public final class i implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f3668a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cl5 f3669b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f3670c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ be3 f3671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f3672e;

    public i(q qVar, cl5 cl5Var, l lVar, be3 be3Var, String str) {
        this.f3668a = qVar;
        this.f3669b = cl5Var;
        this.f3670c = lVar;
        this.f3671d = be3Var;
        this.f3672e = str;
    }

    @Override // d30.l0
    public final void a(String str, Bitmap bitmap, String str2) {
        byte[] bArrA = x.a(bitmap);
        e1 e1VarA = d1.a();
        q qVar = this.f3668a;
        String str3 = this.f3669b.f396545g;
        l lVar = this.f3670c;
        String str4 = lVar.f3679f.f411380o;
        ((w0) e1VarA).getClass();
        t0.I(qVar, str3, "", str4, "", bArrA);
        lVar.x(this.f3671d, this.f3672e);
    }
}
