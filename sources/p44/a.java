package p44;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f324387a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f324388b;

    /* renamed from: c, reason: collision with root package name */
    public final Drawable f324389c;

    /* renamed from: d, reason: collision with root package name */
    public final View.OnClickListener f324390d;

    public a(String name, int i16, View.OnClickListener onClickListener) {
        o.g(name, "name");
        o.g(onClickListener, "onClickListener");
        this.f324387a = name;
        this.f324388b = Integer.valueOf(i16);
        this.f324390d = onClickListener;
    }

    public a(String name, Drawable drawable, View.OnClickListener onClickListener) {
        o.g(name, "name");
        o.g(onClickListener, "onClickListener");
        this.f324387a = name;
        this.f324389c = drawable;
        this.f324390d = onClickListener;
    }
}
