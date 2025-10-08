package com.tencent.mm.plugin.sns.cover.preview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sight.base.e;
import com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.core.AssetExtension;
import eo.c;
import eo.g;
import iw3.i;
import iw3.j;
import iw3.k;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nw3.r;
import nw3.s;
import nw3.t;
import nw3.w;
import nw3.x;
import nw3.y;
import nw3.z;
import oh5.h;
import pw3.x0;
import r64.a;
import wq4.q84;
import wq4.r50;
import wq4.s84;
import y64.b;
import y64.v;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001EB\u000f\u0012\u0006\u0010A\u001a\u00020@\u00a2\u0006\u0004\bB\u0010CJ\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\bH\u0002J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u0017\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0006\u0010\u0018\u001a\u00020\bJ\b\u0010\u0019\u001a\u00020\bH\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\u001dH\u0016J\u0010\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0016J\u0010\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u001dH\u0016R\u0018\u0010(\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b(\u0010)R#\u00100\u001a\n +*\u0004\u0018\u00010*0*8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R#\u00105\u001a\n +*\u0004\u0018\u000101018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u00104R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b$\u00106R\u0016\u00107\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0004\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b?\u0010>\u00a8\u0006F"}, d2 = {"Lcom/tencent/mm/plugin/sns/cover/preview/SnsVideoBackPreview;", "Lcom/tencent/mm/plugin/sns/cover/api/AbsSnsBackPreview;", "Leo/c;", "Liw3/g;", "coverInfo", "Lr64/a;", "makeTPMediaInfo", "mediaInfo", "Loh5/f0;", "createFinderPlayView", "Lcom/tencent/mm/plugin/thumbplayer/view/MMTPEffectVideoLayout;", "createVideoLayout", "pauseVideo", "updateVideoMute", "", "mute", "setMute", "isTimelineUI", "enableTimelinePlay", "canPlay", "", ConstantsKinda.INTENT_LITEAPP_PATH, "getLocalTPMediaInfo", "loadCover", AssetExtension.SCENE_PLAY, "onPreOpen", "onPostOpen", "onPreClose", "onPostClose", "", "getLayoutId", "onResume", "onPause", "onDestroy", "getType", "Liw3/k;", "snsCoverStatusProvider", "setCoverFoldStatusProvider", "focusChange", "onChange", "playView", "Lcom/tencent/mm/plugin/thumbplayer/view/MMTPEffectVideoLayout;", "Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverFadeImageView;", "kotlin.jvm.PlatformType", "thumbView$delegate", "Loh5/g;", "getThumbView", "()Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverFadeImageView;", "thumbView", "Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverNoFadeImageView;", "foldThumbView$delegate", "getFoldThumbView", "()Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverNoFadeImageView;", "foldThumbView", "Liw3/k;", "isMute", "Z", "Liw3/g;", "Leo/g;", "audioHelper", "Leo/g;", "localVideoPath", "Ljava/lang/String;", "localMediaId", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "nw3/s", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsVideoBackPreview extends AbsSnsBackPreview implements c {
    public static final s Companion = new s(null);
    private static final float PREVIEW_RATIO = 1.7777778f;
    private static final String TAG = "Finder.SnsVideoBackPreview";
    private final g audioHelper;
    private iw3.g coverInfo;

    /* renamed from: foldThumbView$delegate, reason: from kotlin metadata */
    private final oh5.g foldThumbView;
    private boolean isMute;
    private String localMediaId;
    private String localVideoPath;
    private MMTPEffectVideoLayout playView;
    private k snsCoverStatusProvider;

    /* renamed from: thumbView$delegate, reason: from kotlin metadata */
    private final oh5.g thumbView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsVideoBackPreview(Context context) {
        super(context);
        o.g(context, "context");
        this.thumbView = h.a(new z(this));
        this.foldThumbView = h.a(new w(this));
        g gVar = new g(context);
        this.audioHelper = gVar;
        gVar.f222309c = this;
        getFoldThumbView().setImageBitmap(null);
        getThumbView().setSourceDecodeCallback(new r(this));
    }

    public static final /* synthetic */ boolean access$canPlay(SnsVideoBackPreview snsVideoBackPreview) {
        SnsMethodCalculate.markStartTimeMs("access$canPlay", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        boolean zCanPlay = snsVideoBackPreview.canPlay();
        SnsMethodCalculate.markEndTimeMs("access$canPlay", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return zCanPlay;
    }

    public static final /* synthetic */ void access$createFinderPlayView(SnsVideoBackPreview snsVideoBackPreview, a aVar) {
        SnsMethodCalculate.markStartTimeMs("access$createFinderPlayView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        snsVideoBackPreview.createFinderPlayView(aVar);
        SnsMethodCalculate.markEndTimeMs("access$createFinderPlayView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    public static final /* synthetic */ iw3.g access$getCoverInfo$p(SnsVideoBackPreview snsVideoBackPreview) {
        SnsMethodCalculate.markStartTimeMs("access$getCoverInfo$p", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        iw3.g gVar = snsVideoBackPreview.coverInfo;
        SnsMethodCalculate.markEndTimeMs("access$getCoverInfo$p", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return gVar;
    }

    public static final /* synthetic */ SnsCoverNoFadeImageView access$getFoldThumbView(SnsVideoBackPreview snsVideoBackPreview) {
        SnsMethodCalculate.markStartTimeMs("access$getFoldThumbView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        SnsCoverNoFadeImageView foldThumbView = snsVideoBackPreview.getFoldThumbView();
        SnsMethodCalculate.markEndTimeMs("access$getFoldThumbView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return foldThumbView;
    }

    public static final /* synthetic */ String access$getLocalMediaId$p(SnsVideoBackPreview snsVideoBackPreview) {
        SnsMethodCalculate.markStartTimeMs("access$getLocalMediaId$p", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        String str = snsVideoBackPreview.localMediaId;
        SnsMethodCalculate.markEndTimeMs("access$getLocalMediaId$p", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return str;
    }

    public static final /* synthetic */ String access$getLocalVideoPath$p(SnsVideoBackPreview snsVideoBackPreview) {
        SnsMethodCalculate.markStartTimeMs("access$getLocalVideoPath$p", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        String str = snsVideoBackPreview.localVideoPath;
        SnsMethodCalculate.markEndTimeMs("access$getLocalVideoPath$p", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return str;
    }

    public static final /* synthetic */ MMTPEffectVideoLayout access$getPlayView$p(SnsVideoBackPreview snsVideoBackPreview) {
        SnsMethodCalculate.markStartTimeMs("access$getPlayView$p", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        MMTPEffectVideoLayout mMTPEffectVideoLayout = snsVideoBackPreview.playView;
        SnsMethodCalculate.markEndTimeMs("access$getPlayView$p", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return mMTPEffectVideoLayout;
    }

    public static final /* synthetic */ k access$getSnsCoverStatusProvider$p(SnsVideoBackPreview snsVideoBackPreview) {
        SnsMethodCalculate.markStartTimeMs("access$getSnsCoverStatusProvider$p", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        k kVar = snsVideoBackPreview.snsCoverStatusProvider;
        SnsMethodCalculate.markEndTimeMs("access$getSnsCoverStatusProvider$p", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return kVar;
    }

    public static final /* synthetic */ SnsCoverFadeImageView access$getThumbView(SnsVideoBackPreview snsVideoBackPreview) {
        SnsMethodCalculate.markStartTimeMs("access$getThumbView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        SnsCoverFadeImageView thumbView = snsVideoBackPreview.getThumbView();
        SnsMethodCalculate.markEndTimeMs("access$getThumbView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return thumbView;
    }

    private final boolean canPlay() {
        SnsMethodCalculate.markStartTimeMs("canPlay", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        boolean z16 = (!isTimelineUI() || (isTimelineUI() && enableTimelinePlay())) && this.playView != null;
        SnsMethodCalculate.markEndTimeMs("canPlay", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return z16;
    }

    private final void createFinderPlayView(a aVar) {
        SnsMethodCalculate.markStartTimeMs("createFinderPlayView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        if (this.playView != null) {
            onDestroy();
            removeView(this.playView);
            this.playView = null;
        }
        this.playView = createVideoLayout(aVar);
        StringBuilder sb6 = new StringBuilder("playView[");
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.playView;
        sb6.append(mMTPEffectVideoLayout != null ? Integer.valueOf(mMTPEffectVideoLayout.hashCode()) : null);
        sb6.append("]createVideoLayout");
        m2.j(TAG, sb6.toString(), null);
        addView(this.playView, 0);
        SnsMethodCalculate.markEndTimeMs("createFinderPlayView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    private final MMTPEffectVideoLayout createVideoLayout(a mediaInfo) {
        int i16;
        float f16;
        float f17;
        SnsMethodCalculate.markStartTimeMs("createVideoLayout", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        Context context = getContext();
        o.f(context, "getContext(...)");
        MMTPEffectVideoLayout mMTPEffectVideoLayout = new MMTPEffectVideoLayout(context, false);
        mMTPEffectVideoLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        mMTPEffectVideoLayout.f();
        mMTPEffectVideoLayout.setMediaInfo(mediaInfo);
        mMTPEffectVideoLayout.setKeepScreenOn(true);
        b player = mMTPEffectVideoLayout.getPlayer();
        if (player != null) {
            ((v) player).f432468k = true;
        }
        b player2 = mMTPEffectVideoLayout.getPlayer();
        if (player2 != null) {
            ((v) player2).A(true);
        }
        b player3 = mMTPEffectVideoLayout.getPlayer();
        if (player3 != null) {
            ((v) player3).C(false);
        }
        mMTPEffectVideoLayout.getEffectRenderReport().f316977b = 1;
        int i17 = mediaInfo.f342886v;
        if (i17 > 0 && (i16 = mediaInfo.f342887w) > 0) {
            int i18 = mediaInfo.f342875k;
            if (i18 == 90 || i18 == 270) {
                f16 = i17 * 1.0f;
                f17 = i16;
            } else {
                f16 = i16 * 1.0f;
                f17 = i17;
            }
            if (f16 / f17 < PREVIEW_RATIO) {
                mMTPEffectVideoLayout.getEffectManager().d();
            }
        }
        mMTPEffectVideoLayout.setOnFirstFrameAvailable(new t(this));
        mMTPEffectVideoLayout.setOnSurfaceDestroyListener(new nw3.v(this));
        SnsMethodCalculate.markEndTimeMs("createVideoLayout", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return mMTPEffectVideoLayout;
    }

    private final boolean enableTimelinePlay() {
        SnsMethodCalculate.markStartTimeMs("enableTimelinePlay", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        k kVar = this.snsCoverStatusProvider;
        if (kVar != null && kVar.getStatus().f274829a && isTimelineUI()) {
            SnsMethodCalculate.markEndTimeMs("enableTimelinePlay", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("enableTimelinePlay", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return true;
    }

    private final SnsCoverNoFadeImageView getFoldThumbView() {
        SnsMethodCalculate.markStartTimeMs("getFoldThumbView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        SnsCoverNoFadeImageView snsCoverNoFadeImageView = (SnsCoverNoFadeImageView) this.foldThumbView.getValue();
        SnsMethodCalculate.markEndTimeMs("getFoldThumbView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return snsCoverNoFadeImageView;
    }

    private final a getLocalTPMediaInfo(String path) {
        i snsCoverReporter;
        i snsCoverReporter2;
        SnsMethodCalculate.markStartTimeMs("getLocalTPMediaInfo", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        m2.j(TAG, "getLocalTPMediaInfo path:" + path, null);
        com.tencent.mm.plugin.sight.base.b bVarC = e.c(path, true);
        if (bVarC == null) {
            SnsMethodCalculate.markEndTimeMs("getLocalTPMediaInfo", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
            return null;
        }
        k kVar = this.snsCoverStatusProvider;
        if (kVar != null && (snsCoverReporter2 = kVar.getSnsCoverReporter()) != null) {
            ((ow3.a) snsCoverReporter2).c(bVarC.toString());
        }
        k kVar2 = this.snsCoverStatusProvider;
        if (kVar2 != null && (snsCoverReporter = kVar2.getSnsCoverReporter()) != null) {
            ((ow3.a) snsCoverReporter).g(true);
        }
        if (path == null) {
            path = "";
        }
        a aVar = new a("", path, "", bVarC.f152632c, bVarC.f152633d);
        aVar.f342869e = true;
        aVar.f342875k = bVarC.f152643n;
        SnsMethodCalculate.markEndTimeMs("getLocalTPMediaInfo", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return aVar;
    }

    private final SnsCoverFadeImageView getThumbView() {
        SnsMethodCalculate.markStartTimeMs("getThumbView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        SnsCoverFadeImageView snsCoverFadeImageView = (SnsCoverFadeImageView) this.thumbView.getValue();
        SnsMethodCalculate.markEndTimeMs("getThumbView", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return snsCoverFadeImageView;
    }

    private final boolean isTimelineUI() {
        j status;
        SnsMethodCalculate.markStartTimeMs("isTimelineUI", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        k kVar = this.snsCoverStatusProvider;
        boolean z16 = false;
        if (kVar != null && (status = kVar.getStatus()) != null && !status.f274830b) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isTimelineUI", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return z16;
    }

    private final a makeTPMediaInfo(iw3.g coverInfo) {
        LinkedList linkedList;
        Object next;
        i snsCoverReporter;
        i snsCoverReporter2;
        LinkedList linkedList2;
        SnsMethodCalculate.markStartTimeMs("makeTPMediaInfo", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        StringBuilder sb6 = new StringBuilder("makeTPMediaInfo sns id:");
        s1 s1Var = (s1) coverInfo;
        Long lD0 = s1Var.D0();
        o.f(lD0, "getSnsObjId(...)");
        sb6.append(x0.t0(lD0.longValue()));
        m2.j(TAG, sb6.toString(), null);
        a2 a2VarIc = l4.ic();
        Long lD02 = s1Var.D0();
        SnsInfo snsInfoE1 = a2VarIc.e1(lD02 == null ? -1L : lD02.longValue());
        if (snsInfoE1 != null) {
            r50 r50Var = snsInfoE1.getTimeLine().ContentObj;
            if (((r50Var == null || (linkedList2 = r50Var.f408750h) == null) ? 0 : linkedList2.size()) >= 1) {
                r50 r50Var2 = snsInfoE1.getTimeLine().ContentObj;
                if (r50Var2 != null && (linkedList = r50Var2.f408750h) != null) {
                    Iterator it = linkedList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (((q84) next).f408100e == 6) {
                            break;
                        }
                    }
                    q84 q84Var = (q84) next;
                    if (q84Var != null) {
                        if (w6.k(s1Var.F0())) {
                            StringBuilder sb7 = new StringBuilder("local size:");
                            sb7.append(w6.l(s1Var.F0()));
                            sb7.append(" target:");
                            SnsMethodCalculate.markStartTimeMs("getVideoSize", "com.tencent.mm.plugin.sns.storage.SnsCover");
                            Long lValueOf = Long.valueOf(s1Var.field_size);
                            SnsMethodCalculate.markEndTimeMs("getVideoSize", "com.tencent.mm.plugin.sns.storage.SnsCover");
                            sb7.append(lValueOf);
                            m2.j(TAG, sb7.toString(), null);
                            long jL = w6.l(s1Var.F0());
                            SnsMethodCalculate.markStartTimeMs("getVideoSize", "com.tencent.mm.plugin.sns.storage.SnsCover");
                            Long lValueOf2 = Long.valueOf(s1Var.field_size);
                            SnsMethodCalculate.markEndTimeMs("getVideoSize", "com.tencent.mm.plugin.sns.storage.SnsCover");
                            if (lValueOf2 != null && jL == lValueOf2.longValue()) {
                                a localTPMediaInfo = getLocalTPMediaInfo(s1Var.F0());
                                SnsMethodCalculate.markEndTimeMs("makeTPMediaInfo", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
                                return localTPMediaInfo;
                            }
                        }
                        w6.h(s1Var.F0());
                        m2.j(TAG, "get online TPMediaInfo url:" + q84Var.f408102g + " width:" + q84Var.f408109p.f409681d + " height:" + q84Var.f408109p.f409682e, null);
                        if (!TextUtils.isEmpty(q84Var.f408102g)) {
                            this.localMediaId = q84Var.f408099d;
                            String str = f6.d(l4.ga(), q84Var.f408099d) + "vdieo_bg_";
                            this.localVideoPath = str;
                            String str2 = q84Var.f408099d;
                            String str3 = q84Var.f408102g;
                            s84 s84Var = q84Var.f408109p;
                            a aVar = new a(str2, str, str3, (int) s84Var.f409681d, (int) s84Var.f409682e);
                            k kVar = this.snsCoverStatusProvider;
                            if (kVar != null && (snsCoverReporter2 = kVar.getSnsCoverReporter()) != null) {
                                ((ow3.a) snsCoverReporter2).c(aVar.toString());
                            }
                            k kVar2 = this.snsCoverStatusProvider;
                            if (kVar2 != null && (snsCoverReporter = kVar2.getSnsCoverReporter()) != null) {
                                ((ow3.a) snsCoverReporter).g(false);
                            }
                            SnsMethodCalculate.markEndTimeMs("makeTPMediaInfo", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
                            return aVar;
                        }
                    }
                }
            } else {
                m2.e(TAG, "something error", null);
            }
        }
        if (!w6.k(s1Var.F0())) {
            SnsMethodCalculate.markEndTimeMs("makeTPMediaInfo", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
            return null;
        }
        a localTPMediaInfo2 = getLocalTPMediaInfo(s1Var.F0());
        SnsMethodCalculate.markEndTimeMs("makeTPMediaInfo", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return localTPMediaInfo2;
    }

    private final void pauseVideo() {
        b player;
        SnsMethodCalculate.markStartTimeMs("pauseVideo", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        m2.j(TAG, "[pauseVideo]", null);
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.playView;
        if (mMTPEffectVideoLayout != null && (player = mMTPEffectVideoLayout.getPlayer()) != null) {
            b.h(player, false, false, 3, null);
        }
        this.audioHelper.a();
        SnsMethodCalculate.markEndTimeMs("pauseVideo", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    private final void setMute(boolean z16) {
        b player;
        SnsMethodCalculate.markStartTimeMs("setMute", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        m2.j(TAG, "setMute:" + z16, null);
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.playView;
        if (mMTPEffectVideoLayout != null && (player = mMTPEffectVideoLayout.getPlayer()) != null) {
            ((v) player).C(z16);
        }
        if (z16) {
            this.audioHelper.a();
        } else {
            this.audioHelper.b();
        }
        SnsMethodCalculate.markEndTimeMs("setMute", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void updateVideoMute() {
        /*
            r4 = this;
            java.lang.String r0 = "updateVideoMute"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            iw3.k r2 = r4.snsCoverStatusProvider
            if (r2 == 0) goto L2b
            iw3.j r2 = r2.getStatus()
            boolean r2 = r2.f274829a
            if (r2 != 0) goto L25
            boolean r2 = gp.b.y()
            if (r2 != 0) goto L25
            android.content.Context r2 = r4.getContext()
            r3 = 0
            boolean r2 = gp.b.F(r2, r3)
            if (r2 == 0) goto L26
        L25:
            r3 = 1
        L26:
            r4.isMute = r3
            r4.setMute(r3)
        L2b:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview.updateVideoMute():void");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return R.layout.crc;
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        return 2;
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void loadCover(iw3.g gVar) {
        SnsMethodCalculate.markStartTimeMs("loadCover", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        this.coverInfo = gVar;
        if (gVar == null) {
            SnsMethodCalculate.markEndTimeMs("loadCover", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
            return;
        }
        SnsCoverFadeImageView thumbView = getThumbView();
        o.f(thumbView, "<get-thumbView>(...)");
        s1 s1Var = (s1) gVar;
        String userName = s1Var.getUserName();
        o.f(userName, "getUserName(...)");
        Long lD0 = s1Var.D0();
        o.f(lD0, "getSnsObjId(...)");
        long jLongValue = lD0.longValue();
        String strE0 = s1Var.E0();
        int i16 = SnsCoverFadeImageView.f154205g;
        thumbView.p(userName, jLongValue, strE0, false);
        a aVarMakeTPMediaInfo = makeTPMediaInfo(gVar);
        if (aVarMakeTPMediaInfo != null) {
            ah0.v.V(new x(this, aVarMakeTPMediaInfo));
        }
        SnsMethodCalculate.markEndTimeMs("loadCover", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    @Override // eo.c
    public void onChange(int i16) {
        SnsMethodCalculate.markStartTimeMs("onChange", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        m2.j(TAG, "focusChange " + i16, null);
        if (i16 == -1) {
            pauseVideo();
        }
        SnsMethodCalculate.markEndTimeMs("onChange", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onDestroy() {
        b player;
        b player2;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        StringBuilder sb6 = new StringBuilder("playView[");
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.playView;
        sb6.append(mMTPEffectVideoLayout != null ? Integer.valueOf(mMTPEffectVideoLayout.hashCode()) : null);
        sb6.append("] onDestroy");
        m2.j(TAG, sb6.toString(), null);
        MMTPEffectVideoLayout mMTPEffectVideoLayout2 = this.playView;
        if (mMTPEffectVideoLayout2 != null && (player2 = mMTPEffectVideoLayout2.getPlayer()) != null) {
            player2.stop();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout3 = this.playView;
        if (mMTPEffectVideoLayout3 != null && (player = mMTPEffectVideoLayout3.getPlayer()) != null) {
            player.recycle();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout4 = this.playView;
        if (mMTPEffectVideoLayout4 != null) {
            mMTPEffectVideoLayout4.g();
        }
        this.audioHelper.a();
        g gVar = this.audioHelper;
        if (gVar.f222309c == this) {
            gVar.f222309c = null;
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        pauseVideo();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPostClose() {
        SnsMethodCalculate.markStartTimeMs("onPostClose", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        if (isTimelineUI()) {
            pauseVideo();
        } else {
            setMute(true);
        }
        SnsMethodCalculate.markEndTimeMs("onPostClose", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPostOpen() {
        SnsMethodCalculate.markStartTimeMs("onPostOpen", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        play();
        SnsMethodCalculate.markEndTimeMs("onPostOpen", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPreClose() {
        SnsMethodCalculate.markStartTimeMs("onPreClose", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        m2.j(TAG, "[onPreClose]", null);
        SnsMethodCalculate.markEndTimeMs("onPreClose", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPreOpen() {
        SnsMethodCalculate.markStartTimeMs("onPreOpen", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        m2.j(TAG, "[onPreOpen]", null);
        getFoldThumbView().setVisibility(4);
        SnsMethodCalculate.markEndTimeMs("onPreOpen", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        if (canPlay()) {
            play();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    public final void play() {
        b player;
        i snsCoverReporter;
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        m2.j(TAG, "start play " + System.currentTimeMillis(), null);
        getFoldThumbView().setVisibility(4);
        k kVar = this.snsCoverStatusProvider;
        if (kVar != null && (snsCoverReporter = kVar.getSnsCoverReporter()) != null) {
            ((ow3.a) snsCoverReporter).e();
        }
        updateVideoMute();
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.playView;
        b player2 = mMTPEffectVideoLayout != null ? mMTPEffectVideoLayout.getPlayer() : null;
        if (player2 != null) {
            ((v) player2).f432468k = true;
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout2 = this.playView;
        if (mMTPEffectVideoLayout2 != null && (player = mMTPEffectVideoLayout2.getPlayer()) != null) {
            ((v) player).O();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout3 = this.playView;
        b player3 = mMTPEffectVideoLayout3 != null ? mMTPEffectVideoLayout3.getPlayer() : null;
        v vVar = player3 instanceof v ? (v) player3 : null;
        y64.h hVar = vVar != null ? vVar.f432463f : null;
        if (hVar != null) {
            hVar.f432432m = new y(this);
        }
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void setCoverFoldStatusProvider(k snsCoverStatusProvider) {
        SnsMethodCalculate.markStartTimeMs("setCoverFoldStatusProvider", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
        o.g(snsCoverStatusProvider, "snsCoverStatusProvider");
        super.setCoverFoldStatusProvider(snsCoverStatusProvider);
        this.snsCoverStatusProvider = snsCoverStatusProvider;
        SnsMethodCalculate.markEndTimeMs("setCoverFoldStatusProvider", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview");
    }
}
