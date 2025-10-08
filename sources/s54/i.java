package s54;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import bv4.n0;
import d30.z;
import java.lang.reflect.InvocationTargetException;
import oh5.f0;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f352027d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352028e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f352029f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b64.f f352030g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f352031h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f352032i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, String str2, ImageView imageView, b64.f fVar, Context context, String str3) {
        super(0);
        this.f352027d = str;
        this.f352028e = str2;
        this.f352029f = imageView;
        this.f352030g = fVar;
        this.f352031h = context;
        this.f352032i = str3;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapB = w.b(this.f352027d);
        ((c30.i) ((z) n0.c(z.class))).ya(this.f352028e, bitmapB);
        u.i(u.f352096a, this.f352029f, bitmapB, this.f352030g.J0(), this.f352031h, 0.0f, this.f352032i, 16, null);
        return f0.f319900a;
    }
}
