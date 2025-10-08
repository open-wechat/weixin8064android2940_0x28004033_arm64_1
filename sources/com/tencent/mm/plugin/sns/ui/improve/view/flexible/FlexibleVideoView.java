package com.tencent.mm.plugin.sns.ui.improve.view.flexible;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import bl4.u;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import di5.a;
import ho4.j0;
import ho4.k0;
import io4.e;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;
import me0.i;
import oh5.g;
import oh5.h;
import rg0.j1;
import ty3.k;
import tz3.d;
import tz3.g0;
import tz3.h0;
import tz3.i0;
import tz3.m0;
import tz3.q0;
import tz3.r0;
import tz3.s;
import tz3.s0;
import tz3.t0;
import tz3.y;
import um0.q;
import w64.p;
import w64.r;
import wq4.q84;
import xw3.n;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\tB\u001d\b\u0016\u0012\b\u0010C\u001a\u0004\u0018\u00010B\u0012\b\u0010E\u001a\u0004\u0018\u00010D\u00a2\u0006\u0004\bF\u0010GB%\b\u0016\u0012\b\u0010C\u001a\u0004\u0018\u00010B\u0012\b\u0010E\u001a\u0004\u0018\u00010D\u0012\u0006\u0010I\u001a\u00020H\u00a2\u0006\u0004\bF\u0010JJ\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0013R\u0017\u0010\u001b\u001a\u00020\u00018\u0006\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R$\u0010-\u001a\u00020'2\u0006\u0010(\u001a\u00020'8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u00102\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00118\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R$\u00105\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00118\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00101R*\u0010=\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010A\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b>\u00108\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<\u00a8\u0006K"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleVideoView;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnLongClickListener;", "Lcom/tencent/thumbplayer/api/ITPPlayerListener$IOnInfoListener;", "Ltz3/t0;", "Lw64/r;", "Lcom/tencent/thumbplayer/api/ITPPlayerListener$IOnSeekCompleteListener;", "Lcom/tencent/thumbplayer/api/ITPPlayerListener$IOnErrorListener;", "Lcom/tencent/thumbplayer/api/ITPPlayerListener$IOnCompletionListener;", "Lcom/tencent/thumbplayer/api/ITPPlayerListener$IOnVideoSizeChangedListener;", "Landroid/view/View$OnClickListener;", "l", "Loh5/f0;", "setOnClickListener", "setOnLongClickListener", "", "getFilePath", "", "getCurrentPositionMs", "", "speedRatio", "setVideoSpeedRatio", "getVideoSpeedRatio", "d", "Landroid/widget/RelativeLayout;", "getVideoContainer", "()Landroid/widget/RelativeLayout;", "videoContainer", "Lcom/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleScaleSurfaceView;", "e", "Loh5/g;", "getSurfaceDisplay", "()Lcom/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleScaleSurfaceView;", "surfaceDisplay", "Lcom/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleScaleTextureView;", "f", "getTextureDisPlay", "()Lcom/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleScaleTextureView;", "textureDisPlay", "", "<set-?>", "s", "Z", "getFirstFrameRender", "()Z", "firstFrameRender", "t", "J", "getTpVideoWidth", "()J", "tpVideoWidth", "u", "getTpVideoHeight", "tpVideoHeight", "Lkotlin/Function0;", "G", "Ldi5/a;", "getOnFirstFrameAvailable", "()Ldi5/a;", "setOnFirstFrameAvailable", "(Ldi5/a;)V", "onFirstFrameAvailable", "H", "getOnPlayComplete", "setOnPlayComplete", "onPlayComplete", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class FlexibleVideoView extends RelativeLayout implements View.OnLongClickListener, ITPPlayerListener.IOnInfoListener, t0, r, ITPPlayerListener.IOnSeekCompleteListener, ITPPlayerListener.IOnErrorListener, ITPPlayerListener.IOnCompletionListener, ITPPlayerListener.IOnVideoSizeChangedListener {

    /* renamed from: J */
    public static final /* synthetic */ int f159310J = 0;
    public Runnable A;
    public boolean B;
    public boolean C;
    public boolean D;
    public q2 E;
    public Boolean F;

    /* renamed from: G, reason: from kotlin metadata */
    public a onFirstFrameAvailable;

    /* renamed from: H, reason: from kotlin metadata */
    public a onPlayComplete;
    public j0 I;

    /* renamed from: d, reason: from kotlin metadata */
    public final RelativeLayout videoContainer;

    /* renamed from: e, reason: from kotlin metadata */
    public final g surfaceDisplay;

    /* renamed from: f, reason: from kotlin metadata */
    public final g textureDisPlay;

    /* renamed from: g */
    public final MaskImageView f159314g;

    /* renamed from: h */
    public final View f159315h;

    /* renamed from: i */
    public final ProgressBar f159316i;

    /* renamed from: m */
    public final MMPinProgressBtn f159317m;

    /* renamed from: n */
    public final p f159318n;

    /* renamed from: o */
    public final y f159319o;

    /* renamed from: p */
    public nz3.p f159320p;

    /* renamed from: q */
    public q84 f159321q;

    /* renamed from: r */
    public boolean f159322r;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean firstFrameRender;

    /* renamed from: t, reason: from kotlin metadata */
    public long tpVideoWidth;

    /* renamed from: u, reason: from kotlin metadata */
    public long tpVideoHeight;

    /* renamed from: v */
    public final d f159326v;

    /* renamed from: w */
    public boolean f159327w;

    /* renamed from: x */
    public boolean f159328x;

    /* renamed from: y */
    public boolean f159329y;

    /* renamed from: z */
    public long f159330z;

    public FlexibleVideoView(Context context) {
        super(context);
        this.surfaceDisplay = h.a(new r0(this));
        this.textureDisPlay = h.a(new s0(this));
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        p pVar = new p(context2);
        this.f159318n = pVar;
        this.f159319o = new y();
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        d dVar = new d(context3);
        this.f159326v = dVar;
        View viewInflate = ad.b(getContext()).inflate(R.layout.dwy, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindViewById = findViewById(R.id.rpl);
        o.f(viewFindViewById, "findViewById(...)");
        this.videoContainer = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.hc1);
        o.f(viewFindViewById2, "findViewById(...)");
        MaskImageView maskImageView = (MaskImageView) viewFindViewById2;
        this.f159314g = maskImageView;
        maskImageView.settouchEnable(false);
        View viewFindViewById3 = findViewById(R.id.hbz);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f159315h = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.rpm);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f159316i = (ProgressBar) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rpn);
        o.f(viewFindViewById5, "findViewById(...)");
        MMPinProgressBtn mMPinProgressBtn = (MMPinProgressBtn) viewFindViewById5;
        this.f159317m = mMPinProgressBtn;
        mMPinProgressBtn.setMax(100);
        SnsMethodCalculate.markStartTimeMs("setPlayer", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        dVar.f368326j2 = pVar;
        SnsMethodCalculate.markEndTimeMs("setPlayer", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        SnsMethodCalculate.markStartTimeMs("setView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        dVar.f368329m2 = this;
        SnsMethodCalculate.markEndTimeMs("setView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        setContentDescription(is4.a.r(getContext(), R.string.jha));
    }

    public static final /* synthetic */ p d(FlexibleVideoView flexibleVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$getPlayer$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        p pVar = flexibleVideoView.f159318n;
        SnsMethodCalculate.markEndTimeMs("access$getPlayer$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return pVar;
    }

    public static final /* synthetic */ y e(FlexibleVideoView flexibleVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$getResourceHelper$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        y yVar = flexibleVideoView.f159319o;
        SnsMethodCalculate.markEndTimeMs("access$getResourceHelper$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return yVar;
    }

    public static final /* synthetic */ void f(FlexibleVideoView flexibleVideoView, String str) {
        SnsMethodCalculate.markStartTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        flexibleVideoView.j(str);
        SnsMethodCalculate.markEndTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    private final FlexibleScaleSurfaceView getSurfaceDisplay() {
        SnsMethodCalculate.markStartTimeMs("getSurfaceDisplay", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        FlexibleScaleSurfaceView flexibleScaleSurfaceView = (FlexibleScaleSurfaceView) this.surfaceDisplay.getValue();
        SnsMethodCalculate.markEndTimeMs("getSurfaceDisplay", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return flexibleScaleSurfaceView;
    }

    private final FlexibleScaleTextureView getTextureDisPlay() {
        SnsMethodCalculate.markStartTimeMs("getTextureDisPlay", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        FlexibleScaleTextureView flexibleScaleTextureView = (FlexibleScaleTextureView) this.textureDisPlay.getValue();
        SnsMethodCalculate.markEndTimeMs("getTextureDisPlay", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return flexibleScaleTextureView;
    }

    public static /* synthetic */ void m(FlexibleVideoView flexibleVideoView, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("play$default", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        if ((i16 & 4) != 0) {
            z18 = true;
        }
        flexibleVideoView.l(z16, z17, z18);
        SnsMethodCalculate.markEndTimeMs("play$default", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public static /* synthetic */ void p(FlexibleVideoView flexibleVideoView, nz3.p pVar, boolean z16, k1 k1Var, boolean z17, boolean z18, boolean z19, int i16, k kVar, int i17, Object obj) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("prepare$default", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        flexibleVideoView.o(pVar, z16, k1Var, z17, z18, (i17 & 32) != 0 ? true : z19, (i17 & 64) != 0 ? R.color.d : i16, kVar);
        SnsMethodCalculate.markEndTimeMs("prepare$default", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public static /* synthetic */ void r(FlexibleVideoView flexibleVideoView, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("release$default", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        if ((i16 & 2) != 0) {
            z17 = true;
        }
        if ((i16 & 4) != 0) {
            z18 = true;
        }
        flexibleVideoView.q(z16, z17, z18);
        SnsMethodCalculate.markEndTimeMs("release$default", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    @Override // w64.r
    public void a(Surface surface) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceDestroyed", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        o.g(surface, "surface");
        j("onSurfaceDestroyed");
        this.f159318n.a(surface);
        if (this.f159327w) {
            this.f159314g.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceDestroyed", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    @Override // w64.r
    public void b(Surface surface, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceAvailable", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        o.g(surface, "surface");
        if (i18 == 1 && this.B) {
            this.B = false;
            this.C = true;
        }
        this.f159318n.b(surface, i16, i17, i18);
        j("onSurfaceAvailable width:" + i16 + " height:" + i17 + " type:" + i18);
        SnsMethodCalculate.markEndTimeMs("onSurfaceAvailable", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        j("abandonAudioFocus: ");
        j0 j0Var = this.I;
        if (j0Var != null) {
            ((k0) n0.c(k0.class)).nh(j0Var);
        }
        this.I = null;
        SnsMethodCalculate.markEndTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public final int g(q84 q84Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getPlayMode", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        if (!fz3.d.d(fz3.d.f234378a, false, 1, null)) {
            SnsMethodCalculate.markEndTimeMs("getPlayMode", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return 1;
        }
        if (n.f428006a.b(q84Var) < 4) {
            SnsMethodCalculate.markEndTimeMs("getPlayMode", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return 1;
        }
        i iVar = (i) n0.c(i.class);
        String filePath = getFilePath();
        ((u) iVar).getClass();
        int i16 = -1;
        if (w6.k(filePath)) {
            um0.r rVar = um0.r.f374280a;
            o.d(filePath);
            q qVarA = rVar.a(filePath);
            if (qVarA != null) {
                i16 = qVarA.f374278c;
            }
        }
        if (i16 == 6) {
            if (z16) {
                SnsMethodCalculate.markEndTimeMs("getPlayMode", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                return 4;
            }
            SnsMethodCalculate.markEndTimeMs("getPlayMode", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return 2;
        }
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("getPlayMode", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return 5;
        }
        SnsMethodCalculate.markEndTimeMs("getPlayMode", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return 3;
    }

    public final long getCurrentPositionMs() {
        SnsMethodCalculate.markStartTimeMs("getCurrentPositionMs", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        w64.g gVar = this.f159318n.f389443e;
        long currentPositionMs = gVar != null ? gVar.getCurrentPositionMs() : 0L;
        SnsMethodCalculate.markEndTimeMs("getCurrentPositionMs", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return currentPositionMs;
    }

    public final String getFilePath() {
        SnsMethodCalculate.markStartTimeMs("getFilePath", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        y yVar = this.f159319o;
        yVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getFilePath", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        p pVar = yVar.f368417a;
        String strC = pVar != null ? pVar.c() : null;
        SnsMethodCalculate.markEndTimeMs("getFilePath", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        SnsMethodCalculate.markEndTimeMs("getFilePath", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return strC;
    }

    public final boolean getFirstFrameRender() {
        SnsMethodCalculate.markStartTimeMs("getFirstFrameRender", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        boolean z16 = this.firstFrameRender;
        SnsMethodCalculate.markEndTimeMs("getFirstFrameRender", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return z16;
    }

    @Override // android.view.View
    public boolean getGlobalVisibleRect(Rect rect, Point point) {
        SnsMethodCalculate.markStartTimeMs("getGlobalVisibleRect", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        if (this.D) {
            boolean globalVisibleRect = getSurfaceDisplay().getGlobalVisibleRect(rect, point);
            SnsMethodCalculate.markEndTimeMs("getGlobalVisibleRect", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return globalVisibleRect;
        }
        boolean globalVisibleRect2 = getTextureDisPlay().getGlobalVisibleRect(rect, point);
        SnsMethodCalculate.markEndTimeMs("getGlobalVisibleRect", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return globalVisibleRect2;
    }

    public final a getOnFirstFrameAvailable() {
        SnsMethodCalculate.markStartTimeMs("getOnFirstFrameAvailable", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        a aVar = this.onFirstFrameAvailable;
        SnsMethodCalculate.markEndTimeMs("getOnFirstFrameAvailable", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return aVar;
    }

    public final a getOnPlayComplete() {
        SnsMethodCalculate.markStartTimeMs("getOnPlayComplete", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        a aVar = this.onPlayComplete;
        SnsMethodCalculate.markEndTimeMs("getOnPlayComplete", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return aVar;
    }

    public final long getTpVideoHeight() {
        SnsMethodCalculate.markStartTimeMs("getTpVideoHeight", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        long j16 = this.tpVideoHeight;
        SnsMethodCalculate.markEndTimeMs("getTpVideoHeight", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return j16;
    }

    public final long getTpVideoWidth() {
        SnsMethodCalculate.markStartTimeMs("getTpVideoWidth", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        long j16 = this.tpVideoWidth;
        SnsMethodCalculate.markEndTimeMs("getTpVideoWidth", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return j16;
    }

    public final RelativeLayout getVideoContainer() {
        SnsMethodCalculate.markStartTimeMs("getVideoContainer", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        SnsMethodCalculate.markEndTimeMs("getVideoContainer", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return this.videoContainer;
    }

    public final float getVideoSpeedRatio() {
        SnsMethodCalculate.markStartTimeMs("getVideoSpeedRatio", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        w64.g gVar = this.f159318n.f389443e;
        float f16 = gVar != null ? gVar.A : 1.0f;
        SnsMethodCalculate.markEndTimeMs("getVideoSpeedRatio", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return f16;
    }

    public final void h() {
        SnsMethodCalculate.markStartTimeMs("ifSupportThenSwitch2TextureView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        if (!this.D) {
            SnsMethodCalculate.markEndTimeMs("ifSupportThenSwitch2TextureView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return;
        }
        q84 q84Var = this.f159321q;
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("ifSupportThenSwitch2TextureView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return;
        }
        if (getTextureDisPlay().getParent() != null) {
            SnsMethodCalculate.markEndTimeMs("ifSupportThenSwitch2TextureView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        this.videoContainer.addView(getTextureDisPlay(), layoutParams);
        FlexibleScaleTextureView textureDisPlay = getTextureDisPlay();
        textureDisPlay.getClass();
        SnsMethodCalculate.markStartTimeMs("isSurfaceAvailable", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        Surface surface = textureDisPlay.f159308o;
        boolean z16 = surface != null && surface.isValid();
        SnsMethodCalculate.markEndTimeMs("isSurfaceAvailable", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        this.C = z16;
        if (!z16) {
            this.B = true;
        }
        getTextureDisPlay().setupPlayerPositionAndSize(q84Var);
        this.f159318n.j(null, null, Integer.valueOf(g(q84Var, false)));
        getTextureDisPlay().setFlexibleSurfaceListener(this);
        j("ifSupportThenSwitch2TextureView");
        SnsMethodCalculate.markEndTimeMs("ifSupportThenSwitch2TextureView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public final void i(String str) {
        SnsMethodCalculate.markStartTimeMs("logE", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        String str2 = this.f159327w ? "small" : "big";
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(hashCode());
        sb6.append('-');
        q84 q84Var = this.f159321q;
        sb6.append(q84Var != null ? q84Var.f408099d : null);
        sb6.append('-');
        sb6.append(str2);
        sb6.append(']');
        sb6.append(str);
        m2.e("MicroMsg.FlexibleVideoView", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("logE", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public final void j(String str) {
        SnsMethodCalculate.markStartTimeMs("logI", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        String str2 = this.f159327w ? "small" : "big";
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(hashCode());
        sb6.append('-');
        q84 q84Var = this.f159321q;
        sb6.append(q84Var != null ? q84Var.f408099d : null);
        sb6.append('-');
        sb6.append(str2);
        sb6.append(']');
        sb6.append(str);
        m2.j("MicroMsg.FlexibleVideoView", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("logI", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public final void k(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        j("pause showPlayBtn:" + z16 + " isPlaying:" + this.f159322r);
        if (!this.f159322r) {
            SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return;
        }
        this.f159322r = false;
        w64.g gVar = this.f159318n.f389443e;
        if (gVar != null) {
            gVar.pause();
        }
        View view = this.f159315h;
        int i16 = z16 ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleVideoView", "pause", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleVideoView", "pause", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z16) {
            this.f159316i.setVisibility(8);
        }
        if (!this.f159329y) {
            c();
        }
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        q84 q84Var = this.f159321q;
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        } else {
            s sVarA = s.f368389k.a(q84Var);
            SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$pause$1");
            SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$pause$1");
            sVarA.onPause();
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$pause$1");
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$pause$1");
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public final void l(boolean z16, boolean z17, boolean z18) {
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        q84 q84Var = this.f159321q;
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return;
        }
        if (this.f159322r) {
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return;
        }
        this.f159322r = true;
        j("start play");
        if (!this.f159329y) {
            SnsMethodCalculate.markStartTimeMs("requestAudioFocus", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            j0 j0Var = this.I;
            if (j0Var != null) {
                ((k0) n0.c(k0.class)).nh(j0Var);
            }
            j0 j0VarIg = ((k0) n0.c(k0.class)).ig(ho4.u.f263812c, new tz3.n0(this));
            this.I = j0VarIg;
            boolean z19 = j0VarIg != null && ((e) j0VarIg).f271784c;
            p pVar = this.f159318n;
            if (z19) {
                j("requestAudioFocus: gain focus");
                pVar.j(Boolean.FALSE, this.F, null);
            } else {
                j("requestAudioFocus: not gain focus");
                pVar.j(Boolean.TRUE, this.F, null);
            }
            SnsMethodCalculate.markEndTimeMs("requestAudioFocus", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        }
        View view = this.f159315h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleVideoView", AssetExtension.SCENE_PLAY, "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleVideoView", AssetExtension.SCENE_PLAY, "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        q2 q2Var = this.E;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.E = null;
        this.E = l.d(y0.b(), null, null, new m0(z17, this, z16, z18, q84Var, null), 3, null);
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    /* JADX WARN: Removed duplicated region for block: B:240:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x05f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(nz3.p r25, wq4.q84 r26, boolean r27, com.tencent.mm.pluginsdk.ui.k1 r28, boolean r29, boolean r30, java.lang.Boolean r31, boolean r32, int r33, ty3.k r34, boolean r35) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView.n(nz3.p, wq4.q84, boolean, com.tencent.mm.pluginsdk.ui.k1, boolean, boolean, java.lang.Boolean, boolean, int, ty3.k, boolean):void");
    }

    public final void o(nz3.p pVar, boolean z16, k1 scaleType, boolean z17, boolean z18, boolean z19, int i16, k reportData) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        o.g(scaleType, "scaleType");
        o.g(reportData, "reportData");
        if (pVar == null) {
            SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return;
        }
        q84 q84VarW0 = pVar.W0();
        SnsMethodCalculate.markStartTimeMs("prepare$default", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        n(pVar, q84VarW0, z16, scaleType, z17, z18, null, z19, i16, reportData, false);
        SnsMethodCalculate.markEndTimeMs("prepare$default", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public void onCompletion(ITPPlayer iTPPlayer) {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        j("onCompletion");
        a aVar = this.onPlayComplete;
        if (aVar != null) {
            aVar.invoke();
        }
        s(g0.f368349d);
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        i("onError errorType:" + i16 + " errorCode:" + i17 + " arg1:" + j16 + " arg2:" + j17);
        s(new h0(i17));
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onInfo", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        j("onInfo:" + i16);
        s(new i0(i16, j16, j17));
        ProgressBar progressBar = this.f159316i;
        if (i16 == 106) {
            this.firstFrameRender = true;
            this.f159314g.animate().alpha(0.0f).setDuration(32L).withEndAction(new tz3.j0(this)).start();
            SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            progressBar.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            q84 q84Var = this.f159321q;
            if (q84Var == null) {
                SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            } else {
                s sVarA = s.f368389k.a(q84Var);
                SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$3");
                SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$3");
                sVarA.w();
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$3");
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$3");
                SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            }
            a aVar = this.onFirstFrameAvailable;
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (i16 != 108) {
            if (i16 == 200) {
                long j18 = this.f159330z;
                boolean z16 = x8.f182599a;
                long jCurrentTimeMillis = System.currentTimeMillis() - j18;
                if (jCurrentTimeMillis <= 300) {
                    tz3.k0 k0Var = new tz3.k0(this);
                    this.A = k0Var;
                    postDelayed(k0Var, 300 - jCurrentTimeMillis);
                } else {
                    SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                    progressBar.setVisibility(0);
                    SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                }
                SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                q84 q84Var2 = this.f159321q;
                if (q84Var2 == null) {
                    SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                } else {
                    s sVarA2 = s.f368389k.a(q84Var2);
                    SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$5");
                    SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$5");
                    sVarA2.h();
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$5");
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$5");
                    SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                }
            } else if (i16 == 201) {
                Runnable runnable = this.A;
                if (runnable != null) {
                    removeCallbacks(runnable);
                    this.A = null;
                }
                SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                progressBar.setVisibility(8);
                SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                q84 q84Var3 = this.f159321q;
                if (q84Var3 == null) {
                    SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                } else {
                    s sVarA3 = s.f368389k.a(q84Var3);
                    SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$6");
                    SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$6");
                    sVarA3.k();
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$6");
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$6");
                    SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                }
            }
        } else if (this.C) {
            j("switch surface view");
            this.C = false;
            getSurfaceDisplay().setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("onInfo", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleVideoView", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (!isLongClickable()) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleVideoView", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return false;
        }
        d dVar = this.f159326v;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        View.OnLongClickListener onLongClickListener = dVar.f368328l2;
        SnsMethodCalculate.markEndTimeMs("getListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        v(view, onLongClickListener);
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleVideoView", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        return true;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        SnsMethodCalculate.markStartTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        q84 q84Var = this.f159321q;
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        } else {
            s sVarA = s.f368389k.a(q84Var);
            SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onSeekComplete$1");
            SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onSeekComplete$1");
            sVarA.u();
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onSeekComplete$1");
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onSeekComplete$1");
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        }
        SnsMethodCalculate.markEndTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnVideoSizeChangedListener
    public void onVideoSizeChanged(ITPPlayer iTPPlayer, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("onVideoSizeChanged", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        j("onVideoSizeChanged width:" + j16 + " height:" + j17);
        this.tpVideoWidth = j16;
        this.tpVideoHeight = j17;
        int i16 = (int) j16;
        int i17 = (int) j17;
        getTextureDisPlay().k(i16, i17);
        if (this.D) {
            getSurfaceDisplay().a(i16, i17);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoSizeChanged", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(boolean r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView.q(boolean, boolean, boolean):void");
    }

    public final void s(di5.l lVar) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        q84 q84Var = this.f159321q;
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        } else {
            lVar.invoke(s.f368389k.a(q84Var));
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        SnsMethodCalculate.markStartTimeMs("setOnClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        super.setOnClickListener(onClickListener);
        MaskImageView maskImageView = this.f159314g;
        maskImageView.setOnClickListener(onClickListener);
        maskImageView.settouchEnable(false);
        SnsMethodCalculate.markEndTimeMs("setOnClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public final void setOnFirstFrameAvailable(a aVar) {
        SnsMethodCalculate.markStartTimeMs("setOnFirstFrameAvailable", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        this.onFirstFrameAvailable = aVar;
        SnsMethodCalculate.markEndTimeMs("setOnFirstFrameAvailable", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        SnsMethodCalculate.markStartTimeMs("setOnLongClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        super.setOnLongClickListener(this);
        MaskImageView maskImageView = this.f159314g;
        maskImageView.setOnLongClickListener(this);
        maskImageView.settouchEnable(false);
        d dVar = this.f159326v;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        dVar.f368328l2 = onLongClickListener;
        SnsMethodCalculate.markEndTimeMs("setListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        SnsMethodCalculate.markEndTimeMs("setOnLongClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public final void setOnPlayComplete(a aVar) {
        SnsMethodCalculate.markStartTimeMs("setOnPlayComplete", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        this.onPlayComplete = aVar;
        SnsMethodCalculate.markEndTimeMs("setOnPlayComplete", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public final void setVideoSpeedRatio(float f16) {
        SnsMethodCalculate.markStartTimeMs("setVideoSpeedRatio", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        m2.j("MicroMsg.FlexibleVideoView", "setVideoSpeedRatio value:%f", Float.valueOf(f16));
        w64.g gVar = this.f159318n.f389443e;
        if (gVar != null) {
            gVar.setPlaySpeedRatio(f16);
        }
        SnsMethodCalculate.markEndTimeMs("setVideoSpeedRatio", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object t(int r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            java.lang.String r0 = "requestFullDownload"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r8 instanceof tz3.o0
            if (r2 == 0) goto L1b
            r2 = r8
            tz3.o0 r2 = (tz3.o0) r2
            int r3 = r2.f368378g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f368378g = r3
            goto L20
        L1b:
            tz3.o0 r2 = new tz3.o0
            r2.<init>(r6, r8)
        L20:
            java.lang.Object r8 = r2.f368376e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f368378g
            r5 = 1
            if (r4 == 0) goto L3e
            if (r4 != r5) goto L33
            java.lang.Object r7 = r2.f368375d
            com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView r7 = (com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5d
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r7
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            com.tencent.mm.ui.widget.MMPinProgressBtn r8 = r6.f159317m
            r4 = 0
            r8.setVisibility(r4)
            tz3.p0 r8 = new tz3.p0
            r8.<init>(r6)
            r2.f368375d = r6
            r2.f368378g = r5
            tz3.y r4 = r6.f159319o
            java.lang.Object r8 = r4.f(r7, r8, r2)
            if (r8 != r3) goto L5c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L5c:
            r7 = r6
        L5d:
            java.lang.String r8 = (java.lang.String) r8
            com.tencent.mm.ui.widget.MMPinProgressBtn r7 = r7.f159317m
            r2 = 8
            r7.setVisibility(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView.t(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void u(int i16, boolean z16) {
        w64.g gVar;
        SnsMethodCalculate.markStartTimeMs("seek", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        boolean z17 = x8.f182599a;
        this.f159330z = System.currentTimeMillis();
        p pVar = this.f159318n;
        w64.g gVar2 = pVar.f389443e;
        if (gVar2 != null) {
            gVar2.seekTo(i16, z16 ? 3 : 1);
        }
        if (z16 && (gVar = pVar.f389443e) != null) {
            gVar.start();
        }
        j("seek timeMs:" + i16 + " afterSeekPlay:" + z16);
        s(new q0(this, i16));
        SnsMethodCalculate.markEndTimeMs("seek", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public final void v(View view, View.OnLongClickListener onLongClickListener) {
        SnsMethodCalculate.markStartTimeMs("showDebugSheet", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        d dVar = this.f159326v;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        dVar.f368328l2 = onLongClickListener;
        SnsMethodCalculate.markEndTimeMs("setListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        if (j1.u().d().r(y2.USERINFO_SNS_VIDEO_INFO_INT_SYNC, 0) == 1) {
            dVar.u();
            SnsMethodCalculate.markEndTimeMs("showDebugSheet", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        View.OnLongClickListener onLongClickListener2 = dVar.f368328l2;
        SnsMethodCalculate.markEndTimeMs("getListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        if (onLongClickListener2 != null) {
            onLongClickListener2.onLongClick(this);
        }
        SnsMethodCalculate.markEndTimeMs("showDebugSheet", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
    }

    public FlexibleVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.surfaceDisplay = h.a(new r0(this));
        this.textureDisPlay = h.a(new s0(this));
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        p pVar = new p(context2);
        this.f159318n = pVar;
        this.f159319o = new y();
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        d dVar = new d(context3);
        this.f159326v = dVar;
        View viewInflate = ad.b(getContext()).inflate(R.layout.dwy, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindViewById = findViewById(R.id.rpl);
        o.f(viewFindViewById, "findViewById(...)");
        this.videoContainer = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.hc1);
        o.f(viewFindViewById2, "findViewById(...)");
        MaskImageView maskImageView = (MaskImageView) viewFindViewById2;
        this.f159314g = maskImageView;
        maskImageView.settouchEnable(false);
        View viewFindViewById3 = findViewById(R.id.hbz);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f159315h = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.rpm);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f159316i = (ProgressBar) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rpn);
        o.f(viewFindViewById5, "findViewById(...)");
        MMPinProgressBtn mMPinProgressBtn = (MMPinProgressBtn) viewFindViewById5;
        this.f159317m = mMPinProgressBtn;
        mMPinProgressBtn.setMax(100);
        SnsMethodCalculate.markStartTimeMs("setPlayer", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        dVar.f368326j2 = pVar;
        SnsMethodCalculate.markEndTimeMs("setPlayer", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        SnsMethodCalculate.markStartTimeMs("setView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        dVar.f368329m2 = this;
        SnsMethodCalculate.markEndTimeMs("setView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        setContentDescription(is4.a.r(getContext(), R.string.jha));
    }

    public FlexibleVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.surfaceDisplay = h.a(new r0(this));
        this.textureDisPlay = h.a(new s0(this));
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        p pVar = new p(context2);
        this.f159318n = pVar;
        this.f159319o = new y();
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        d dVar = new d(context3);
        this.f159326v = dVar;
        View viewInflate = ad.b(getContext()).inflate(R.layout.dwy, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindViewById = findViewById(R.id.rpl);
        o.f(viewFindViewById, "findViewById(...)");
        this.videoContainer = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.hc1);
        o.f(viewFindViewById2, "findViewById(...)");
        MaskImageView maskImageView = (MaskImageView) viewFindViewById2;
        this.f159314g = maskImageView;
        maskImageView.settouchEnable(false);
        View viewFindViewById3 = findViewById(R.id.hbz);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f159315h = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.rpm);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f159316i = (ProgressBar) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rpn);
        o.f(viewFindViewById5, "findViewById(...)");
        MMPinProgressBtn mMPinProgressBtn = (MMPinProgressBtn) viewFindViewById5;
        this.f159317m = mMPinProgressBtn;
        mMPinProgressBtn.setMax(100);
        SnsMethodCalculate.markStartTimeMs("setPlayer", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        dVar.f368326j2 = pVar;
        SnsMethodCalculate.markEndTimeMs("setPlayer", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        SnsMethodCalculate.markStartTimeMs("setView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        dVar.f368329m2 = this;
        SnsMethodCalculate.markEndTimeMs("setView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        setContentDescription(is4.a.r(getContext(), R.string.jha));
    }
}
