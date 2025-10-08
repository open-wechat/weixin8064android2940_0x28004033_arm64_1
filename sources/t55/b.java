package t55;

import android.view.View;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f361673a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f361674b;

    public static void a(b bVar, View view, float f16, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        if ((i16 & 8) != 0) {
            z17 = true;
        }
        bVar.getClass();
        if (view != null) {
            view.setOutlineProvider(new a(z16, z17, f16));
        }
        if (view == null) {
            return;
        }
        view.setClipToOutline(true);
    }
}
