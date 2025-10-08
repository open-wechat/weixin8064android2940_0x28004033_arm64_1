package pt2;

import android.widget.ImageView;

/* loaded from: classes.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public static final w0 f330710d = new w0();

    public w0() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String mediaPath = (String) obj;
        ImageView imageView = (ImageView) obj2;
        di5.p loadedCallback = (di5.p) obj3;
        kotlin.jvm.internal.o.g(mediaPath, "mediaPath");
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(loadedCallback, "loadedCallback");
        ah0.v.J(null, new v0(mediaPath, imageView, loadedCallback));
        return oh5.f0.f319900a;
    }
}
