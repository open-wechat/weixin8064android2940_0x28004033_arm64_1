package s54;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import bv4.n0;
import d30.z;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import oh5.f0;

/* loaded from: classes7.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f351974d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f351975e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f351976f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b64.f f351977g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WeakReference f351978h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f351979i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ a f351980m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, String str2, ImageView imageView, b64.f fVar, WeakReference weakReference, String str3, a aVar) {
        super(0);
        this.f351974d = str;
        this.f351975e = str2;
        this.f351976f = imageView;
        this.f351977g = fVar;
        this.f351978h = weakReference;
        this.f351979i = str3;
        this.f351980m = aVar;
    }

    @Override // di5.a
    public final Object invoke() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapB = w.b(this.f351974d);
        ((c30.i) ((z) n0.c(z.class))).ya(this.f351975e, bitmapB);
        u.i(u.f352096a, this.f351976f, bitmapB, this.f351977g.J0(), (Context) this.f351978h.get(), 0.0f, this.f351979i, 16, null);
        a aVar = this.f351980m;
        if (aVar == null) {
            return null;
        }
        ((h) aVar).a();
        return f0.f319900a;
    }
}
