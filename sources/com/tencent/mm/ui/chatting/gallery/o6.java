package com.tencent.mm.ui.chatting.gallery;

import android.util.SparseArray;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.ui.report.KV17560Reporter;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class o6 implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f189217d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f189218e = false;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189219f;

    public o6(ImageGalleryUI imageGalleryUI) {
        this.f189219f = imageGalleryUI;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        n0 n0Var;
        ImageGalleryUI imageGalleryUI = this.f189219f;
        if (i16 == 2) {
            imageGalleryUI.N3 = true;
            imageGalleryUI.P3 = true;
        }
        if (i16 == 0) {
            this.f189218e = false;
            boolean z16 = imageGalleryUI.N3;
            imageGalleryUI.N3 = false;
            t2 t2Var = imageGalleryUI.Y2;
            if (t2Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryOPLayer", "clearAlpha: ", null);
                t2Var.f189353d = -1;
                t2Var.f189354e = 0.0f;
                SparseArray sparseArray = t2Var.f189351b;
                int size = sparseArray.size();
                for (int i17 = 0; i17 < size; i17++) {
                    sparseArray.keyAt(i17);
                    ((h3) sparseArray.valueAt(i17)).f188979a.f215216a.setAlpha(1.0f);
                }
            }
        }
        if (i16 == 1) {
            imageGalleryUI.P3 = true;
        }
        if (imageGalleryUI.P1 != null && (n0Var = imageGalleryUI.f188641h) != null && n0Var.w() != null && imageGalleryUI.f188641h.w().isVideo() && i16 == 1) {
            imageGalleryUI.P1.setEnable(true);
        }
        n0 n0Var2 = imageGalleryUI.f188641h;
        if (n0Var2 != null) {
            w1 w1Var = n0Var2.f189147o;
            if (w1Var != null) {
                w1Var.f189473q = i16;
                n2 n2Var = w1Var.f189467h;
                if (n2Var != null) {
                    n2Var.onPageScrollStateChanged(i16);
                }
            }
            m0 m0Var = n0Var2.f189148p;
            if (m0Var != null) {
                m0Var.f189113h = i16;
            }
            n0Var2.f189155w.f849d.onPageScrollStateChanged(i16);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        t2 t2Var;
        n0 n0Var;
        ImageGalleryUI imageGalleryUI = this.f189219f;
        TouchMediaPreviewLayout touchMediaPreviewLayout = imageGalleryUI.P1;
        if (touchMediaPreviewLayout != null && touchMediaPreviewLayout.getCurrentScale() > 1.0f && (n0Var = imageGalleryUI.f188641h) != null && n0Var.w() != null && imageGalleryUI.f188641h.w().isVideo()) {
            if (i17 > 20) {
                imageGalleryUI.P1.setEnable(false);
            } else {
                imageGalleryUI.P1.setEnable(true);
            }
        }
        if (!this.f189218e && i17 > 0) {
            this.f189218e = true;
        }
        try {
            n0 n0Var2 = imageGalleryUI.f188641h;
            if (n0Var2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "adapter is null return", null);
                return;
            }
            if (n0Var2.f189147o == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "adapter.mImageHandler is null return", null);
                return;
            }
            n0Var2.f189155w.f849d.onPageScrolled(i16, f16, i17);
            n0 n0Var3 = imageGalleryUI.f188641h;
            if (n0Var3 != null && imageGalleryUI.P3) {
                float f17 = imageGalleryUI.Q3;
                if (f17 > 0.0f) {
                    if (f16 > f17) {
                        i16++;
                        this.f189217d = true;
                    } else {
                        this.f189217d = false;
                    }
                    if (n0Var3.f189147o.F(n0Var3.y(i16)) == 0) {
                        n0 n0Var4 = imageGalleryUI.f188641h;
                        if (!n0Var4.W(i16)) {
                            n0Var4.f189147o.k(i16);
                        }
                    }
                    imageGalleryUI.P3 = false;
                }
            }
            if (!imageGalleryUI.P3 && (t2Var = imageGalleryUI.Y2) != null) {
                t2Var.e(f16, this.f189217d);
            }
            imageGalleryUI.Q3 = f16;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "load neighbor image failed, t = " + th6.getMessage(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v26, types: [u40.s] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4, types: [int] */
    /* JADX WARN: Type inference failed for: r18v5 */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) throws Exception {
        boolean z16;
        boolean z17;
        Object[] objArr;
        com.tencent.mm.storage.i8 i8VarW;
        n0 n0Var;
        ImageGalleryUI imageGalleryUI = this.f189219f;
        if (imageGalleryUI.f188641h == null) {
            return;
        }
        imageGalleryUI.D8();
        ImageGalleryUI imageGalleryUI2 = this.f189219f;
        t2 t2Var = imageGalleryUI2.Y2;
        if (t2Var != null) {
            t2Var.f189352c = i16;
            imageGalleryUI2.U6(i16);
            m0 m0Var = this.f189219f.f188641h.f189148p;
            if (m0Var != null && (m0Var instanceof w9)) {
                ((w9) m0Var).N(null);
            }
        }
        this.f189219f.K1 = false;
        if (w9.I()) {
            ImageGalleryUI imageGalleryUI3 = this.f189219f;
            imageGalleryUI3.f188651j4.removeCallbacks(imageGalleryUI3.f188627d3);
            n0 n0Var2 = this.f189219f.f188641h;
            if (n0Var2 != null && n0Var2.w() != null && this.f189219f.f188641h.w().isVideo()) {
                ImageGalleryUI imageGalleryUI4 = this.f189219f;
                imageGalleryUI4.f188651j4.postDelayed(imageGalleryUI4.f188627d3, 2000L);
                if (this.f189219f.f188641h.v() != null && this.f189219f.f188641h.v().f188966p != null) {
                    ((d74.d) this.f189219f.f188641h.v().f188966p).setVideoSpeedRatio(1.0f);
                }
            }
        }
        if (this.f189219f.w7()) {
            ImageGalleryUI imageGalleryUI5 = this.f189219f;
            if (imageGalleryUI5.P1 != null && (n0Var = imageGalleryUI5.f188641h) != null && n0Var.w() != null) {
                if (this.f189219f.f188641h.w().isVideo()) {
                    k kVar = k.f189055a;
                    k.f189058d = Long.valueOf(this.f189219f.f188641h.w().getMsgId());
                    o oVar = o.f189202a;
                    this.f189219f.f188641h.w().getClass();
                    this.f189219f.P1.setEnable(true);
                    if (this.f189219f.P1.getLongPressListener() == null) {
                        this.f189219f.P1.setLongPressListener(new m6(this));
                    }
                    ImageGalleryUI imageGalleryUI6 = this.f189219f;
                    imageGalleryUI6.f188673q = false;
                    imageGalleryUI6.f188665o.setLongClickOverListener(null);
                } else if (this.f189219f.f188641h.w().L2()) {
                    k.f189058d = null;
                    o oVar2 = o.f189202a;
                    this.f189219f.P1.setEnable(false);
                    this.f189219f.P1.setLongPressListener(null);
                    ImageGalleryUI imageGalleryUI7 = this.f189219f;
                    if (!imageGalleryUI7.f188673q) {
                        imageGalleryUI7.f188673q = true;
                        imageGalleryUI7.f188665o.setLongClickOverListener(new n6(this));
                    }
                }
            }
        }
        this.f189219f.N.setVisibility(8);
        View view = this.f189219f.Q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$69", "onPageSelected", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$69", "onPageSelected", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m0 m0Var2 = this.f189219f.f188641h.f189148p;
        if (m0Var2 != null && (i8VarW = m0Var2.f188867d.w()) != null) {
            t64.k kVarA = k.f189055a.a(i8VarW.getMsgId());
            if (kVarA != null && !kVarA.f361784f) {
                kVarA.f361790l = m0Var2;
                ImageGalleryUI imageGalleryUI8 = m0Var2.f188867d.f189142g;
                int iL = aw0.b3.l(i8VarW.I0());
                imageGalleryUI8.getClass();
                ft2.p0.m().c(new m7(imageGalleryUI8, iL));
            }
        }
        this.f189219f.H8(i16);
        ImageGalleryUI imageGalleryUI9 = this.f189219f;
        if (!imageGalleryUI9.O3) {
            wy4.q.f418211a.b(imageGalleryUI9.f188637g ? 2 : 1);
        }
        ImageGalleryUI imageGalleryUI10 = this.f189219f;
        if (imageGalleryUI10.M3 != i16) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = imageGalleryUI10.f188638g2;
            if (i1Var != null && i1Var.i()) {
                this.f189219f.f188638g2.t();
            }
            ImageGalleryUI imageGalleryUI11 = this.f189219f;
            imageGalleryUI11.getClass();
            ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
            imageGalleryUI11.V.setVisibility(8);
            ImageGalleryUI imageGalleryUI12 = this.f189219f;
            if (!imageGalleryUI12.O3) {
                imageGalleryUI12.F8();
                this.f189219f.r8();
                this.f189219f.U2.e(2, w1.v(this.f189219f.f188641h.w()));
                ImageGalleryUI imageGalleryUI13 = this.f189219f;
                int i17 = imageGalleryUI13.I;
                if (i17 != 0 && i17 != 4 && (!imageGalleryUI13.f188663n2.f(i17) || !imageGalleryUI13.f188663n2.a(imageGalleryUI13.I))) {
                    int i18 = imageGalleryUI13.f188666o2 + 1;
                    imageGalleryUI13.f188666o2 = i18;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "checkQuickButtonWhenPageChanged not valid %d, currentButtonType: %d", Integer.valueOf(i18), Integer.valueOf(imageGalleryUI13.I));
                    if (imageGalleryUI13.f188666o2 >= 2) {
                        imageGalleryUI13.b8(0, false);
                        imageGalleryUI13.f188666o2 = 0;
                    }
                }
                ImageGalleryUI imageGalleryUI14 = this.f189219f;
                com.tencent.mm.storage.i8 i8VarY = imageGalleryUI14.f188641h.y(imageGalleryUI14.M3);
                if (i8VarY != null && (i8VarY.isVideo() || i8VarY.L2())) {
                    ImageGalleryUI imageGalleryUI15 = this.f189219f;
                    ?? r18 = imageGalleryUI15.f188683s2 ? 3 : (imageGalleryUI15.f188641h.w() == null || i8VarY.getMsgId() == this.f189219f.f188641h.w().getMsgId()) ? imageGalleryUI15.f188687t2 : 2;
                    v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
                    ImageGalleryUI imageGalleryUI16 = this.f189219f;
                    ((u40.s) vVar).Pa(imageGalleryUI16, i8VarY, 1, 4, r18, imageGalleryUI16.V6(i8VarY));
                }
            }
            ImageGalleryUI imageGalleryUI17 = this.f189219f;
            zx4.t tVar = imageGalleryUI17.f188663n2;
            tVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageScanButtonStatusManager", "resetSet", null);
            tVar.h(1);
            tVar.h(5);
            tVar.h(2);
            tVar.h(3);
            tVar.h(4);
            tVar.h(6);
            Iterator it = tVar.f448125a.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                tVar.b(iIntValue);
                zx4.i iVar = (zx4.i) tVar.f448126b.get(Integer.valueOf(iIntValue));
                if (iVar != null) {
                    ((zx4.j) iVar).f448077b = true;
                }
            }
            zx4.y0 y0Var = imageGalleryUI17.f188646i2;
            y0Var.f448151a.clear();
            y0Var.f448152b = null;
            y0Var.f448153c = null;
            imageGalleryUI17.D2 = false;
            imageGalleryUI17.E2 = 0;
            z7 z7Var = imageGalleryUI17.D3;
            z7Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "reset#ScanState", null);
            z7Var.f189564a = 0;
            imageGalleryUI17.G = null;
            ImageGalleryUI imageGalleryUI18 = this.f189219f;
            imageGalleryUI18.C2 = false;
            if (imageGalleryUI18.F2 == 1) {
                imageGalleryUI18.q7(false);
            }
            ImageGalleryUI imageGalleryUI19 = this.f189219f;
            imageGalleryUI19.F2 = 0;
            imageGalleryUI19.B2 = 0;
        }
        if (this.f189219f.f188641h.e(i16) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "onPageSelected the view is null, position = %s ", Integer.valueOf(i16));
        }
        ImageGalleryUI imageGalleryUI20 = this.f189219f;
        imageGalleryUI20.f188641h.w();
        imageGalleryUI20.f188665o.setGalleryScaleListener(new y4(imageGalleryUI20));
        ImageGalleryUI imageGalleryUI21 = this.f189219f;
        imageGalleryUI21.t9(imageGalleryUI21.M3);
        ImageGalleryUI imageGalleryUI22 = this.f189219f;
        imageGalleryUI22.f188711z.d(imageGalleryUI22, imageGalleryUI22.M3, i16);
        ImageGalleryUI imageGalleryUI23 = this.f189219f;
        imageGalleryUI23.M3 = i16;
        imageGalleryUI23.Q3 = 0.0f;
        n0 n0Var3 = imageGalleryUI23.f188641h;
        if (n0Var3 != null) {
            n0Var3.f189148p.y();
            n0Var3.f189149q.s();
            com.tencent.mm.storage.i8 msg = this.f189219f.f188641h.y(i16);
            if (msg != null) {
                this.f189219f.E = msg.getMsgId();
                this.f189219f.F = msg.V0();
                this.f189219f.I1 = msg.P0();
                ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(msg.V0(), 1);
                ImageGalleryUI imageGalleryUI24 = this.f189219f;
                n0 n0Var4 = imageGalleryUI24.f188641h;
                imageGalleryUI24.f188662n = n0.C(msg);
                KV17560Reporter.c(this.f189219f).f196445h = com.tencent.mm.sdk.platformtools.x8.q0(this.f189219f.I1);
            }
            ImageGalleryUI imageGalleryUI25 = this.f189219f;
            if (imageGalleryUI25.f188683s2) {
                a25.a.f809d = 3;
            } else if (imageGalleryUI25.f188687t2) {
                a25.a.f809d = 1;
            }
            if (n0.M(msg) || n0.H(msg) || n0.L(msg)) {
                ImageGalleryUI imageGalleryUI26 = this.f189219f;
                View viewB7 = imageGalleryUI26.B7(imageGalleryUI26.f188641h, imageGalleryUI26.f188665o);
                if (viewB7 != null && (viewB7 instanceof tw4.f0)) {
                    if (viewB7 instanceof MultiTouchImageView) {
                        ((MultiTouchImageView) viewB7).i();
                    } else if (viewB7 instanceof WxImageView) {
                        ((WxImageView) viewB7).i();
                    }
                }
                ImageGalleryUI imageGalleryUI27 = this.f189219f;
                View viewT6 = ImageGalleryUI.T6(imageGalleryUI27, imageGalleryUI27.f188641h, imageGalleryUI27.f188665o);
                if (viewT6 instanceof WxImageView) {
                    z17 = false;
                    ((WxImageView) viewT6).setDrawFullSampleSizeBitmap(false);
                } else {
                    z17 = false;
                }
                String strO2 = this.f189219f.o2();
                this.f189219f.h7(strO2, z17);
                ImageGalleryUI imageGalleryUI28 = this.f189219f;
                String strI = com.tencent.mm.vfs.w6.i(strO2, z17);
                ImageGalleryUI imageGalleryUI29 = this.f189219f;
                imageGalleryUI28.l7(1, viewB7, strI, imageGalleryUI29.G, false, imageGalleryUI29.f188635f3);
                jp1.t tVar2 = (jp1.t) bv4.n0.c(jp1.t.class);
                boolean z18 = g1.f188928o != i16;
                we3.x xVar = (we3.x) tVar2;
                xVar.getClass();
                if (rg0.j1.a()) {
                    if (ff3.k.f228714a.c(1, msg.V0()) == 0) {
                        we3.n nVar = (we3.n) bv4.n0.c(we3.n.class);
                        nVar.requireAccountInitialized();
                        if (nVar.f391484u != null) {
                            we3.n nVar2 = (we3.n) bv4.n0.c(we3.n.class);
                            nVar2.requireAccountInitialized();
                            nVar2.f391484u.a(new we3.u(xVar, msg, z18));
                        }
                    } else if (msg.getMsgId() > 0 && msg.J0() == 0) {
                        ((we3.n) bv4.n0.c(we3.n.class)).Fa();
                        ((rd5.t0) rd5.t0.f344539d).g(new ff3.a(msg, z18));
                    }
                }
                ImageGalleryUI.P6(this.f189219f, msg.getMsgId(), msg.V0());
                ImageGalleryUI imageGalleryUI30 = this.f189219f;
                String strZ7 = imageGalleryUI30.z7();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "checkImageItemSourceUrl url: %s", strZ7);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strZ7) || com.tencent.mm.modelimage.y0.a(strZ7)) {
                    imageGalleryUI30.f188663n2.i(6, 2);
                } else {
                    imageGalleryUI30.f188663n2.i(6, 1);
                }
                imageGalleryUI30.d7(6, false);
                ImageGalleryUI imageGalleryUI31 = this.f189219f;
                if (!imageGalleryUI31.f188696v3) {
                    ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ka(this.f189219f, msg, 1, 2);
                } else if (imageGalleryUI31.f188683s2) {
                    ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ka(this.f189219f, msg, 1, 3);
                } else if (imageGalleryUI31.f188687t2) {
                    ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ka(this.f189219f, msg, 1, 1);
                }
                KV17560Reporter.c(this.f189219f).f196446i = com.tencent.mm.ui.report.b0.Image;
            } else if (n0.O(msg)) {
                this.f189219f.H1 = System.currentTimeMillis();
                ImageGalleryUI imageGalleryUI32 = this.f189219f;
                if (!imageGalleryUI32.f188696v3) {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this.f189219f.L1, "report_scene", 2);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this.f189219f.J1, "report_scene", 2);
                    RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = this.f189219f.D1;
                    if (redesignVideoPlayerSeekBar instanceof RedesignVideoPlayerSeekBarWithAnimation) {
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd((RedesignVideoPlayerSeekBarWithAnimation) redesignVideoPlayerSeekBar, "report_scene", 2);
                    }
                    wy4.p.f418195q = 2;
                    ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ka(this.f189219f, msg, 1, 2);
                } else if (imageGalleryUI32.f188683s2) {
                    ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ka(this.f189219f, msg, 1, 3);
                } else if (imageGalleryUI32.f188687t2) {
                    ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ka(this.f189219f, msg, 1, 1);
                }
                ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).getClass();
                if (msg != null && msg.getMsgId() > 0 && msg.J0() == 0) {
                    ((we3.n) bv4.n0.c(we3.n.class)).Fa();
                    ((we3.n) bv4.n0.c(we3.n.class)).Fa();
                    String str = msg.P0() + "_3";
                    we3.n nVar3 = (we3.n) bv4.n0.c(we3.n.class);
                    nVar3.requireAccountInitialized();
                    nVar3.A.N3(str);
                    we3.n nVar4 = (we3.n) bv4.n0.c(we3.n.class);
                    nVar4.requireAccountInitialized();
                    nVar4.B.d(msg.getMsgId(), 3, msg.P0());
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CPreDownloadPLC", "c2c pre download: video msg open, msgId:" + msg.getMsgId(), null);
                }
                boolean z19 = g1.f188928o != i16;
                kotlin.jvm.internal.o.g(msg, "msg");
                ((rd5.t0) rd5.t0.f344539d).g(new fs4.p(msg, z19));
                KV17560Reporter.c(this.f189219f).f196446i = com.tencent.mm.ui.report.b0.Video;
            }
            if (msg != null) {
                this.f189219f.G8(msg.getMsgId());
            }
            n0 n0Var5 = this.f189219f.f188641h;
            if (n0Var5 != null) {
                com.tencent.mm.modelimage.e0 e0VarX = n0Var5.x(msg, false);
                if (this.f189219f.f188641h.J(msg, e0VarX)) {
                    ((c30.i) ((d30.d0) bv4.n0.c(d30.d0.class))).getClass();
                    int i19 = com.tencent.mm.modelimage.f0.d(e0VarX).f66879d;
                    long j16 = i19 != 0 ? ((r2.f66878c * 100) / i19) - 1 : 0L;
                    System.currentTimeMillis();
                    ImageGalleryUI imageGalleryUI33 = this.f189219f;
                    imageGalleryUI33.c8();
                    imageGalleryUI33.e9(false);
                    imageGalleryUI33.S8((int) j16);
                } else {
                    objArr = null;
                }
            } else {
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "[arthurdan.ImageGallery] Notice!!! adapter is null", null);
            }
            if (msg == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "update footer fail, msg is null, position = " + i16, objArr);
            } else {
                KV17560Reporter.c(this.f189219f).b(com.tencent.mm.ui.report.c0.Preview);
                this.f189219f.p9(i16, msg, !r3.O3);
                this.f189219f.O3 = false;
            }
        }
        n0 n0Var6 = this.f189219f.f188641h;
        if (n0Var6 != null) {
            w1 w1Var = n0Var6.f189147o;
            if (w1Var != null && n0.M(n0Var6.y(i16))) {
                w1Var.f189467h.onPageSelected(i16);
            }
            a25.q qVar = n0Var6.f189155w;
            qVar.f849d.onPageSelected(i16);
            a25.i iVar2 = qVar.f848c;
            if (iVar2 != null) {
                iVar2.a(i16);
            }
            if (n0.L(this.f189219f.f188641h.w())) {
                z16 = false;
                this.f189219f.f188665o.setEnableGalleryScale(false);
            } else {
                z16 = false;
                this.f189219f.f188665o.setEnableGalleryScale(true);
            }
        } else {
            z16 = false;
        }
        ImageGalleryUI imageGalleryUI34 = this.f189219f;
        n0 n0Var7 = imageGalleryUI34.f188641h;
        if (n0Var7 != null) {
            Boolean boolB = n0Var7.B(n0Var7.y(imageGalleryUI34.M3));
            ImageGalleryUI imageGalleryUI35 = this.f189219f;
            imageGalleryUI35.Z6(imageGalleryUI35.f188641h.y(imageGalleryUI35.M3), boolB == null ? z16 : boolB.booleanValue());
            this.f189219f.j7();
        }
    }
}
