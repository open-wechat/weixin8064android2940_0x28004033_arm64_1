package md2;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f304231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f304232e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(Bitmap bitmap, String str) {
        super(0);
        this.f304231d = bitmap;
        this.f304232e = str;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f304231d;
        if (bitmap != null) {
            ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).Na(this.f304232e, null, bitmap, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "resource is null!", null);
        }
        return oh5.f0.f319900a;
    }
}
