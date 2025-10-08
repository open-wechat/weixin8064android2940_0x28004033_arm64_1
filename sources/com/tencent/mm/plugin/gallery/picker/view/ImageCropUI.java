package com.tencent.mm.plugin.gallery.picker.view;

import ah0.v;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.xa;
import com.tencent.mm.vfs.w6;
import di5.q;
import j55.k;
import kotlin.Metadata;
import lt2.h;
import oh5.g;
import oh5.n;
import p55.d;
import pt2.a;
import pt2.a0;
import pt2.e;
import pt2.g0;
import pt2.i;
import pt2.k0;
import pt2.l;
import pt2.l0;
import pt2.m;
import pt2.m0;
import pt2.n0;
import pt2.o;
import pt2.p;
import pt2.r;
import pt2.s;
import pt2.t;
import pt2.w;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/gallery/picker/view/ImageCropUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes3.dex */
public final class ImageCropUI extends MMActivity {
    public static final /* synthetic */ int E = 0;
    public boolean A;
    public int B;

    /* renamed from: r, reason: collision with root package name */
    public Bitmap f130087r;

    /* renamed from: t, reason: collision with root package name */
    public r3 f130089t;

    /* renamed from: u, reason: collision with root package name */
    public h f130090u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f130091v;

    /* renamed from: w, reason: collision with root package name */
    public int f130092w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f130093x;

    /* renamed from: y, reason: collision with root package name */
    public int[] f130094y;

    /* renamed from: z, reason: collision with root package name */
    public Bitmap f130095z;

    /* renamed from: e, reason: collision with root package name */
    public final g f130077e = oh5.h.a(new pt2.h(this));

    /* renamed from: f, reason: collision with root package name */
    public final g f130078f = oh5.h.a(new l0(this));

    /* renamed from: g, reason: collision with root package name */
    public final g f130079g = oh5.h.a(new i(this));

    /* renamed from: h, reason: collision with root package name */
    public final g f130080h = oh5.h.a(new pt2.d(this));

    /* renamed from: i, reason: collision with root package name */
    public final g f130081i = oh5.h.a(new e(this));

    /* renamed from: m, reason: collision with root package name */
    public final g f130082m = oh5.h.a(new n0(this));

    /* renamed from: n, reason: collision with root package name */
    public final g f130083n = oh5.h.a(new m0(this));

    /* renamed from: o, reason: collision with root package name */
    public final g f130084o = oh5.h.a(new m(this));

    /* renamed from: p, reason: collision with root package name */
    public final g f130085p = oh5.h.a(new pt2.g(this));

    /* renamed from: q, reason: collision with root package name */
    public String f130086q = "";

    /* renamed from: s, reason: collision with root package name */
    public final g f130088s = oh5.h.a(new g0(this));
    public final q C = new k0(this);
    public final q D = new l(this);

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void K6(com.tencent.mm.plugin.gallery.picker.view.ImageCropUI r17) {
        /*
            r0 = r17
            java.lang.String r1 = r17.O6()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Ld8
            boolean r1 = r0.f130091v
            if (r1 == 0) goto L12
            goto Ld8
        L12:
            r1 = 1
            r0.f130091v = r1
            r17.S6()
            y10.n0 r1 = new y10.n0
            r1.<init>()
            r2 = 100
            r1.f428721f = r2
            r2 = 940(0x3ac, float:1.317E-42)
            r1.f428720e = r2
            r1.f428719d = r2
            java.lang.String r2 = r17.P6()
            r1.f428718c = r2
            java.lang.String r2 = "MicroMsg.AvatarCropUI"
            java.lang.String r3 = "get avatar/cover config"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r4)
            com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout r2 = r17.M6()
            pt2.s0 r2 = r2.getCurrentCropInfo()
            java.lang.String r3 = r17.O6()
            boolean r3 = com.tencent.mm.vfs.w6.k(r3)
            if (r3 == 0) goto L4d
            java.lang.String r3 = r17.O6()
        L4b:
            r6 = r3
            goto L93
        L4d:
            android.graphics.Bitmap r3 = r0.f130087r
            if (r3 == 0) goto L90
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.Class<vj0.b> r6 = vj0.b.class
            monitor-enter(r6)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8d
            r7.<init>()     // Catch: java.lang.Throwable -> L8d
            java.lang.String r8 = vj0.b.D()     // Catch: java.lang.Throwable -> L8d
            r7.append(r8)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r8 = "image_crop/"
            r7.append(r8)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r6)
            r5.append(r7)
            long r6 = java.lang.System.currentTimeMillis()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r6 = 0
            boolean r3 = r0.R6(r5, r3, r6)
            if (r3 == 0) goto L88
            r0.f130086q = r5
            r3 = r5
            goto L8a
        L88:
            java.lang.String r3 = ""
        L8a:
            if (r3 != 0) goto L4b
            goto L90
        L8d:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        L90:
            java.lang.String r3 = ""
            goto L4b
        L93:
            kotlin.jvm.internal.o.d(r6)
            java.lang.String r3 = "MicroMsg.AvatarCropUI"
            java.lang.String r5 = "input path: "
            java.lang.String r5 = r5.concat(r6)
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
            lt2.h r3 = new lt2.h
            r3.<init>(r1)
            r7 = 1
            android.graphics.Matrix r8 = r2.f330687d
            android.graphics.Matrix r1 = r2.f330686c
            r8.set(r1)
            android.graphics.Rect r4 = r2.f330689f
            int r5 = r4.top
            float r5 = (float) r5
            float r5 = -r5
            r9 = 0
            r8.postTranslate(r9, r5)
            java.util.Objects.toString(r1)
            java.util.Objects.toString(r8)
            java.util.Objects.toString(r4)
            android.graphics.Rect r9 = r2.f330689f
            android.graphics.Rect r10 = r2.f330692i
            android.graphics.Rect r11 = r2.f330691h
            r12 = 0
            r13 = 0
            pt2.f r14 = new pt2.f
            r14.<init>(r0)
            r15 = 128(0x80, float:1.8E-43)
            r16 = 0
            r5 = r3
            y10.p0.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0.f130090u = r3
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.picker.view.ImageCropUI.K6(com.tencent.mm.plugin.gallery.picker.view.ImageCropUI):void");
    }

    public static final void L6(ImageCropUI imageCropUI, int i16, int i17) {
        ImageView imageViewQ6;
        imageCropUI.getClass();
        if (i16 == 0 || i17 == 0) {
            m2.j("ImageCropReport", "inc: 8", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1361L, 8, 1L);
            imageCropUI.setResult(-1);
            imageCropUI.finish();
            return;
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(imageCropUI.O6());
        imageCropUI.f130092w = iA;
        int i18 = (iA == 90 || iA == 270) ? i17 : i16;
        int i19 = (iA == 90 || iA == 270) ? i16 : i17;
        a aVar = a.f330613a;
        aVar.b(4);
        aVar.c(14);
        aVar.b(13);
        m2.j("MicroMsg.AvatarCropUI", "preview background", null);
        Bitmap bitmapO = x.O(imageCropUI.O6(), i19, i18, true);
        Bitmap bitmapS0 = bitmapO != null ? x.s0(bitmapO, imageCropUI.f130092w) : null;
        if (bitmapS0 != null) {
            m2.j("MicroMsg.AvatarCropUI", "background image decode successful", null);
            aVar.c(20);
            aVar.b(19);
            imageViewQ6 = imageCropUI.Q6();
            int width = bitmapS0.getWidth();
            int height = bitmapS0.getHeight();
            int width2 = imageViewQ6.getWidth();
            int height2 = imageViewQ6.getHeight();
            Matrix matrix = new Matrix();
            matrix.reset();
            float f16 = width;
            float f17 = width2;
            float f18 = f16 / f17;
            float f19 = height;
            float f26 = height2;
            float f27 = f19 / f26;
            if (f18 >= f27) {
                f18 = f27;
            }
            if (width2 > height2) {
                f17 = f26;
            }
            float f28 = f17 / f16;
            float f29 = f17 / f19;
            if (f28 <= f29) {
                f28 = f29;
            }
            if (f18 < 1.0d) {
                matrix.postScale(f28, f28);
            }
            imageViewQ6.setImageMatrix(matrix);
            imageViewQ6.setImageBitmap(bitmapS0);
        } else {
            imageViewQ6 = null;
        }
        if (imageViewQ6 == null) {
            m2.j("MicroMsg.AvatarCropUI", "background image decode fail", null);
            aVar.b(8);
            imageCropUI.setResult(-1);
            imageCropUI.finish();
        }
    }

    public final WxMediaCropLayout M6() {
        return (WxMediaCropLayout) ((n) this.f130077e).getValue();
    }

    public final RectF N6() {
        pg pgVarA = qg.a(null);
        float dimension = pgVarA.f196354a - getContext().getResources().getDimension(R.dimen.f36535df);
        float f16 = pgVarA.f196355b;
        float f17 = 2;
        float f18 = (f16 - dimension) / f17;
        int i16 = this.B;
        if (i16 != 5 && i16 != 6) {
            return new RectF(getContext().getResources().getDimension(R.dimen.f36518cz), f18, getContext().getResources().getDimension(R.dimen.f36518cz) + dimension, dimension + f18);
        }
        float floatExtra = getIntent().getFloatExtra("CropImage_aspect_ratio", 1.0f);
        float f19 = floatExtra > 0.0f ? (1 / floatExtra) * dimension : dimension;
        float f26 = (f16 - f19) / f17;
        return new RectF(getContext().getResources().getDimension(R.dimen.f36518cz), f26, getContext().getResources().getDimension(R.dimen.f36518cz) + dimension, f19 + f26);
    }

    public final String O6() {
        return (String) ((n) this.f130084o).getValue();
    }

    public final String P6() {
        return (String) ((n) this.f130088s).getValue();
    }

    public final ImageView Q6() {
        return (ImageView) ((n) this.f130078f).getValue();
    }

    public final boolean R6(String str, Bitmap bitmap, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, str, z16);
            m2.j("MicroMsg.AvatarCropUI", "saveBitmapToImage successful ", null);
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.AvatarCropUI", e16, "", new Object[0]);
            m2.e("MicroMsg.AvatarCropUI", "saveBitmapToImage failed: " + e16, null);
            return false;
        }
    }

    public final void S6() {
        r3 r3Var = this.f130089t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f130089t = r3.g(this, getString(R.string.ggc), false, 0, null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45225bk4;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        h hVar = this.f130090u;
        if (hVar != null) {
            hVar.f300428d.shutdownNow();
        }
        m2.j("ImageCropReport", "inc: 9", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1361L, (long) 9, 1L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.B = getIntent().getIntExtra("CropImage_from_scene", 0);
        m2.j("ImageCropReport", "inc: 10", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.B(1361L, 10, 1L);
        setMMTitle("");
        g gVar = this.f130085p;
        if (((Number) ((n) gVar).getValue()).intValue() == 1) {
            getWindow().setFlags(201327616, 201327616);
            setLightNavigationbarIcon();
            View viewFindViewById = findViewById(R.id.f41768h93);
            viewFindViewById.setPadding(0, 0, 0, nk.c(getContext()));
            viewFindViewById.post(new pt2.n(viewFindViewById, this));
            setActionbarColor(R.color.a9e);
            setActionbarColor(-16777216);
            fullScreenNoTitleBar(true, 0L);
            ((LinearLayout) ((n) this.f130079g).getValue()).setVisibility(0);
            ((Button) ((n) this.f130080h).getValue()).setOnClickListener(new o(this));
            ((Button) ((n) this.f130081i).getValue()).setOnClickListener(new p(this));
            ((WeImageView) ((n) this.f130083n).getValue()).setOnClickListener(new pt2.q(this));
            ((WeImageView) ((n) this.f130082m).getValue()).setOnClickListener(new r(this));
        } else {
            addTextOptionMenu(0, getString(R.string.fif), new s(this), null, xa.GREEN);
            setBackBtn(new t(this));
        }
        this.A = false;
        S6();
        int iIntValue = ((Number) ((n) gVar).getValue()).intValue();
        if (iIntValue == 1) {
            if (this.B == 3) {
                m2.j("ImageCropReport", "inc: 0", null);
                g0Var.B(1361L, 0, 1L);
                m2.j("MicroMsg.AvatarCropUI", "scene avatar", null);
            } else {
                m2.j("ImageCropReport", "inc: 1", null);
                g0Var.B(1361L, 1, 1L);
                m2.j("MicroMsg.AvatarCropUI", "scene cover", null);
            }
            WxMediaCropLayout wxMediaCropLayoutM6 = M6();
            wxMediaCropLayoutM6.setVisibility(0);
            wxMediaCropLayoutM6.setShowBorder(false);
            wxMediaCropLayoutM6.f(N6(), cj3.o.f24219f);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strO6 = O6();
            kotlin.jvm.internal.o.f(strO6, "<get-imgPath>(...)");
            WxMediaCropLayout.g(wxMediaCropLayoutM6, jCurrentTimeMillis, strO6, true, null, this.D, 8, null);
            return;
        }
        if (iIntValue == 2) {
            m2.j("ImageCropReport", "inc: 2", null);
            g0Var.B(1361L, 2, 1L);
            m2.j("MicroMsg.AvatarCropUI", "scene background", null);
            ImageView imageViewQ6 = Q6();
            imageViewQ6.post(new pt2.x(imageViewQ6, this));
            return;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return;
            }
            v.J(null, new a0(this));
            return;
        }
        m2.j("ImageCropReport", "inc: 3", null);
        g0Var.B(1361L, 3, 1L);
        m2.j("MicroMsg.AvatarCropUI", "scene emoji", null);
        WxMediaCropLayout wxMediaCropLayoutM62 = M6();
        wxMediaCropLayoutM62.setVisibility(0);
        wxMediaCropLayoutM62.setShowBorder(false);
        wxMediaCropLayoutM62.setCropLayoutScaleType(k.f277379f);
        wxMediaCropLayoutM62.j();
        v.J(null, new w(this, wxMediaCropLayoutM62));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f130087r = null;
        if (TextUtils.isEmpty(this.f130086q) || !w6.k(this.f130086q)) {
            return;
        }
        w6.h(this.f130086q);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
        super.setRequestedOrientation(1);
    }
}
