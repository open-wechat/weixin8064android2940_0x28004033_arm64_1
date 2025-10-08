package jp2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;

/* loaded from: classes.dex */
public final class l implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f281724a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f281725b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f281726c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f281727d;

    public l(int i16, Context context, c0 c0Var, Continuation continuation) {
        this.f281724a = i16;
        this.f281725b = context;
        this.f281726c = c0Var;
        this.f281727d = continuation;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        Continuation continuation = this.f281727d;
        c0 c0Var = this.f281726c;
        if (bitmap == null || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            if (c0Var.f292771d) {
                return;
            }
            c0Var.f292771d = true;
            continuation.resumeWith(Result.m311constructorimpl(null));
            return;
        }
        int i16 = this.f281724a;
        Resources resources = this.f281725b.getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
        bitmapDrawable.setBounds(0, 0, (int) (((i16 * 1.0f) * bitmap.getWidth()) / bitmap.getHeight()), i16);
        y45.n nVar2 = new y45.n(bitmapDrawable, 1);
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        continuation.resumeWith(Result.m311constructorimpl(nVar2));
    }
}
