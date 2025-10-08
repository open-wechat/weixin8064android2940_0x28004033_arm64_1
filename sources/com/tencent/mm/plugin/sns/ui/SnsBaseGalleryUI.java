package com.tencent.mm.plugin.sns.ui;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CancelDealQBarStrEvent;
import com.tencent.mm.autogen.events.CancelScanTranslationEvent;
import com.tencent.mm.autogen.events.ReleaseDealQBarStrEvent;
import com.tencent.mm.autogen.events.ScanTranslationEvent;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.autogen.events.SnsOCRImageEvent;
import com.tencent.mm.autogen.events.SnsTranslateImageEvent;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.plugin.scanner.word.ImageWordScanDetailEngine;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMViewPager;
import java.util.ArrayList;
import java.util.Collections;
import wq4.nu2;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class SnsBaseGalleryUI extends MMActivity implements m4, ci, io3.g, com.tencent.mm.plugin.sns.model.h0 {
    public static final /* synthetic */ int R = 0;
    public pe G;
    public MMViewPager I;
    public final ym3.d K;
    public final ym3.e L;
    public final IListener M;
    public final IListener N;
    public final IListener P;
    public final com.tencent.mm.network.s0 Q;

    /* renamed from: f */
    public LinearLayout f157054f;

    /* renamed from: g */
    public o3 f157055g;

    /* renamed from: h */
    public p3 f157056h;

    /* renamed from: i */
    public LinearLayout f157057i;

    /* renamed from: m */
    public c4 f157058m;

    /* renamed from: p */
    public SnsInfoFlip f157061p;

    /* renamed from: q */
    public Button f157062q;

    /* renamed from: s */
    public io3.h f157064s;

    /* renamed from: u */
    public MultiCodeMaskView f157066u;

    /* renamed from: v */
    public ImageView f157067v;

    /* renamed from: w */
    public ImageView f157068w;

    /* renamed from: x */
    public ImageView f157069x;

    /* renamed from: y */
    public ValueAnimator f157070y;

    /* renamed from: e */
    public boolean f157053e = true;

    /* renamed from: n */
    public final boolean f157059n = true;

    /* renamed from: o */
    public boolean f157060o = true;

    /* renamed from: r */
    public int f157063r = 0;

    /* renamed from: t */
    public int f157065t = 0;

    /* renamed from: z */
    public int f157071z = 0;
    public int A = -1;
    public boolean B = false;
    public String C = "";
    public final e3 D = new fe(this);
    public final f3 E = new he(this);
    public final View.OnLongClickListener F = new ie(this);
    public long H = 0;

    /* renamed from: J */
    public ym3.c f157052J = null;

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$10 */
    public class AnonymousClass10 extends IListener<SnsTranslateImageEvent> {
        public AnonymousClass10(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1330515845;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$10");
            SnsTranslateImageEvent snsTranslateImageEvent = (SnsTranslateImageEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$10");
            SnsBaseGalleryUI snsBaseGalleryUI = SnsBaseGalleryUI.this;
            SnsInfoFlip snsInfoFlip = snsBaseGalleryUI.f157061p;
            q84 cntMedia = snsInfoFlip != null ? snsInfoFlip.getCntMedia() : null;
            if (cntMedia != null && snsTranslateImageEvent.f52187g.f212449a.equals(cntMedia.f408099d)) {
                snsBaseGalleryUI.Q6(com.tencent.mm.plugin.sns.model.i1.l(cntMedia));
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$10");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$10");
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$11 */
    public class AnonymousClass11 extends IListener<SnsOCRImageEvent> {
        public AnonymousClass11(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1384491691;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$11");
            SnsOCRImageEvent snsOCRImageEvent = (SnsOCRImageEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$11");
            SnsBaseGalleryUI snsBaseGalleryUI = SnsBaseGalleryUI.this;
            SnsInfoFlip snsInfoFlip = snsBaseGalleryUI.f157061p;
            q84 cntMedia = snsInfoFlip != null ? snsInfoFlip.getCntMedia() : null;
            if (cntMedia != null && snsOCRImageEvent.f52165g.f212868b.equals(cntMedia.f408099d)) {
                dl.fw fwVar = snsOCRImageEvent.f52165g;
                int i16 = fwVar.f212867a;
                String str = fwVar.f212869c;
                SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                SnsMethodCalculate.markStartTimeMs("doOCRImage", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                if (snsBaseGalleryUI.I == null) {
                    SnsInfoFlip snsInfoFlip2 = snsBaseGalleryUI.f157061p;
                    if (snsInfoFlip2 != null) {
                        snsBaseGalleryUI.I = snsInfoFlip2.getGallery();
                    }
                    SnsMethodCalculate.markStartTimeMs("initGallery", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                    MMViewPager mMViewPager = snsBaseGalleryUI.I;
                    if (mMViewPager == null) {
                        SnsMethodCalculate.markEndTimeMs("initGallery", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                    } else {
                        mMViewPager.setDoubleClickListener(new le(snsBaseGalleryUI));
                        SnsMethodCalculate.markEndTimeMs("initGallery", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                    }
                }
                if (snsBaseGalleryUI.f157052J == null) {
                    ym3.c cVarAa = ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).aa(snsBaseGalleryUI, snsBaseGalleryUI.V6());
                    snsBaseGalleryUI.f157052J = cVarAa;
                    ((qn3.l) cVarAa).f338239e = snsBaseGalleryUI.I;
                }
                xm3.o oVar = new xm3.o();
                oVar.f425346g = i16;
                oVar.f425344e = com.tencent.mm.plugin.sns.model.i1.l(cntMedia);
                oVar.f425340a = System.currentTimeMillis();
                oVar.f425341b = 3;
                oVar.f425351l = false;
                oVar.f425352m = true;
                try {
                    oVar.f425355p.putByteArray("key_sns_media_data", cntMedia.toByteArray());
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsBaseGalleryUI", e16, "doOCRImage mediaObj to byte array exception", new Object[0]);
                }
                if (snsBaseGalleryUI instanceof SnsGalleryUI) {
                    oVar.f425353n = 203;
                } else {
                    oVar.f425353n = 202;
                }
                oVar.f425354o.f425339a = str;
                snsBaseGalleryUI.c7();
                SnsInfoFlip snsInfoFlip3 = snsBaseGalleryUI.f157061p;
                if (snsInfoFlip3 != null) {
                    ((qn3.l) snsBaseGalleryUI.f157052J).a(snsInfoFlip3.getCurrentImageView());
                }
                xm3.l lVar = new xm3.l();
                lVar.f425337a = snsBaseGalleryUI instanceof SnsBrowseUI;
                lVar.f425338b = true;
                ((qn3.o) snsBaseGalleryUI.K).a(1, snsBaseGalleryUI.V6(), snsBaseGalleryUI.f157065t);
                snsBaseGalleryUI.H = ((qn3.l) snsBaseGalleryUI.f157052J).i(oVar, lVar, snsBaseGalleryUI.L);
                SnsMethodCalculate.markEndTimeMs("doOCRImage", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$11");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$11");
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$12 */
    /* loaded from: classes3.dex */
    public class AnonymousClass12 extends IListener<ScanTranslationResultEvent> {
        public AnonymousClass12(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1699517927;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$12");
            ScanTranslationResultEvent scanTranslationResultEvent = (ScanTranslationResultEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$12");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsBaseGalleryUI", "scanTranslationResult %d, %s", Integer.valueOf(scanTranslationResultEvent.f52085g.f212513a), Boolean.valueOf(scanTranslationResultEvent.f52085g.f212515c));
            com.tencent.mm.sdk.platformtools.x3.h(new ce(this, scanTranslationResultEvent));
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$12");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$12");
            return true;
        }
    }

    public SnsBaseGalleryUI() {
        ((bo3.i) ((zm3.e) bv4.n0.c(zm3.e.class))).getClass();
        this.K = new qn3.o();
        this.L = new je(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.M = new IListener<SnsTranslateImageEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI.10
            public AnonymousClass10(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1330515845;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$10");
                SnsTranslateImageEvent snsTranslateImageEvent = (SnsTranslateImageEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$10");
                SnsBaseGalleryUI snsBaseGalleryUI = SnsBaseGalleryUI.this;
                SnsInfoFlip snsInfoFlip = snsBaseGalleryUI.f157061p;
                q84 cntMedia = snsInfoFlip != null ? snsInfoFlip.getCntMedia() : null;
                if (cntMedia != null && snsTranslateImageEvent.f52187g.f212449a.equals(cntMedia.f408099d)) {
                    snsBaseGalleryUI.Q6(com.tencent.mm.plugin.sns.model.i1.l(cntMedia));
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$10");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$10");
                return true;
            }
        };
        this.N = new IListener<SnsOCRImageEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI.11
            public AnonymousClass11(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1384491691;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$11");
                SnsOCRImageEvent snsOCRImageEvent = (SnsOCRImageEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$11");
                SnsBaseGalleryUI snsBaseGalleryUI = SnsBaseGalleryUI.this;
                SnsInfoFlip snsInfoFlip = snsBaseGalleryUI.f157061p;
                q84 cntMedia = snsInfoFlip != null ? snsInfoFlip.getCntMedia() : null;
                if (cntMedia != null && snsOCRImageEvent.f52165g.f212868b.equals(cntMedia.f408099d)) {
                    dl.fw fwVar = snsOCRImageEvent.f52165g;
                    int i16 = fwVar.f212867a;
                    String str = fwVar.f212869c;
                    SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                    SnsMethodCalculate.markStartTimeMs("doOCRImage", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                    if (snsBaseGalleryUI.I == null) {
                        SnsInfoFlip snsInfoFlip2 = snsBaseGalleryUI.f157061p;
                        if (snsInfoFlip2 != null) {
                            snsBaseGalleryUI.I = snsInfoFlip2.getGallery();
                        }
                        SnsMethodCalculate.markStartTimeMs("initGallery", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                        MMViewPager mMViewPager = snsBaseGalleryUI.I;
                        if (mMViewPager == null) {
                            SnsMethodCalculate.markEndTimeMs("initGallery", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                        } else {
                            mMViewPager.setDoubleClickListener(new le(snsBaseGalleryUI));
                            SnsMethodCalculate.markEndTimeMs("initGallery", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                        }
                    }
                    if (snsBaseGalleryUI.f157052J == null) {
                        ym3.c cVarAa = ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).aa(snsBaseGalleryUI, snsBaseGalleryUI.V6());
                        snsBaseGalleryUI.f157052J = cVarAa;
                        ((qn3.l) cVarAa).f338239e = snsBaseGalleryUI.I;
                    }
                    xm3.o oVar = new xm3.o();
                    oVar.f425346g = i16;
                    oVar.f425344e = com.tencent.mm.plugin.sns.model.i1.l(cntMedia);
                    oVar.f425340a = System.currentTimeMillis();
                    oVar.f425341b = 3;
                    oVar.f425351l = false;
                    oVar.f425352m = true;
                    try {
                        oVar.f425355p.putByteArray("key_sns_media_data", cntMedia.toByteArray());
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsBaseGalleryUI", e16, "doOCRImage mediaObj to byte array exception", new Object[0]);
                    }
                    if (snsBaseGalleryUI instanceof SnsGalleryUI) {
                        oVar.f425353n = 203;
                    } else {
                        oVar.f425353n = 202;
                    }
                    oVar.f425354o.f425339a = str;
                    snsBaseGalleryUI.c7();
                    SnsInfoFlip snsInfoFlip3 = snsBaseGalleryUI.f157061p;
                    if (snsInfoFlip3 != null) {
                        ((qn3.l) snsBaseGalleryUI.f157052J).a(snsInfoFlip3.getCurrentImageView());
                    }
                    xm3.l lVar = new xm3.l();
                    lVar.f425337a = snsBaseGalleryUI instanceof SnsBrowseUI;
                    lVar.f425338b = true;
                    ((qn3.o) snsBaseGalleryUI.K).a(1, snsBaseGalleryUI.V6(), snsBaseGalleryUI.f157065t);
                    snsBaseGalleryUI.H = ((qn3.l) snsBaseGalleryUI.f157052J).i(oVar, lVar, snsBaseGalleryUI.L);
                    SnsMethodCalculate.markEndTimeMs("doOCRImage", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                    SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$11");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$11");
                return true;
            }
        };
        this.P = new AnonymousClass12(b0Var2);
        this.Q = new ee(this);
    }

    public static /* synthetic */ ym3.d K6(SnsBaseGalleryUI snsBaseGalleryUI) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        ym3.d dVar = snsBaseGalleryUI.K;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return dVar;
    }

    public static void L6(SnsBaseGalleryUI snsBaseGalleryUI) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        snsBaseGalleryUI.getClass();
        SnsMethodCalculate.markStartTimeMs("onImageOCRStart", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsInfoFlip snsInfoFlip = snsBaseGalleryUI.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.setEnableSingleClickOver(false);
            snsBaseGalleryUI.f157061p.setShowLongClickMenu(false);
            SnsTimelineImgBottomBar imgBottomBarView = snsBaseGalleryUI.f157061p.getImgBottomBarView();
            if (imgBottomBarView != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(imgBottomBarView, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsBaseGalleryUI", "onImageOCRStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                imgBottomBarView.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(imgBottomBarView, "com/tencent/mm/plugin/sns/ui/SnsBaseGalleryUI", "onImageOCRStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        MMViewPager mMViewPager = snsBaseGalleryUI.I;
        if (mMViewPager != null) {
            mMViewPager.setEnableGalleryScale(false);
            snsBaseGalleryUI.I.setSingleMode(true);
        }
        SnsMethodCalculate.markEndTimeMs("onImageOCRStart", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public static /* synthetic */ ImageView M6(SnsBaseGalleryUI snsBaseGalleryUI) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        ImageView imageView = snsBaseGalleryUI.f157067v;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return imageView;
    }

    public void A1(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("onSelectedId", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        if (!this.f157059n || com.tencent.mm.plugin.sns.model.l4.Fd()) {
            SnsMethodCalculate.markEndTimeMs("onSelectedId", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            return;
        }
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str);
        if (snsInfoJ1 == null || snsInfoJ1.field_snsId == 0) {
            enableOptionMenu(false);
        } else {
            enableOptionMenu(true);
        }
        SnsMethodCalculate.markEndTimeMs("onSelectedId", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.m4
    public void B0() {
        o3 o3Var;
        p3 p3Var;
        FlexibleLivePhotoView selectLivePhotoView;
        SnsMethodCalculate.markStartTimeMs("toggleTitleBar", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        if (!this.f157059n) {
            SnsMethodCalculate.markEndTimeMs("toggleTitleBar", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            return;
        }
        setTitleVisibility(this.f157060o ? 8 : 0);
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null && (selectLivePhotoView = snsInfoFlip.getSelectLivePhotoView()) != null) {
            int i16 = this.f157060o ? 8 : 0;
            SnsMethodCalculate.markStartTimeMs("toggleGalleryTitle", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            selectLivePhotoView.m("toggleGalleryTitle >> " + i16);
            FlexibleLivePhotoView.q(selectLivePhotoView, selectLivePhotoView.f159298z, selectLivePhotoView.A, false, null, 8, null);
            SnsMethodCalculate.markEndTimeMs("toggleGalleryTitle", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        }
        boolean z16 = this.f157053e;
        if (z16 && (p3Var = this.f157056h) != null) {
            p3Var.setVisibility(this.f157060o ? 8 : 0);
        } else if (!z16 && (o3Var = this.f157055g) != null) {
            o3Var.setVisibility(this.f157060o ? 8 : 0);
        }
        this.f157060o = !this.f157060o;
        SnsMethodCalculate.markEndTimeMs("toggleTitleBar", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public void N6(boolean z16, int i16) {
        SnsMethodCalculate.markStartTimeMs("buildFoot", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        if (this.f157053e) {
            p3 p3Var = new p3(this, i16, z16);
            this.f157056h = p3Var;
            p3Var.setBackgroundColor(getResources().getColor(R.color.a9e));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            this.f157056h.getBackground().setAlpha(50);
            this.f157057i.addView(this.f157056h, layoutParams);
            this.f157056h.setSnsSource(getIntent().getIntExtra("sns_source", 0));
            this.f157056h.setIsFromStarList(this.B);
        } else {
            o3 o3Var = new o3(this, i16, z16);
            this.f157055g = o3Var;
            o3Var.setBackgroundColor(getResources().getColor(R.color.a9e));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            this.f157055g.getBackground().setAlpha(50);
            this.f157057i.addView(this.f157055g, layoutParams2);
            this.f157055g.setSnsSource(getIntent().getIntExtra("sns_source", 0));
            this.f157055g.setIsFromStarList(this.B);
        }
        SnsMethodCalculate.markEndTimeMs("buildFoot", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public boolean O6() {
        SnsMethodCalculate.markStartTimeMs("cancelImageOCR", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        Z6();
        ym3.c cVar = this.f157052J;
        if (cVar != null) {
            if (((qn3.l) cVar).b(this.H)) {
                SnsMethodCalculate.markEndTimeMs("cancelImageOCR", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("cancelImageOCR", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return false;
    }

    public final boolean P6() throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("cancelTranslate", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        if (this.f157063r == 1) {
            SnsMethodCalculate.markStartTimeMs("getCurrentMediaObj", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            SnsInfoFlip snsInfoFlip = this.f157061p;
            q84 q84Var = null;
            if (snsInfoFlip == null) {
                SnsMethodCalculate.markEndTimeMs("getCurrentMediaObj", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            } else {
                q84 cntMedia = snsInfoFlip.getCntMedia();
                if (cntMedia == null) {
                    nu2 currentFlipItem = snsInfoFlip.getCurrentFlipItem();
                    if (currentFlipItem != null) {
                        q84Var = currentFlipItem.f406016d;
                    }
                } else {
                    q84Var = cntMedia;
                }
                SnsMethodCalculate.markEndTimeMs("getCurrentMediaObj", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            }
            if (q84Var != null) {
                com.tencent.mm.plugin.sns.model.i1.l(q84Var);
            }
            CancelScanTranslationEvent cancelScanTranslationEvent = new CancelScanTranslationEvent();
            dl.s1 s1Var = cancelScanTranslationEvent.f51374g;
            s1Var.f214039a = 1;
            s1Var.f214040b = this.f157071z;
            cancelScanTranslationEvent.e();
        }
        boolean zIsRunning = this.f157070y.isRunning();
        SnsMethodCalculate.markStartTimeMs("resetTranslateStatus", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        e5();
        SnsMethodCalculate.markStartTimeMs("resetTranslateResult", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        this.f157071z = 0;
        SnsMethodCalculate.markEndTimeMs("resetTranslateResult", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("resetTranslateStatus", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("cancelTranslate", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return zIsRunning;
    }

    public void Q6(String str) {
        SnsMethodCalculate.markStartTimeMs("doTranslateImage", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        this.f157071z = (int) (nt0.w1.s().hashCode() + System.currentTimeMillis());
        gl.s9 s9VarIa = ((com.tencent.mm.plugin.scanner.p0) ((com.tencent.mm.plugin.scanner.y) bv4.n0.c(com.tencent.mm.plugin.scanner.y.class))).Ia(str);
        String strC = com.tencent.mm.sdk.platformtools.k2.c(this);
        if (s9VarIa != null && com.tencent.mm.vfs.w6.k(s9VarIa.field_resultFile) && TextUtils.equals(strC, s9VarIa.field_toLang)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsBaseGalleryUI", "trans result success path %s", s9VarIa.field_resultFile);
            SnsInfoFlip snsInfoFlip = this.f157061p;
            if (snsInfoFlip != null) {
                nu2 currentFlipItem = snsInfoFlip.getCurrentFlipItem();
                if (currentFlipItem != null) {
                    currentFlipItem.f406020h = true;
                    currentFlipItem.f406021i = s9VarIa.field_resultFile;
                    if (this.f157061p.getGallery() != null && this.f157061p.getGallery().getAdapter() != null) {
                        this.f157061p.getGallery().getAdapter().notifyDataSetChanged();
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsBaseGalleryUI", "doTranslateImage item is null", null);
                }
            }
        } else {
            SnsMethodCalculate.markStartTimeMs("enterTranslateStatus", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            if (rg0.j1.d().o() == 6 || rg0.j1.d().o() == 4) {
                SnsInfoFlip snsInfoFlip2 = this.f157061p;
                if (snsInfoFlip2 != null) {
                    snsInfoFlip2.setEnableSingleClickOver(true);
                }
                this.f157063r = 1;
                c7();
                SnsMethodCalculate.markEndTimeMs("enterTranslateStatus", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            } else {
                tw4.e1.r(this, getString(R.string.wu), "");
                e5();
                SnsMethodCalculate.markEndTimeMs("enterTranslateStatus", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsBaseGalleryUI", "try to translate img %s, sessionId %d", str, Integer.valueOf(this.f157071z));
            ScanTranslationEvent scanTranslationEvent = new ScanTranslationEvent();
            int iW6 = W6();
            dl.bt btVar = scanTranslationEvent.f52084g;
            btVar.f212438a = iW6;
            btVar.f212440c = str;
            btVar.f212439b = this.f157071z;
            scanTranslationEvent.e();
        }
        SnsMethodCalculate.markEndTimeMs("doTranslateImage", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public final void R6(String str) {
        SnsMethodCalculate.markStartTimeMs("doWordDetectImage", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        if (this.f157064s == null) {
            ((v80.u1) ((w80.z1) bv4.n0.c(w80.z1.class))).getClass();
            this.f157064s = new ImageWordScanDetailEngine(this);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            Point point = null;
            if (!(str == null || str.length() == 0) && com.tencent.mm.vfs.w6.k(str)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                com.tencent.mm.graphics.e.d(str, options);
                point = new Point(options.outWidth, options.outHeight);
            }
            if (point != null) {
                if (((v80.u2) ((w80.p2) bv4.n0.c(w80.p2.class))).aa(point.x, point.y)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsBaseGalleryUI", "doWordDetectImage image overRatioLimit: %s", point);
                    ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).getClass();
                    boolean z16 = hn3.a.f263432b;
                    this.f157065t = 1;
                    f7(false, z16);
                    SnsMethodCalculate.markEndTimeMs("doWordDetectImage", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                    return;
                }
            }
            ((ImageWordScanDetailEngine) this.f157064s).b(str, this);
        }
        SnsMethodCalculate.markEndTimeMs("doWordDetectImage", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public o3 S6() {
        SnsMethodCalculate.markStartTimeMs("getFooter", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        o3 o3Var = this.f157055g;
        SnsMethodCalculate.markEndTimeMs("getFooter", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return o3Var;
    }

    public p3 T6() {
        SnsMethodCalculate.markStartTimeMs("getFooterNew", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        p3 p3Var = this.f157056h;
        SnsMethodCalculate.markEndTimeMs("getFooterNew", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return p3Var;
    }

    public int U6() {
        SnsMethodCalculate.markStartTimeMs("getFromScene", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        int intExtra = getIntent().getIntExtra("key_from_scene", 0);
        SnsMethodCalculate.markEndTimeMs("getFromScene", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return intExtra;
    }

    public int V6() {
        SnsMethodCalculate.markStartTimeMs("getImageOCRScene", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("getImageOCRScene", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return 3;
    }

    public int W6() {
        SnsMethodCalculate.markStartTimeMs("getTranslationScene", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("getTranslationScene", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return 3;
    }

    public c4 X6() {
        SnsMethodCalculate.markStartTimeMs("gettitleManager", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        c4 c4Var = this.f157058m;
        SnsMethodCalculate.markEndTimeMs("gettitleManager", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return c4Var;
    }

    public boolean Y6() {
        SnsMethodCalculate.markStartTimeMs("isTranslationImgEnable", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("isTranslationImgEnable", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return false;
    }

    public final void Z6() {
        q84 cntMedia;
        SnsMethodCalculate.markStartTimeMs("onImageOCREnd", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.setEnableSingleClickOver(true);
            this.f157061p.setShowLongClickMenu(true);
            SnsTimelineImgBottomBar imgBottomBarView = this.f157061p.getImgBottomBarView();
            if (imgBottomBarView != null && (cntMedia = this.f157061p.getCntMedia()) != null) {
                SnsInfoFlip snsInfoFlip2 = this.f157061p;
                snsInfoFlip2.getClass();
                SnsMethodCalculate.markStartTimeMs("isShowPageControl", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                boolean z16 = snsInfoFlip2.f157429s1;
                SnsMethodCalculate.markEndTimeMs("isShowPageControl", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                if (z16) {
                    imgBottomBarView.a(cntMedia, this.f157061p.getSnsId());
                }
            }
        }
        MMViewPager mMViewPager = this.I;
        if (mMViewPager != null) {
            mMViewPager.setEnableGalleryScale(true);
            this.I.setSingleMode(false);
        }
        SnsMethodCalculate.markEndTimeMs("onImageOCREnd", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public void a7(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onTranslateEnd", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("onTranslateEnd", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public void addView(View view) {
        SnsMethodCalculate.markStartTimeMs("addView", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        this.f157054f.addView(view, new LinearLayout.LayoutParams(-1, -1));
        SnsMethodCalculate.markEndTimeMs("addView", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.m4
    public void b6(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onUpdateTitle", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        if (!this.f157059n) {
            SnsMethodCalculate.markEndTimeMs("onUpdateTitle", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            return;
        }
        setMMTitle(str);
        setMMSubTitle(str2);
        SnsMethodCalculate.markEndTimeMs("onUpdateTitle", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public final void b7(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setNeedTranslationImg", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        if (this.f157061p != null) {
            SnsMethodCalculate.markStartTimeMs("alwaysShowImageTranslateMenu", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            boolean z17 = com.tencent.mm.plugin.scanner.j1.f149416c;
            SnsMethodCalculate.markEndTimeMs("alwaysShowImageTranslateMenu", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            if (z17) {
                this.f157061p.setNeedTranslationImg(true);
            } else {
                this.f157061p.setNeedTranslationImg(z16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setNeedTranslationImg", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ef  */
    @Override // io3.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c5(java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI.c5(java.lang.Object, java.lang.Object):void");
    }

    public void c7() {
        SnsMethodCalculate.markStartTimeMs("startScanLineAnimation", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markStartTimeMs("beforeScanLineAnimation", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        this.f157067v.setVisibility(0);
        this.f157068w.setVisibility(0);
        this.f157069x.setVisibility(0);
        SnsMethodCalculate.markEndTimeMs("beforeScanLineAnimation", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        this.f157070y.setRepeatMode(1);
        this.f157070y.setRepeatCount(-1);
        this.f157070y.start();
        SnsMethodCalculate.markEndTimeMs("startScanLineAnimation", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public void d7(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("startWordDetectImage", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        if (!com.tencent.mm.plugin.scanner.j1.f()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsBaseGalleryUI", "startWordDetectImage wordDetect not enable", null);
        } else if (!com.tencent.mm.plugin.scanner.j1.d() || z16) {
            R6(str);
        }
        SnsMethodCalculate.markEndTimeMs("startWordDetectImage", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public void e5() {
        SnsMethodCalculate.markStartTimeMs("exitTranslateStatus", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.setEnableSingleClickOver(true);
        }
        this.f157063r = 0;
        e7();
        SnsMethodCalculate.markEndTimeMs("exitTranslateStatus", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public void e7() {
        SnsMethodCalculate.markStartTimeMs("stopScanLineAnimation", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markStartTimeMs("afterScanLineAnimation", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        this.f157067v.setVisibility(8);
        this.f157068w.setVisibility(8);
        this.f157069x.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("afterScanLineAnimation", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        this.f157070y.setRepeatMode(1);
        this.f157070y.setRepeatCount(0);
        this.f157070y.end();
        SnsMethodCalculate.markEndTimeMs("stopScanLineAnimation", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public final void f7(boolean z16, boolean z17) {
        MMViewPager mMViewPager;
        SnsMethodCalculate.markStartTimeMs("updateWordDetectStatus", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            if (z17) {
                snsInfoFlip.setNeedOCRImg(true);
            }
            if (z16 || z17) {
                SnsInfoFlip snsInfoFlip2 = this.f157061p;
                snsInfoFlip2.getClass();
                SnsMethodCalculate.markStartTimeMs("isShowingBottomSheet", "com.tencent.mm.plugin.sns.ui.FlipView");
                m04.l1 l1Var = snsInfoFlip2.f156557u;
                boolean z18 = l1Var != null && l1Var.g();
                SnsMethodCalculate.markEndTimeMs("isShowingBottomSheet", "com.tencent.mm.plugin.sns.ui.FlipView");
                if (z18) {
                    SnsInfoFlip snsInfoFlip3 = this.f157061p;
                    snsInfoFlip3.getClass();
                    SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                    if (snsInfoFlip3.f157425p0 == null || (mMViewPager = snsInfoFlip3.W) == null) {
                        SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                    } else {
                        try {
                            nu2 nu2VarL = snsInfoFlip3.f157425p0.l(mMViewPager.getCurrentItem());
                            q84 q84Var = nu2VarL.f406016d;
                            snsInfoFlip3.x(q84Var, com.tencent.mm.plugin.sns.model.i1.l(q84Var), nu2VarL.f406017e, q84Var.f408099d, 1);
                        } catch (Exception unused) {
                        }
                        SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                    }
                }
            }
            a7(z16, z17);
        }
        SnsMethodCalculate.markEndTimeMs("updateWordDetectStatus", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        return R.layout.crv;
    }

    @Override // com.tencent.mm.plugin.sns.ui.ci
    public void h0(q84 q84Var, int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("onPageChange", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        this.f157065t = 0;
        if (q84Var.f408100e == 2) {
            if (i16 != this.A) {
                b7(false);
                SnsInfoFlip snsInfoFlip = this.f157061p;
                if (snsInfoFlip != null) {
                    snsInfoFlip.setNeedOCRImg(false);
                }
                SnsMethodCalculate.markStartTimeMs("resetTranslateResult", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                this.f157071z = 0;
                SnsMethodCalculate.markEndTimeMs("resetTranslateResult", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            }
            this.A = i16;
            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str);
            if (snsInfoJ1 != null && !snsInfoJ1.isWaitPost()) {
                d7(com.tencent.mm.plugin.sns.model.i1.l(q84Var), false);
                oz3.b0.f323496a.c(pw3.x0.t0(snsInfoJ1.field_snsId), i16 + 1);
            }
        } else {
            b7(false);
            SnsInfoFlip snsInfoFlip2 = this.f157061p;
            if (snsInfoFlip2 != null) {
                snsInfoFlip2.setNeedOCRImg(false);
            }
        }
        if (X6() != null) {
            c4 c4VarX6 = X6();
            c4VarX6.getClass();
            SnsMethodCalculate.markStartTimeMs("onPageChanged", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            c4VarX6.f158283r = false;
            c4VarX6.f158284s = false;
            SnsMethodCalculate.markEndTimeMs("onPageChanged", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        }
        pe peVar = this.G;
        if (peVar != null) {
            SnsMethodCalculate.markStartTimeMs("onGalleryPageChange", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$initFlipView$3");
            String Id = q84Var.f408099d;
            kotlin.jvm.internal.o.f(Id, "Id");
            SnsAlbumPickerPreviewUI snsAlbumPickerPreviewUI = ((j04.o0) peVar).f275459a;
            ArrayList mediaObjList = SnsAlbumPickerPreviewUI.g7(snsAlbumPickerPreviewUI);
            SnsMethodCalculate.markStartTimeMs("isMediaObjSelected", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            kotlin.jvm.internal.o.g(mediaObjList, "mediaObjList");
            boolean zContains = mediaObjList.contains(Id);
            SnsMethodCalculate.markEndTimeMs("isMediaObjSelected", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            snsAlbumPickerPreviewUI.o7(zContains);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(i16 + 1);
            sb6.append('/');
            SnsMethodCalculate.markStartTimeMs("access$getFlipView$p$s973405815", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            SnsInfoFlip snsInfoFlip3 = snsAlbumPickerPreviewUI.f157061p;
            SnsMethodCalculate.markEndTimeMs("access$getFlipView$p$s973405815", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            sb6.append(snsInfoFlip3.getCount());
            String string = sb6.toString();
            SnsMethodCalculate.markStartTimeMs("access$updateCurrentPageTitleText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            SnsMethodCalculate.markStartTimeMs("updateCurrentPageTitleText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            snsAlbumPickerPreviewUI.f160201r1 = string;
            snsAlbumPickerPreviewUI.b6(string, "");
            SnsMethodCalculate.markEndTimeMs("updateCurrentPageTitleText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            SnsMethodCalculate.markEndTimeMs("access$updateCurrentPageTitleText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            String Id2 = q84Var.f408099d;
            kotlin.jvm.internal.o.f(Id2, "Id");
            SnsMethodCalculate.markStartTimeMs("access$setMCurrentMediaId$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            snsAlbumPickerPreviewUI.f160199p1 = Id2;
            SnsMethodCalculate.markEndTimeMs("access$setMCurrentMediaId$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            SnsMethodCalculate.markEndTimeMs("onGalleryPageChange", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$initFlipView$3");
        }
        SnsMethodCalculate.markEndTimeMs("onPageChange", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    public void o3(boolean z16, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("notifyData", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("notifyData", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        MultiCodeMaskView multiCodeMaskView = this.f157066u;
        if (multiCodeMaskView == null || multiCodeMaskView.getVisibility() != 0) {
            super.onBackPressed();
            SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        } else {
            SnsInfoFlip snsInfoFlip = this.f157061p;
            this.f157066u.d(snsInfoFlip != null ? snsInfoFlip.H.longValue() : 0L, false);
            SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        super.onConfigurationChanged(configuration);
        ym3.c cVar = this.f157052J;
        if (cVar != null) {
            ((qn3.l) cVar).d(configuration);
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("useNew", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_USE_NEW_GALLERY_FOOTER_INT_SYNC, 0);
        if (iR == 0) {
            iR = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_enhance_like_gallery, 2);
        }
        if (iR == 1) {
            this.f157053e = false;
        } else {
            this.f157053e = true;
        }
        SnsMethodCalculate.markEndTimeMs("useNew", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        com.tencent.mm.plugin.sns.model.l4.Zb().A(3, true);
        SnsMethodCalculate.markStartTimeMs("prevView", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        this.f157054f = (LinearLayout) findViewById(R.id.hw8);
        this.f157057i = (LinearLayout) findViewById(R.id.cgi);
        c4 c4Var = new c4(this, this, U6());
        this.f157058m = c4Var;
        SnsMethodCalculate.markStartTimeMs("onAttach", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "onAttach", null);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(218, c4Var);
        c4Var.C.alive();
        c4Var.D.alive();
        c4Var.E.alive();
        SnsMethodCalculate.markEndTimeMs("onAttach", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        c4 c4Var2 = this.f157058m;
        oe oeVar = new oe(this);
        c4Var2.getClass();
        SnsMethodCalculate.markStartTimeMs("setOnMenuShowListener", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        c4Var2.f158290y = oeVar;
        SnsMethodCalculate.markEndTimeMs("setOnMenuShowListener", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        this.f157066u = (MultiCodeMaskView) findViewById(R.id.jun);
        SnsMethodCalculate.markEndTimeMs("prevView", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        if (Y6()) {
            this.f157067v = (ImageView) findViewById(R.id.ma_);
            this.f157068w = (ImageView) findViewById(R.id.ma9);
            ImageView imageView = (ImageView) findViewById(R.id.ma7);
            this.f157069x = imageView;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.bottomMargin += com.tencent.mm.ui.oj.j(this);
            this.f157069x.setLayoutParams(layoutParams);
            this.f157069x.setOnClickListener(new ke(this));
            SnsMethodCalculate.markStartTimeMs("initScanTransAnimator", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            this.f157067v = (ImageView) findViewById(R.id.ma_);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f157070y = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(5000L);
            this.f157070y.addListener(new me(this));
            this.f157070y.addUpdateListener(new ne(this, getWindowManager().getDefaultDisplay().getHeight()));
            SnsMethodCalculate.markEndTimeMs("initScanTransAnimator", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        }
        com.tencent.mm.plugin.sns.model.l4.Zb().c(this);
        this.B = getIntent().getBooleanExtra("INTENT_STAR_LIST", false);
        this.C = getIntent().getStringExtra("INTENT_ALBUM_COMMENT_SESSION_ID");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        super.onDestroy();
        c4 c4Var = this.f157058m;
        if (c4Var != null) {
            c4Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "onDetach", null);
            rg0.j1.i();
            rg0.j1.n().f345592b.s(218, c4Var);
            c4Var.C.dead();
            c4Var.D.dead();
            c4Var.E.dead();
            pq3.l3 l3Var = c4Var.B;
            l3Var.getClass();
            SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper");
            kotlinx.coroutines.q2 q2Var = l3Var.f330007b;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            kotlinx.coroutines.y0.e(l3Var.f330006a, null, 1, null);
            SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper");
            SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        }
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.getClass();
            SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            snsInfoFlip.f0(snsInfoFlip.W.getCurrentItem());
            snsInfoFlip.W.f186018m.removeMessages(1);
            ph phVar = snsInfoFlip.N1;
            phVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onDead", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsImageTransSheetManager", "onDead", null);
            phVar.f160194b.dead();
            SnsMethodCalculate.markEndTimeMs("onDead", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager");
            SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            SnsInfoFlip snsInfoFlip2 = this.f157061p;
            snsInfoFlip2.getClass();
            SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "sns info flip on detach.", null);
            di diVar = snsInfoFlip2.f157425p0;
            if (diVar != null) {
                diVar.o();
                snsInfoFlip2.f157425p0.i();
                di diVar2 = snsInfoFlip2.f157425p0;
                SnsMethodCalculate.markStartTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                diVar2.getClass();
                SnsMethodCalculate.markStartTimeMs("releaseAdapterHoldLivePhotoVideoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                SparseArray sparseArray = SnsInfoFlip.J(diVar2.f158385r).f367770f;
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    Object objValueAt = sparseArray.valueAt(i16);
                    if (objValueAt instanceof View) {
                        diVar2.r((View) objValueAt);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("releaseAdapterHoldLivePhotoVideoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                SnsMethodCalculate.markEndTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            }
            com.tencent.mm.plugin.sns.model.l4.Zb().w(snsInfoFlip2);
            SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            SnsInfoFlip snsInfoFlip3 = this.f157061p;
            snsInfoFlip3.getClass();
            SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.FlipView");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "onDestroy: ", null);
            snsInfoFlip3.L.dead();
            snsInfoFlip3.M.dead();
            snsInfoFlip3.N.dead();
            ReleaseDealQBarStrEvent releaseDealQBarStrEvent = new ReleaseDealQBarStrEvent();
            releaseDealQBarStrEvent.f52020g.f213867a = (Activity) snsInfoFlip3.f156550n;
            releaseDealQBarStrEvent.e();
            SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.FlipView");
            di diVar3 = snsInfoFlip3.f157425p0;
            if (diVar3 != null) {
                diVar3.h();
                snsInfoFlip3.f157425p0 = null;
            }
            SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        }
        MultiCodeMaskView multiCodeMaskView = this.f157066u;
        if (multiCodeMaskView != null) {
            multiCodeMaskView.a();
        }
        if (Y6()) {
            e5();
        }
        rg0.j1.n().d(this.Q);
        this.P.dead();
        com.tencent.mm.plugin.sns.model.l4.Zb().w(this);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsBaseGalleryUI", "[%s][media:%s]onImageFinish result:%b", "[image-flow]", str, Boolean.valueOf(z16));
        if (this.f157061p != null && z16 && !com.tencent.mm.sdk.platformtools.x8.K0(str) && str.equals(this.f157061p.getSelectedMediaId())) {
            d7(com.tencent.mm.plugin.sns.model.i1.l(this.f157061p.getCntMedia()), false);
        }
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.X();
        }
        c4 c4Var = this.f157058m;
        if (c4Var != null) {
            c4Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            if (c4Var.f158288w != null) {
                CancelDealQBarStrEvent cancelDealQBarStrEvent = new CancelDealQBarStrEvent();
                Activity activity = (Activity) c4Var.f158272d;
                dl.q1 q1Var = cancelDealQBarStrEvent.f51372g;
                q1Var.f213891b = activity;
                q1Var.f213890a = c4Var.f158288w.f149281d;
                cancelDealQBarStrEvent.e();
                c4Var.f158288w = null;
            }
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        }
        super.onPause();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        o3 o3Var;
        p3 p3Var;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        super.onResume();
        boolean z16 = this.f157053e;
        if (z16 && (p3Var = this.f157056h) != null) {
            p3Var.f();
        } else if (!z16 && (o3Var = this.f157055g) != null) {
            o3Var.f();
        }
        if (Y6()) {
            rg0.j1.n().a(this.Q);
            this.M.alive();
            this.P.alive();
            this.N.alive();
        }
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.setOnMenuShowListener(this.D);
            this.f157061p.setOnLongClickListener(this.F);
            this.f157061p.setOnMultiCodeListener(this.E);
            SnsMethodCalculate.markStartTimeMs("alwaysShowImageTranslateMenu", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            boolean z17 = com.tencent.mm.plugin.scanner.j1.f149416c;
            SnsMethodCalculate.markEndTimeMs("alwaysShowImageTranslateMenu", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            if (z17) {
                b7(true);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        super.onStop();
        this.M.dead();
        this.N.dead();
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
    }
}
