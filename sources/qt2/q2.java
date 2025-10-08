package qt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class q2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final String f339979d;

    /* renamed from: e, reason: collision with root package name */
    public final r2 f339980e;

    /* renamed from: f, reason: collision with root package name */
    public final p2 f339981f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s2 f339982g;

    public q2(s2 s2Var, r2 r2Var, String str, p2 p2Var) {
        this.f339982g = s2Var;
        this.f339979d = str;
        this.f339980e = r2Var;
        this.f339981f = p2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/ImageAdapter$VideoItemClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p2 p2Var = this.f339981f;
        if (p2Var != null) {
            k3$$a k3__a = (k3$$a) p2Var;
            k3__a.getClass();
            int i16 = ImagePreviewUI.S1;
            k3__a.f339891a.N6();
        }
        if (!w6.k(this.f339979d)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageAdapter", "File doesn't exists anymore", null);
            ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImageAdapter$VideoItemClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: qt2.q2$$a
                /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void run() {
                    /*
                        r6 = this;
                        qt2.q2 r0 = r6.f339983d
                        r0.getClass()
                        r1 = 24
                        boolean r1 = eo.h.c(r1)
                        r2 = 1
                        r3 = 0
                        if (r1 == 0) goto L25
                        java.lang.Class<iw1.e0> r1 = iw1.e0.class
                        bv4.m r1 = bv4.n0.c(r1)
                        iw1.e0 r1 = (iw1.e0) r1
                        iw1.d0 r4 = iw1.d0.clicfg_c2c_video_play_use_surfaceview_enable
                        v55.y r5 = v55.y.RepairerConfig_Media_PlayUseSurfaceView_Int
                        oy1.e r1 = (oy1.e) r1
                        int r1 = r1.ya(r4, r5, r3)
                        if (r1 != r2) goto L25
                        r1 = r2
                        goto L26
                    L25:
                        r1 = r3
                    L26:
                        if (r1 == 0) goto L4a
                        um0.r r1 = um0.r.f374280a     // Catch: java.lang.Exception -> L3e
                        java.lang.String r4 = r0.f339979d     // Catch: java.lang.Exception -> L3e
                        um0.q r1 = r1.a(r4)     // Catch: java.lang.Exception -> L3e
                        if (r1 == 0) goto L3b
                        int r1 = r1.f374278c     // Catch: java.lang.Exception -> L3e
                        r4 = 7
                        if (r1 == r4) goto L3c
                        r4 = 6
                        if (r1 != r4) goto L3b
                        goto L3c
                    L3b:
                        r2 = r3
                    L3c:
                        r3 = r2
                        goto L4a
                    L3e:
                        r1 = move-exception
                        java.lang.Object[] r1 = new java.lang.Object[]{r1}
                        java.lang.String r2 = "MicroMsg.ImageAdapter"
                        java.lang.String r4 = "get color space fail"
                        com.tencent.mm.sdk.platformtools.m2.s(r2, r4, r1)
                    L4a:
                        qt2.s2 r1 = r0.f339982g
                        android.os.Handler r1 = r1.f340025x
                        qt2.q2$$b r2 = new qt2.q2$$b
                        r2.<init>()
                        r1.post(r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: qt2.q2$$a.run():void");
                }
            });
            ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImageAdapter$VideoItemClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
