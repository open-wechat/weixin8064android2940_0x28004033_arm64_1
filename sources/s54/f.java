package s54;

import android.content.Context;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import oh5.f0;

/* loaded from: classes7.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f352009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f352010e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b64.f f352011f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeakReference f352012g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f352013h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, ImageView imageView, b64.f fVar, WeakReference weakReference, String str2) {
        super(0);
        this.f352009d = str;
        this.f352010e = imageView;
        this.f352011f = fVar;
        this.f352012g = weakReference;
        this.f352013h = str2;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        u.i(u.f352096a, this.f352010e, w.b(this.f352009d), this.f352011f.J0(), (Context) this.f352012g.get(), 0.0f, this.f352013h, 16, null);
        return f0.f319900a;
    }
}
