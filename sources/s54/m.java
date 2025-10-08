package s54;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import bv4.n0;
import d30.z;
import java.lang.reflect.InvocationTargetException;
import oh5.f0;

/* loaded from: classes7.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f352054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352055e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f352056f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f352057g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f352058h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f352059i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, String str2, ImageView imageView, boolean z16, Context context, float f16) {
        super(0);
        this.f352054d = str;
        this.f352055e = str2;
        this.f352056f = imageView;
        this.f352057g = z16;
        this.f352058h = context;
        this.f352059i = f16;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapB = w.b(this.f352054d);
        ((c30.i) ((z) n0.c(z.class))).ya(this.f352055e, bitmapB);
        u.i(u.f352096a, this.f352056f, bitmapB, this.f352057g, this.f352058h, this.f352059i, null, 32, null);
        return f0.f319900a;
    }
}
