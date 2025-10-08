package s54;

import android.graphics.Bitmap;
import d30.l0;

/* loaded from: classes7.dex */
public final class t implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f352092a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f352093b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b64.f f352094c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f352095d;

    public t(String str, String str2, b64.f fVar, String str3) {
        this.f352092a = str;
        this.f352093b = str2;
        this.f352094c = fVar;
        this.f352095d = str3;
    }

    @Override // d30.l0
    public final void a(String str, Bitmap bitmap, String str2) {
        if (bitmap == null) {
            return;
        }
        w.a(new s(this.f352092a, this.f352093b, this.f352094c, bitmap, this.f352095d));
    }
}
