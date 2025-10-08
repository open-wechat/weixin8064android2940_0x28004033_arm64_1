package ap;

import com.tencent.mm.vfs.w6;
import zo.u0;

/* loaded from: classes2.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8344f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f8345g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8346h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f8347i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f8348m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f8349n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.q f8350o;

    public d0(String str, int i16, int i17, String str2, int i18, di5.l lVar, androidx.lifecycle.y yVar, kotlin.jvm.internal.f0 f0Var, di5.q qVar) {
        this.f8342d = str;
        this.f8343e = i16;
        this.f8344f = i17;
        this.f8345g = str2;
        this.f8346h = i18;
        this.f8347i = lVar;
        this.f8348m = yVar;
        this.f8349n = f0Var;
        this.f8350o = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        byte[] bArrO = w6.O(this.f8342d, this.f8343e, 51200);
        int i16 = this.f8344f;
        String str = this.f8345g;
        int i17 = this.f8346h;
        kotlin.jvm.internal.o.d(bArrO);
        ma5.g gVarJ = new u0(i16, str, i17, bArrO, this.f8343e, new b0(this.f8347i)).j();
        androidx.lifecycle.y yVar = this.f8348m;
        if (yVar != null) {
            gVarJ.I(yVar);
        }
        ah0.v.S(gVarJ, new c0(this.f8349n, this.f8350o, this.f8345g, this.f8346h, this.f8347i, this.f8342d, this.f8344f, this.f8348m));
    }
}
