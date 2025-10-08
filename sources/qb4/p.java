package qb4;

import android.graphics.Bitmap;
import wq4.c40;

/* loaded from: classes5.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f335347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c40 f335348e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f335349f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(di5.q qVar, c40 c40Var, Bitmap bitmap) {
        super(0);
        this.f335347d = qVar;
        this.f335348e = c40Var;
        this.f335349f = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        this.f335347d.invoke(Boolean.TRUE, this.f335348e, this.f335349f);
        return oh5.f0.f319900a;
    }
}
