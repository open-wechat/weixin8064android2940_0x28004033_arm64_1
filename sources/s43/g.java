package s43;

import a53.m;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import b25.h0;
import b25.t;
import b25.w;
import c53.l;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.image.SwitchableImageContainer;
import com.tencent.mm.plugin.media.live.LiveSwitchableContainer;
import com.tencent.mm.plugin.media.view.SampleHDImageView;
import com.tencent.mm.plugin.media.view.download.MediaDownloadText;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import hl.a1;
import java.util.LinkedHashMap;
import java.util.Map;
import l43.k;
import l43.p;
import l43.r;
import l43.v;
import p43.o;
import p53.r1;
import ph5.q0;

/* loaded from: classes3.dex */
public final class g extends l43.e implements c, t43.g, j53.d, j55.g, o {

    /* renamed from: o */
    public a1 f351779o;

    /* renamed from: p */
    public zy0.c f351780p;

    /* renamed from: q */
    public String f351781q;

    /* renamed from: r */
    public String f351782r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p apiCenter) {
        super(apiCenter, "MediaGallery.LivePreviewLayer");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        this.f351781q = "";
        this.f351782r = "";
    }

    @Override // l43.e, l43.l
    public void B() {
        this.f295707n = true;
        a1 a1Var = this.f351779o;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var.d().setEnabled(true);
        z43.a aVar = (z43.a) D(z43.a.class);
        if (aVar == null) {
            return;
        }
        aVar.F1(new f(this));
    }

    @Override // l43.e
    public View E(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e_6, (ViewGroup) null);
        this.f351779o = new a1(viewInflate);
        kotlin.jvm.internal.o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    public final void M(String str) {
        k kVar;
        t43.c cVar;
        String str2;
        int i16;
        r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null) {
            return;
        }
        a1 a1Var = this.f351779o;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var.i().setVisibility(4);
        a1 a1Var2 = this.f351779o;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var2.e().setVisibility(8);
        a1 a1Var3 = this.f351779o;
        if (a1Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var3.a().setVisibility(8);
        a1 a1Var4 = this.f351779o;
        if (a1Var4 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var4.b().setVisibility(0);
        a1 a1Var5 = this.f351779o;
        if (a1Var5 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        if (a1Var5.f262469e == null) {
            a1Var5.f262469e = (WeImageView) a1Var5.f262465a.findViewById(R.id.tde);
        }
        a1Var5.f262469e.setImageResource(R.raw.image_download_fail_icon);
        a1 a1Var6 = this.f351779o;
        if (a1Var6 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var6.c().setText(F().getString(R.string.fjg));
        if (str != null) {
            a1 a1Var7 = this.f351779o;
            if (a1Var7 != null) {
                a1Var7.c().setText(str);
                return;
            } else {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
        }
        t43.a aVar = (t43.a) D(t43.a.class);
        if (aVar != null) {
            h0 h0Var = (h0) aVar;
            q43.f fVarE = kVar.e();
            String strC = fVarE != null ? fVarE.c() : null;
            w wVar = (w) kVar;
            if (strC == null || !w6.k(strC)) {
                i16 = R.string.g0a;
            } else {
                i8 i8Var = wVar.f11436a;
                if (r1.a(i8Var)) {
                    i16 = R.string.nxh;
                } else if (i8Var.C2()) {
                    i16 = R.string.g07;
                } else {
                    ql3.f.INSTANCE.c(31328, 1, 5000);
                    i16 = R.string.g08;
                }
            }
            String string = h0Var.getActivity().getString(i16);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            cVar = new t43.c(string);
        } else {
            cVar = null;
        }
        if (cVar == null || (str2 = cVar.f361413a) == null) {
            return;
        }
        if (str2.length() > 0) {
            a1 a1Var8 = this.f351779o;
            if (a1Var8 != null) {
                a1Var8.c().setText(str2);
            } else {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
        }
    }

    public final void N(d53.c cVar, q43.f fVar) {
        z43.a aVar;
        K("resetUI", new Object[0]);
        a1 a1Var = this.f351779o;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var.b().setVisibility(8);
        a1 a1Var2 = this.f351779o;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var2.a().setVisibility(8);
        a1 a1Var3 = this.f351779o;
        if (a1Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var3.a().setProgress(0);
        c53.e eVar = (c53.e) this.f295700d.a(c53.e.class);
        if (eVar != null) {
            ((l) eVar).S();
        }
        K("onVideoLoadSuccess", new Object[0]);
        r rVar = this.f295706m;
        if (rVar != null && rVar.f295713c) {
            String mediaId = fVar.f333064b;
            String str = fVar.f333066d;
            q43.g gVar = fVar.f333068f;
            Map pathMap = (1 & 16) != 0 ? q0.f327432d : fVar.f333063a;
            String previewPath = (16 & 4) != 0 ? "" : fVar.f333065c;
            String detectPath = (8 & 16) != 0 ? "" : str;
            q43.l detectType = (16 & 16) != 0 ? q43.l.f333082d : null;
            q43.g loadStrategy = (16 & 32) != 0 ? new q43.a() : gVar;
            kotlin.jvm.internal.o.g(pathMap, "pathMap");
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            kotlin.jvm.internal.o.g(previewPath, "previewPath");
            kotlin.jvm.internal.o.g(detectPath, "detectPath");
            kotlin.jvm.internal.o.g(detectType, "detectType");
            kotlin.jvm.internal.o.g(loadStrategy, "loadStrategy");
            q43.l lVar = q43.l.f333086h;
            q43.f fVar2 = new q43.f(pathMap, mediaId, previewPath, detectPath, null, loadStrategy, 16, null);
            String str2 = (String) fVar2.f333063a.get(lVar);
            if (str2 == null) {
                str2 = "";
            }
            fVar2.f333066d = str2;
            fVar2.f333067e = lVar;
            fVar2.f333068f = new q43.a();
            a1 a1Var4 = this.f351779o;
            if (a1Var4 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            a1Var4.i().e(fVar2);
            r rVar2 = this.f295706m;
            if (rVar2 != null) {
                rVar2.f295713c = false;
            }
        }
        a1 a1Var5 = this.f351779o;
        if (a1Var5 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var5.i().e(fVar);
        String strC = fVar.c();
        if (this.f295707n && (aVar = (z43.a) D(z43.a.class)) != null) {
            aVar.w2(strC);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O(q43.f r5) {
        /*
            r4 = this;
            zy0.c r0 = r4.f351780p
            if (r0 == 0) goto L16
            zy0.b r0 = (zy0.b) r0
            java.lang.Class<az0.p> r1 = az0.p.class
            az0.x r0 = r0.a(r1)
            az0.p r0 = (az0.p) r0
            boolean r0 = r0.k()
            r1 = 1
            if (r0 != r1) goto L16
            goto L17
        L16:
            r1 = 0
        L17:
            r0 = 0
            java.lang.String r2 = "rootVB"
            if (r1 == 0) goto L36
            zy0.c r1 = r4.f351780p
            if (r1 == 0) goto L25
            zy0.b r1 = (zy0.b) r1
            r1.b()
        L25:
            hl.a1 r1 = r4.f351779o
            if (r1 == 0) goto L32
            android.widget.RelativeLayout r1 = r1.e()
            r3 = 4
            r1.setVisibility(r3)
            goto L36
        L32:
            kotlin.jvm.internal.o.o(r2)
            throw r0
        L36:
            hl.a1 r1 = r4.f351779o
            if (r1 == 0) goto L42
            com.tencent.mm.plugin.media.image.SwitchableImageContainer r0 = r1.i()
            r0.e(r5)
            return
        L42:
            kotlin.jvm.internal.o.o(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s43.g.O(q43.f):void");
    }

    public void P() {
        k kVar;
        t43.a aVar;
        r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || (aVar = (t43.a) D(t43.a.class)) == null) {
            return;
        }
        ((h0) aVar).U3(kVar, this);
    }

    public final void Q(boolean z16) {
        k kVar;
        t43.d dVar;
        float height;
        a1 a1Var = this.f351779o;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        MultiTouchImageView multiTouchImageViewG = a1Var.g();
        kotlin.jvm.internal.o.f(multiTouchImageViewG, "getNormalImage(...)");
        a1 a1Var2 = this.f351779o;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        PreviewGestureContainer previewGestureContainerD = a1Var2.d();
        kotlin.jvm.internal.o.f(previewGestureContainerD, "getLiveGestureContainer(...)");
        a1 a1Var3 = this.f351779o;
        if (a1Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        LiveSwitchableContainer liveSwitchableContainerF = a1Var3.f();
        kotlin.jvm.internal.o.f(liveSwitchableContainerF, "getLiveSwitchableContainer(...)");
        a1 a1Var4 = this.f351779o;
        if (a1Var4 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        SwitchableImageContainer switchableImageContainerI = a1Var4.i();
        MultiTouchImageView multiTouchImageView = switchableImageContainerI.f139786d;
        if (multiTouchImageView != null) {
            multiTouchImageView.i();
        }
        WxImageView wxImageView = switchableImageContainerI.sampleImageView;
        if (wxImageView != null) {
            wxImageView.i();
        }
        r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null) {
            return;
        }
        t43.a aVar = (t43.a) D(t43.a.class);
        if (aVar != null) {
            h0 h0Var = (h0) aVar;
            dVar = (t43.d) ((LinkedHashMap) h0Var.f11403h).get(h0Var.L3(kVar));
        } else {
            dVar = null;
        }
        int imageWidth = dVar != null ? dVar.f361417d : multiTouchImageViewG.getImageWidth();
        int imageHeight = dVar != null ? dVar.f361418e : multiTouchImageViewG.getImageHeight();
        Boolean boolValueOf = (Float.isNaN(multiTouchImageViewG.f186058q) || Float.isInfinite(multiTouchImageViewG.f186058q)) ? null : Boolean.valueOf(multiTouchImageViewG.G);
        boolean zBooleanValue = boolValueOf == null ? false : boolValueOf.booleanValue();
        float f16 = 1.0f;
        if (imageWidth <= 0 || imageHeight <= 0) {
            previewGestureContainerD.setLongVertical(zBooleanValue);
            previewGestureContainerD.M(liveSwitchableContainerF, 1.0f, 1.0f, false);
            K("resetGesture default, isLongVerticalImage=" + zBooleanValue, new Object[0]);
            return;
        }
        float f17 = imageHeight / imageWidth;
        boolean z17 = f17 > 2.2f || zBooleanValue;
        K("resetGesture removeListener containerWH: " + liveSwitchableContainerF.getWidth() + '-' + liveSwitchableContainerF.getHeight() + ", contentWH: " + imageWidth + '-' + imageHeight + ", isScreenVertical: " + z16 + " imageRatio:" + f17 + " isLongVertical: " + z17, new Object[0]);
        if (!z16 || z17) {
            float width = liveSwitchableContainerF.getWidth() / (liveSwitchableContainerF.getHeight() / f17);
            a1 a1Var5 = this.f351779o;
            if (a1Var5 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            a1Var5.h().U = true;
            a1 a1Var6 = this.f351779o;
            if (a1Var6 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            a1Var6.h().invalidate();
            a1 a1Var7 = this.f351779o;
            if (a1Var7 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = a1Var7.e().getLayoutParams();
            layoutParams.height = -1;
            layoutParams.width = ((int) (liveSwitchableContainerF.getHeight() / f17)) + 2;
            f16 = width;
            height = 1.0f;
        } else {
            height = liveSwitchableContainerF.getHeight() / (liveSwitchableContainerF.getWidth() * f17);
            a1 a1Var8 = this.f351779o;
            if (a1Var8 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            a1Var8.h().invalidate();
            a1 a1Var9 = this.f351779o;
            if (a1Var9 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = a1Var9.e().getLayoutParams();
            layoutParams2.height = ((int) (liveSwitchableContainerF.getWidth() * f17)) + 2;
            layoutParams2.width = -1;
        }
        previewGestureContainerD.setScaleConfig(new j53.l(0.0f, 0.75f, 2.0f, 0.0f, 9, null));
        previewGestureContainerD.setLongVertical(false);
        previewGestureContainerD.M(liveSwitchableContainerF, f16, height, true);
    }

    @Override // l43.e, l43.l
    public void b(r bindContext) {
        kotlin.jvm.internal.o.g(bindContext, "bindContext");
        super.b(bindContext);
        a1 a1Var = this.f351779o;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var.e().setVisibility(4);
        a1 a1Var2 = this.f351779o;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var2.b().setVisibility(4);
        a1 a1Var3 = this.f351779o;
        if (a1Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var3.i().setVisibility(0);
        P();
    }

    @Override // t43.g
    public void d(d53.c videoParam, q43.f imageParam, t43.e state, t43.f extraInfo) {
        k kVar;
        k kVar2;
        kotlin.jvm.internal.o.g(videoParam, "videoParam");
        kotlin.jvm.internal.o.g(imageParam, "imageParam");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(extraInfo, "extraInfo");
        r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null) {
            return;
        }
        String id6 = kVar.getId();
        String str = videoParam.f208198a;
        if (!kotlin.jvm.internal.o.b(str, id6)) {
            J("onStateChanged apply abort. callback id: " + str + ", mediaId: " + kVar.getId(), new Object[0]);
            return;
        }
        J("onLiveStateChanged apply: " + state.name() + " mediaId: " + kVar.getId() + " mediaLevel: " + kVar.getLevel().name(), new Object[0]);
        if (state == t43.e.f361428p || state == t43.e.f361427o) {
            a aVar = (a) f(a.class);
            if (aVar != null) {
                ((t) aVar).d0(state, new t43.f(null, null, 0, 0.0f, 15, null));
            }
            M(null);
            return;
        }
        t43.a aVar2 = (t43.a) D(t43.a.class);
        t43.b bVarR3 = aVar2 != null ? ((h0) aVar2).R3(kVar) : null;
        a aVar3 = (a) f(a.class);
        if (aVar3 != null) {
            t tVar = (t) aVar3;
            i53.a aVar4 = tVar.f11430w;
            if (aVar4 != null) {
                MediaDownloadText mediaDownloadText = (MediaDownloadText) aVar4;
                mediaDownloadText.liveInfo = bVarR3;
                mediaDownloadText.d();
            }
            tVar.Z();
        }
        a aVar5 = (a) f(a.class);
        if (aVar5 != null) {
            ((t) aVar5).d0(state, extraInfo);
        }
        v level = kVar.getLevel();
        v vVar = v.f295722d;
        if (level != vVar) {
            int iOrdinal = state.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                N(videoParam, imageParam);
                return;
            }
            if (iOrdinal != 6) {
                if (iOrdinal != 7) {
                    return;
                }
                O(imageParam);
                return;
            } else {
                r rVar2 = this.f295706m;
                if (rVar2 == null || (kVar2 = rVar2.f295711a) == null) {
                    return;
                }
                kVar2.b(vVar);
                return;
            }
        }
        int iOrdinal2 = state.ordinal();
        if (iOrdinal2 != 1) {
            if (iOrdinal2 == 3) {
                a1 a1Var = this.f351779o;
                if (a1Var == null) {
                    kotlin.jvm.internal.o.o("rootVB");
                    throw null;
                }
                a1Var.e().setVisibility(8);
                a1 a1Var2 = this.f351779o;
                if (a1Var2 == null) {
                    kotlin.jvm.internal.o.o("rootVB");
                    throw null;
                }
                a1Var2.a().setVisibility(0);
                a1 a1Var3 = this.f351779o;
                if (a1Var3 != null) {
                    a1Var3.a().setProgress(0);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("rootVB");
                    throw null;
                }
            }
            if (iOrdinal2 != 4) {
                if (iOrdinal2 == 5) {
                    M(F().getString(R.string.g09));
                    return;
                } else {
                    if (iOrdinal2 != 6) {
                        if (iOrdinal2 != 7) {
                            M(null);
                            return;
                        } else {
                            O(imageParam);
                            return;
                        }
                    }
                    return;
                }
            }
        }
        N(videoParam, imageParam);
    }

    @Override // l43.e, l43.l
    public void h() {
        this.f295707n = false;
        zy0.c cVar = this.f351780p;
        if (cVar != null) {
            ((zy0.b) cVar).b();
        }
        a1 a1Var = this.f351779o;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var.d().setEnabled(false);
        a1 a1Var2 = this.f351779o;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        SwitchableImageContainer switchableImageContainerI = a1Var2.i();
        MultiTouchImageView multiTouchImageView = switchableImageContainerI.f139786d;
        if (multiTouchImageView != null) {
            multiTouchImageView.i();
        }
        WxImageView wxImageView = switchableImageContainerI.sampleImageView;
        if (wxImageView != null) {
            wxImageView.i();
        }
        L();
    }

    @Override // j53.d
    public void j(MotionEvent e16) {
        k kVar;
        m mVar;
        kotlin.jvm.internal.o.g(e16, "e");
        r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || (mVar = (m) D(m.class)) == null) {
            return;
        }
        mVar.L(kVar, this.f295700d);
    }

    @Override // l43.l
    public j53.b k() {
        a1 a1Var = this.f351779o;
        if (a1Var != null) {
            return a1Var.d();
        }
        kotlin.jvm.internal.o.o("rootVB");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0088  */
    @Override // j55.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScroll(float r10, float r11) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s43.g.onScroll(float, float):void");
    }

    @Override // l43.l
    public void p(float f16) {
        zy0.c cVar;
        if (f16 > 0.5f || (cVar = this.f351780p) == null) {
            return;
        }
        ((zy0.b) cVar).b();
    }

    @Override // p43.o
    public void r(q43.f param) {
        kotlin.jvm.internal.o.g(param, "param");
        s65.a1.f(new e(this));
    }

    @Override // l43.e, l43.l
    public void recycle() {
        super.recycle();
        zy0.c cVar = this.f351780p;
        if (cVar != null) {
            ((zy0.b) cVar).b();
        }
        zy0.c cVar2 = this.f351780p;
        if (cVar2 != null) {
            ((zy0.b) cVar2).e();
        }
        a1 a1Var = this.f351779o;
        if (a1Var != null) {
            a1Var.d().setEnabled(false);
        } else {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
    }

    @Override // l43.e, l43.l
    public void s(View parentView) {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        super.s(parentView);
        a1 a1Var = this.f351779o;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        a1Var.g().setCustomScaleType(ImageView.ScaleType.FIT_CENTER);
        a1 a1Var2 = this.f351779o;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        SwitchableImageContainer switchableImageContainerI = a1Var2.i();
        q43.d dVar = (q43.d) D(q43.d.class);
        switchableImageContainerI.setInnerLoader(dVar != null ? dVar.create() : null);
        a1 a1Var3 = this.f351779o;
        if (a1Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        switchableImageContainerI.setSampleImageView(a1Var3.h());
        WxImageView sampleImageView = switchableImageContainerI.getSampleImageView();
        if (sampleImageView != null) {
            sampleImageView.setDoubleTabZoomToNormal(true);
        }
        switchableImageContainerI.d();
        switchableImageContainerI.setListener(this);
        a1 a1Var4 = this.f351779o;
        if (a1Var4 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        LiveSwitchableContainer liveSwitchableContainerF = a1Var4.f();
        a1 a1Var5 = this.f351779o;
        if (a1Var5 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        liveSwitchableContainerF.setDelegate(a1Var5.i());
        a1 a1Var6 = this.f351779o;
        if (a1Var6 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        PreviewGestureContainer previewGestureContainerD = a1Var6.d();
        previewGestureContainerD.setEnableTouch(false);
        previewGestureContainerD.setHasBorder(false);
        previewGestureContainerD.setEnableOverScroll(false);
        previewGestureContainerD.setBackgroundColor(previewGestureContainerD.getContext().getResources().getColor(android.R.color.transparent));
        previewGestureContainerD.setGestureListener(this);
        previewGestureContainerD.setCropLayoutTouchListener(this);
    }

    @Override // l43.e, h53.c
    public void u() {
        K("onVerticalUIApply", new Object[0]);
        Q(true);
    }

    @Override // l43.e, h53.c
    public void v() {
        K("onHorizontalUIApply", new Object[0]);
        Q(false);
    }

    @Override // j55.g
    public void w(float f16, float f17, float f18) {
        PointF imageViewMatrixTranslation;
        PointF imageViewMatrixScale;
        a1 a1Var = this.f351779o;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        SampleHDImageView sampleHDImageViewH = a1Var.h();
        if (sampleHDImageViewH.getVisibility() != 0 || (imageViewMatrixTranslation = sampleHDImageViewH.getImageViewMatrixTranslation()) == null || (imageViewMatrixScale = sampleHDImageViewH.getImageViewMatrixScale()) == null) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.setScale(imageViewMatrixScale.x, imageViewMatrixScale.y);
        matrix.postTranslate(imageViewMatrixTranslation.x, imageViewMatrixTranslation.y);
        matrix.postScale(f16, f16, f17, f18);
        matrix.getValues(new float[9]);
        sampleHDImageViewH.setImageViewMatrix(matrix);
        SubsamplingScaleImageView subsamplingScaleImageView = sampleHDImageViewH.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.refreshRequiredTiles(false);
            sampleHDImageViewH.f64219f.invalidate();
        }
    }

    @Override // j53.d
    public void x(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        l43.o oVar = (l43.o) f(l43.o.class);
        if (oVar != null) {
            oVar.i();
        }
    }
}
