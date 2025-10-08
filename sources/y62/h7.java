package y62;

import android.graphics.Bitmap;
import android.text.SpannableString;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class h7 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j7 f430800a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SpannableString f430801b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f430802c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f430803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f430804e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f430805f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f430806g;

    public h7(j7 j7Var, SpannableString spannableString, int i16, int i17, TextView textView, long j16, boolean z16) {
        this.f430800a = j7Var;
        this.f430801b = spannableString;
        this.f430802c = i16;
        this.f430803d = i17;
        this.f430804e = textView;
        this.f430805f = j16;
        this.f430806g = z16;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new g7(bitmap, this.f430800a, this.f430801b, this.f430802c, this.f430803d, this.f430804e, this.f430805f, this.f430806g));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(this.f430800a.f430970m, "resource is null!", null);
        }
    }
}
