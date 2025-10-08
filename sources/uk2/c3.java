package uk2;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.style.ImageSpan;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c3 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f373629a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f373630b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f373631c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f373632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f373633e;

    public c3(Context context, int i16, String str, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f373629a = context;
        this.f373630b = i16;
        this.f373631c = str;
        this.f373632d = c0Var;
        this.f373633e = continuation;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        oh5.f0 f0Var;
        Bitmap bitmap = (Bitmap) obj;
        Continuation continuation = this.f373633e;
        kotlin.jvm.internal.c0 c0Var = this.f373632d;
        if (bitmap != null) {
            ImageSpan imageSpanL = i3.f373753a.l(this.f373629a, bitmap, this.f373630b);
            i3.f373760h.put(this.f373631c, bitmap);
            i3.q(c0Var, continuation, imageSpanL);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            i3.q(c0Var, continuation, null);
        }
    }
}
