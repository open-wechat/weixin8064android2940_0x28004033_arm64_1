package jd0;

import android.graphics.Bitmap;
import d30.l0;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f279315a;

    public c(Continuation continuation) {
        this.f279315a = continuation;
    }

    @Override // d30.l0
    public final void a(String str, Bitmap bitmap, String str2) {
        this.f279315a.resumeWith(Result.m311constructorimpl(bitmap));
    }
}
