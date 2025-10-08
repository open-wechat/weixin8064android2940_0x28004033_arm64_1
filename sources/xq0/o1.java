package xq0;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class o1 implements View.OnClickListener, ki3.r2, ft2.l1 {

    /* renamed from: d, reason: collision with root package name */
    public final View f426592d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f426593e;

    /* renamed from: f, reason: collision with root package name */
    public z f426594f;

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f426595g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f426596h;

    /* renamed from: i, reason: collision with root package name */
    public int f426597i;

    /* renamed from: m, reason: collision with root package name */
    public di5.l f426598m;

    /* renamed from: n, reason: collision with root package name */
    public di5.l f426599n;

    /* renamed from: o, reason: collision with root package name */
    public GalleryItem$MediaItem f426600o;

    public o1(View materialImportBtn, ImageView materialImageView, z zVar) {
        kotlin.jvm.internal.o.g(materialImportBtn, "materialImportBtn");
        kotlin.jvm.internal.o.g(materialImageView, "materialImageView");
        this.f426592d = materialImportBtn;
        this.f426593e = materialImageView;
        this.f426594f = zVar;
        this.f426595g = new Bundle();
        this.f426596h = materialImageView.getContext();
        this.f426597i = 3;
        materialImportBtn.setOnClickListener(this);
    }

    public final void a() {
        View view = this.f426592d;
        view.setEnabled(false);
        if (view.getVisibility() != 0) {
            return;
        }
        view.animate().cancel();
        view.animate().alpha(0.7f).setDuration(300L).start();
    }

    public final void b() {
        View view = this.f426592d;
        view.setEnabled(true);
        if (view.getVisibility() != 0) {
            return;
        }
        view.animate().cancel();
        view.animate().alpha(1.0f).setDuration(300L).start();
    }

    public final void c(GalleryItem$MediaItem mediaItem) {
        kotlin.jvm.internal.o.g(mediaItem, "mediaItem");
        mediaItem.n();
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        ImageView imageView = this.f426593e;
        imageView.setScaleType(scaleType);
        imageView.setForeground(js4.m.a(imageView.getContext()).getDrawable(R.drawable.bbj, null));
        qt2.g6.c(this.f426593e, mediaItem.getType(), mediaItem.n(), mediaItem.f130043d, mediaItem.f130047h, -1, new n1(), null, mediaItem.f130048i);
        this.f426600o = mediaItem;
        di5.l lVar = this.f426599n;
        if (lVar != null) {
            lVar.invoke(mediaItem);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c2  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r13) {
        /*
            r12 = this;
            java.lang.String r0 = "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportUIPlugin"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r13)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r12
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            r12.a()
            java.lang.String r0 = "MicroMsg.MaterialImportPlugin"
            r1 = 0
            if (r13 == 0) goto Lc2
            mr0.c r2 = mr0.c.f306290a
            android.content.Context r13 = r13.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.o.f(r13, r3)
            android.app.Activity r13 = r2.a(r13)
            if (r13 != 0) goto L37
            goto Lc2
        L37:
            java.lang.String r13 = "openAlbum: "
            com.tencent.mm.sdk.platformtools.m2.j(r0, r13, r1)
            xq0.z r13 = r12.f426594f
            r0 = 0
            if (r13 == 0) goto Lb4
            com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout r13 = (com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout) r13
            com.tencent.maas.camstudio.MJCamTemplateInfo r2 = r13.getCurrentTemplateInfo()
            boolean r2 = r13.p0(r2)
            r3 = 1
            if (r2 != 0) goto L51
            r13 = r0
            goto Lb1
        L51:
            long r4 = java.lang.System.currentTimeMillis()
            jr0.z7 r2 = r13.f65472v
            long r6 = r2.f283114t1
            long r4 = r4 - r6
            java.lang.Class<zj0.k0> r2 = zj0.k0.class
            bv4.m r2 = bv4.n0.c(r2)
            zj0.k0 r2 = (zj0.k0) r2
            js0.o0 r2 = (js0.o0) r2
            r2.sa(r4)
            java.lang.Class<zj0.l0> r2 = zj0.l0.class
            bv4.m r2 = bv4.n0.c(r2)
            zj0.l0 r2 = (zj0.l0) r2
            js0.m7 r2 = (js0.m7) r2
            r2.Rb(r3)
            r2.ob(r3)
            kotlinx.coroutines.x0 r4 = r2.ga()
            r5 = 0
            r10 = 0
            js0.p5 r7 = new js0.p5
            r7.<init>(r2, r1)
            r8 = 3
            r9 = 0
            r6 = 0
            kotlinx.coroutines.l.d(r4, r5, r6, r7, r8, r9)
            java.lang.Class<lq1.v> r1 = lq1.v.class
            bv4.m r1 = bv4.n0.c(r1)
            lq1.v r1 = (lq1.v) r1
            java.util.Map r9 = r2.da()
            java.lang.String r2 = "view_id"
            java.lang.String r4 = "sc_asset_generate_enter_album"
            r9.put(r2, r4)
            java.lang.String r7 = "sc_asset_generate_enter_album"
            r2 = 6
            r11 = 0
            r6 = r1
            kq1.a r6 = (kq1.a) r6
            r8 = r10
            r10 = r2
            r6.Qb(r7, r8, r9, r10, r11)
            jr0.z7 r13 = r13.f65472v
            r1 = 0
            r13.f283114t1 = r1
            r13 = r3
        Lb1:
            if (r13 != r3) goto Lb4
            r0 = r3
        Lb4:
            if (r0 == 0) goto Lc8
            xq0.z r13 = r12.f426594f
            if (r13 == 0) goto Lc8
            r0 = 668(0x29c, float:9.36E-43)
            com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout r13 = (com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout) r13
            r13.L0(r0)
            goto Lc8
        Lc2:
            java.lang.String r13 = "openAlbum: activity is null "
            com.tencent.mm.sdk.platformtools.m2.e(r0, r13, r1)
        Lc8:
            r12.b()
            java.lang.String r13 = "onClick"
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportUIPlugin"
            java.lang.String r2 = "android/view/View$OnClickListener"
            ie0.a.h(r12, r1, r2, r13, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.o1.onClick(android.view.View):void");
    }

    @Override // ki3.r2
    public void onDetach() {
        ft2.p0.j().f(this);
        ft2.m1 m1Var = ft2.p0.j().f233542e;
        if (m1Var != null) {
            ((ft2.f) m1Var).f233400g = true;
        }
        this.f426594f = null;
    }

    @Override // ft2.l1
    public void p5(LinkedList linkedList, long j16, boolean z16) {
        GalleryItem$MediaItem galleryItem$MediaItem;
        if (linkedList != null) {
            linkedList.size();
        }
        if (linkedList == null || (galleryItem$MediaItem = (GalleryItem$MediaItem) ph5.n0.Y(linkedList, 0)) == null) {
            return;
        }
        ft2.p0.j().f(this);
        ft2.p0.m().c(new m1(this, galleryItem$MediaItem));
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (pp4.u.h(this.f426596h, "android.permission.READ_EXTERNAL_STORAGE")) {
            ft2.p0.j().g(3);
            ft2.p0.j().f233543f = 39;
            ft2.p0.j().b(this);
            ft2.p0.j().e(null, 3, System.currentTimeMillis());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
    @Override // ki3.r2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setVisibility(int r12) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.o1.setVisibility(int):void");
    }
}
