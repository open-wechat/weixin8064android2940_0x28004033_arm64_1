package md2;

import android.graphics.Bitmap;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f304110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f304111e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f304112f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(Bitmap bitmap, di5.l lVar, String str) {
        super(0);
        this.f304110d = bitmap;
        this.f304111e = lVar;
        this.f304112f = str;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("getPlayerBackground bitmap: ");
        Bitmap bitmap = this.f304110d;
        sb6.append(bitmap);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
        if (bitmap != null) {
            this.f304111e.invoke(bitmap);
            ((HashMap) k4.f304100i).put(this.f304112f, bitmap);
        }
        return oh5.f0.f319900a;
    }
}
