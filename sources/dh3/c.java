package dh3;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.pluginsdk.ui.p1;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f211520a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final p1 f211521b = (p1) bv4.n0.c(w70.e.class);

    public final void a(ImageView iv5, String tag) {
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(tag, "tag");
        Drawable drawable = iv5.getDrawable();
        d dVar = (drawable == null || !(drawable instanceof d)) ? new d(tag, null) : (d) drawable;
        dVar.a(tag);
        iv5.setImageDrawable(dVar);
    }
}
