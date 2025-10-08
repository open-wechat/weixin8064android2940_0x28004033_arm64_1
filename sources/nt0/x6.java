package nt0;

import com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI;

/* loaded from: classes13.dex */
public class x6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c7 f314540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f314541e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y6 f314542f;

    public x6(y6 y6Var, c7 c7Var, int i16) {
        this.f314542f = y6Var;
        this.f314540d = c7Var;
        this.f314541e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        b7 b7Var = this.f314542f.f314550a.f314171e;
        if (b7Var != null) {
            c7 c7Var = this.f314540d;
            String str = c7Var.f314148a;
            GestureGalleryUI gestureGalleryUI = (GestureGalleryUI) b7Var;
            if (gestureGalleryUI.f162285e != null) {
                int selectedItemPosition = gestureGalleryUI.f162287f.getSelectedItemPosition();
                int i16 = c7Var.f314151d;
                if (i16 == selectedItemPosition) {
                    String str2 = c7Var.f314149b;
                    gestureGalleryUI.f162291h = str2;
                    gestureGalleryUI.f162289g = i16;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GestureGalleryUI", "onDownSucc, curFilename:%s, url:%s", str2, str);
                    gestureGalleryUI.Y6();
                    if (gestureGalleryUI.H1 == 1) {
                        gestureGalleryUI.p7(true, this.f314541e);
                    }
                }
                gestureGalleryUI.f162285e.notifyDataSetChanged();
            }
        }
    }
}
