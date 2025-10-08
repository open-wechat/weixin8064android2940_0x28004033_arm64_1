package com.tencent.mm.plugin.story.ui.view.gallery;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.StoryPreviewReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WCStoryVideoPlayReportStruct;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.pluginsdk.ui.a;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.core.AssetExtension;
import d24.d;
import e24.f;
import e24.g;
import j24.x1;
import j24.y1;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n90.e;
import nt0.kc;
import rg0.j1;
import v14.k0;
import v14.w;
import wq4.x16;
import z14.h;
import z14.i;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\u0002J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/gallery/StoryVideoView;", "Lcom/tencent/mm/modelvideo/MMVideoView;", "", "getSessionId", "", "mute", "Loh5/f0;", "setMute", "show", "setNeedShowLoading", "", "getStayTime", "getErrorCode", "getFilePath", "Lcom/tencent/mm/pluginsdk/ui/k1;", "scaleType", "setScaleType", "", "R1", "J", "getFirstPlayWaitTime", "()J", "setFirstPlayWaitTime", "(J)V", "firstPlayWaitTime", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StoryVideoView extends MMVideoView {
    public static final /* synthetic */ int T1 = 0;
    public boolean H1;
    public boolean I1;
    public boolean J1;
    public boolean K1;
    public String L1;
    public boolean M1;
    public RelativeLayout N1;
    public ImageView O1;
    public h P1;
    public long Q1;

    /* renamed from: R1, reason: from kotlin metadata */
    public long firstPlayWaitTime;
    public TextView S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        setRootPath(w6.i(w.f377876t.b(), true));
        this.f179457y.post(new a(this));
        setIsShowBasicControls(false);
        this.f179446n.setVisibility(8);
        this.f179440e = "MicroMsg.StoryVideoView";
        this.I1 = true;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void K() {
        super.K();
        this.N1 = new RelativeLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        this.O1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ImageView imageView2 = this.O1;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.f179444i;
        RelativeLayout relativeLayout2 = this.N1;
        if (relativeLayout2 == null) {
            o.o("fakeLayer");
            throw null;
        }
        relativeLayout.addView(relativeLayout2, new ViewGroup.LayoutParams(-1, -1));
        this.f179444i.addView(this.O1, 0);
        this.S1 = (TextView) findViewById(R.id.p0r);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
        super.R4(i16, i17);
        m2.j(this.f179440e, "onGetVideoSize, mediaId:" + getMediaId() + ", isLocalVideo:" + this.J1 + ", isPrepareVideo:" + this.f67535z1 + ", isPrepared:" + this.E + ", playerStatus:" + this.f67525r1 + ", downloadStatus:" + this.f67524q1, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void T() {
        if (this.I1) {
            q3 q3Var = this.f179457y;
            if (q3Var.hasMessages(1) || this.M) {
                return;
            }
            q3Var.sendEmptyMessageDelayed(1, 800L);
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void U(boolean z16) {
        m2.o(this.f179440e, N() + " startTimer, isLocalVideo:" + this.J1, new Object[0]);
        if (this.J1) {
            return;
        }
        super.U(z16);
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void V() {
        m2.o(this.f179440e, N() + " stopTimer, isLocalVideo:" + this.J1, new Object[0]);
        super.V();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public boolean Z(int i16, PInt start, PInt end) {
        String str;
        o.g(start, "start");
        o.g(end, "end");
        start.value = Math.max(i16, this.f67532x1);
        int i17 = this.f67525r1;
        if (i17 == 1) {
            start.value = i16;
            end.value = this.f67534y1 + i16;
            str = "step1;";
        } else {
            str = "";
        }
        if (i17 == 2) {
            int i18 = i16 - 8;
            start.value = i18;
            if (i18 < 0) {
                start.value = 0;
            }
            end.value = start.value + this.f67534y1 + 8;
            str = str + "step2;";
        }
        int i19 = this.f67525r1;
        if (i19 == 3) {
            start.value = this.f67532x1;
            end.value = i16 + 1 + this.C1.f9808b;
            str = str + "step3;";
        } else if (i19 == 4) {
            start.value = this.f67532x1;
            end.value = this.f67534y1 + i16 + 1 + this.C1.f9808b;
            str = str + "step4;";
        }
        int i26 = end.value;
        int i27 = this.f67527t1;
        if (i26 >= i27 + 1) {
            end.value = i27 + 1;
            str = str + "step5;";
        }
        String str2 = str;
        int i28 = end.value;
        int i29 = start.value;
        if (i28 < i29) {
            end.value = i29 + this.C1.f9808b;
            return false;
        }
        m2.j(this.f179440e, "%s calcDownloadRange range[%d, %d] playTime[%d] playStatus[%d] cache[%d, %d] [%s] %s", N(), Integer.valueOf(start.value), Integer.valueOf(end.value), Integer.valueOf(i16), Integer.valueOf(this.f67525r1), Integer.valueOf(this.f67532x1), Integer.valueOf(this.f67534y1), this.f67533y0, str2);
        return true;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public boolean a0(int i16) {
        boolean zA0 = super.a0(i16);
        m2.j(this.f179440e, "checkCanPlay, cachePlayTime:" + this.f67532x1 + ", ret:" + zA0, null);
        return zA0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void c() {
        m2.j(this.f179440e, "onUIDestroy, isLocalVideo:" + this.J1, null);
        super.c();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void e() {
        m2.j(this.f179440e, "onUIPause, isLocalVideo:" + this.J1, null);
        if (!this.J1) {
            super.e();
            return;
        }
        w3 w3Var = this.f179449q;
        if (w3Var != null) {
            w3Var.pause();
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, aw0.f0
    public void f(String str, long j16, long j17) {
        int i16;
        if (x8.D0(this.f67533y0, str)) {
            getCurrPosMs();
            this.f179449q.isPlaying();
            N();
            if ((getCurrPosMs() <= 0 || (i16 = this.f67525r1) == 1 || i16 == 0) && b0(getCurrPosSec())) {
                U(true);
            }
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void g() {
        m2.j(this.f179440e, "onUIResume, isLocalVideo:" + this.J1, null);
        if (this.J1) {
            return;
        }
        super.g();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public void g0() {
        m2.j(this.f179440e, "prepareVideo, surfaceAvailable:" + this.K1, null);
        w3 w3Var = this.f179449q;
        if (w3Var != null) {
            o.e(w3Var, "null cannot be cast to non-null type com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoPlayTextureView");
            ((StoryVideoPlayTextureView) w3Var).setNeedResetExtractor(k0());
        }
        String filepath = this.f67521l1;
        o.f(filepath, "filepath");
        o0(filepath);
        super.g0();
    }

    public final int getErrorCode() {
        return this.R.f180435k;
    }

    public final String getFilePath() {
        String filepath = this.f67521l1;
        o.f(filepath, "filepath");
        return filepath;
    }

    public final long getFirstPlayWaitTime() {
        return this.firstPlayWaitTime;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public String getSessionId() {
        String str = this.L1;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    public final int getStayTime() {
        long j16 = this.Q1;
        boolean z16 = x8.f182599a;
        return (int) (SystemClock.elapsedRealtime() - j16);
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void i(boolean z16, String str, int i16) {
        super.i(z16, str, i16);
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public void i0() {
        super.i0();
        this.K1 = false;
        this.L1 = null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean j() {
        if (this.J1) {
            return false;
        }
        return super.j();
    }

    public final boolean k0() {
        if (this.J1) {
            return false;
        }
        try {
            return j1.u().d().o(y2.USERINFO_VIDEO_NEED_RESET_EXTRACTOR_BOOLEAN, false);
        } catch (Exception e16) {
            m2.n(this.f179440e, e16, "check need reset error", new Object[0]);
            return false;
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.u3
    public void l() {
        m2.j(this.f179440e, "onSurfaceAvailable", null);
        this.K1 = true;
    }

    public final void l0(h item, String str) {
        o.g(item, "item");
        TextView textView = this.S1;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.P1 = item;
        x16 x16Var = item.f441080f;
        RelativeLayout relativeLayout = this.N1;
        if (relativeLayout == null) {
            o.o("fakeLayer");
            throw null;
        }
        relativeLayout.setVisibility(8);
        ImageView imageView = this.O1;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (!(item.f441079e != i.f441082d)) {
            m2.j(this.f179440e, "play empty item", null);
            T();
            return;
        }
        if (item.a()) {
            m2.j(this.f179440e, "LogStory: play fake video", null);
        } else {
            m2.j(this.f179440e, "LogStory: play normal video", null);
            k0 k0Var = k0.f377867a;
            String strD = k0Var.d(x16Var);
            if (w6.l(strD) > 0) {
                m2.j(this.f179440e, "play " + strD + " downloadDone now can play " + x16Var.f413917d, null);
                this.f67521l1 = strD;
                if (strD != null) {
                    m0(strD);
                }
            } else {
                e24.o oVarB = k0Var.b(item);
                int iL = (int) w6.l(oVarB.field_filePath);
                m2.j(this.f179440e, "play " + strD + " error try play from url or videoCache " + x16Var.f413917d + " fileLength:" + iL + " cacheSize:" + oVarB.field_cacheSize, null);
                if (iL < oVarB.field_cacheSize) {
                    oVarB.field_cacheSize = iL;
                    w.f377876t.k().O0(oVarB);
                }
                m2.j(this.f179440e, String.valueOf(oVarB), null);
                boolean zY0 = oVarB.y0();
                int i16 = item.f441077c;
                if (zY0 && w6.k(oVarB.field_filePath)) {
                    m2.j(this.f179440e, "play " + x16Var.f413917d + " download finish", null);
                    this.f67521l1 = oVarB.field_filePath;
                    this.f67533y0 = k0Var.a(i16, x16Var.f413919f);
                    String filepath = this.f67521l1;
                    o.f(filepath, "filepath");
                    m0(filepath);
                } else {
                    if (oVarB.y0() && !w6.k(oVarB.field_filePath)) {
                        m2.j(this.f179440e, "error downloadFinish " + oVarB.y0() + " ret:" + w6.k(oVarB.field_filePath), null);
                        oVarB.field_cacheSize = 0;
                        oVarB.field_totalSize = 0;
                        w.f377876t.k().O0(oVarB);
                    }
                    m2.j(this.f179440e, "play " + x16Var.f413917d + ' ' + str + " start online play " + oVarB.field_filePath, null);
                    i0();
                    this.f179449q.stop();
                    this.f179449q.setVideoCallback(this);
                    this.J1 = false;
                    this.A = true;
                    setNeedShowLoading(true);
                    super.i(false, item.f441080f.f413919f, (int) x16Var.f413936z);
                    this.f67521l1 = oVarB.field_filePath;
                    this.f67533y0 = k0Var.a(i16, x16Var.f413919f);
                    this.L1 = str;
                    this.Q1 = SystemClock.elapsedRealtime();
                    this.firstPlayWaitTime = 0L;
                    start();
                }
            }
        }
        setLoop(true);
        Object obj = this.f179449q;
        o.e(obj, "null cannot be cast to non-null type android.view.View");
        View view = (View) obj;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/StoryVideoView", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/plugin/story/model/gallery/StoryVideoItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/gallery/StoryVideoView", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/plugin/story/model/gallery/StoryVideoItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void m0(String str) {
        String str2;
        m2.j(this.f179440e, "playLocalVideo: " + str + ", isPlayingNow:" + this.f179449q.isPlaying(), null);
        if (this.f179449q == null) {
            this.f179449q = y(getContext());
        }
        i0();
        w3 w3Var = this.f179449q;
        if (w3Var != null) {
            w3Var.stop();
        }
        w3 w3Var2 = this.f179449q;
        if (w3Var2 != null) {
            w3Var2.setMute(this.H1);
        }
        this.S = false;
        this.J1 = true;
        setDownloadStatus(3);
        setNeedShowLoading(false);
        w3 w3Var3 = this.f179449q;
        o.e(w3Var3, "null cannot be cast to non-null type com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoPlayTextureView");
        ((StoryVideoPlayTextureView) w3Var3).setNeedResetExtractor(k0());
        this.f179449q.setVideoPath(str);
        boolean z16 = x8.f182599a;
        this.Q1 = SystemClock.elapsedRealtime();
        this.firstPlayWaitTime = 0L;
        h hVar = this.P1;
        if (hVar == null || (str2 = hVar.f441078d) == null) {
            str2 = "";
        }
        g gVarG = w.f377876t.g();
        f fVarS0 = gVarG.S0(str2);
        boolean zY0 = fVarS0.y0();
        long j16 = fVarS0.field_readId;
        long j17 = fVarS0.field_syncId;
        if (j16 != j17) {
            fVarS0.field_readId = j17;
            fVarS0.field_readTime = kc.c();
            boolean zG1 = gVarG.g1(fVarS0);
            boolean zY02 = fVarS0.y0();
            if (zG1 && zY0 && !zY02) {
                gVarG.doNotify("notify_story_read", 1, fVarS0);
            }
        }
        this.f179449q.setVideoCallback(new x1(this));
        this.M1 = false;
        this.L1 = null;
        o0(str);
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, aw0.f0
    public void n(String str, int i16) {
        super.n(str, i16);
    }

    public final void n0() {
        WCStoryVideoPlayReportStruct wCStoryVideoPlayReportStruct = new WCStoryVideoPlayReportStruct();
        h hVar = this.P1;
        wCStoryVideoPlayReportStruct.f59200d = wCStoryVideoPlayReportStruct.b("StoryId", String.valueOf(hVar != null ? Long.valueOf(hVar.f441076b) : null), true);
        StoryPreviewReportStruct storyPreviewReportStruct = d.f207630d;
        wCStoryVideoPlayReportStruct.f59201e = storyPreviewReportStruct.f57998e;
        wCStoryVideoPlayReportStruct.f59203g = storyPreviewReportStruct.f58007n == 1 ? 1L : 0L;
        wCStoryVideoPlayReportStruct.f59206j = this.firstPlayWaitTime;
        wCStoryVideoPlayReportStruct.f59211o = getStayTime();
        wCStoryVideoPlayReportStruct.f59212p = getErrorCode();
        wCStoryVideoPlayReportStruct.Q = 1L;
        StoryPreviewReportStruct storyPreviewReportStruct2 = d.f207630d;
        wCStoryVideoPlayReportStruct.R = storyPreviewReportStruct2.f57997d;
        wCStoryVideoPlayReportStruct.S = storyPreviewReportStruct2.f58003j;
        wCStoryVideoPlayReportStruct.f59205i = getCurrPosMs();
        System.currentTimeMillis();
        if (System.currentTimeMillis() - wCStoryVideoPlayReportStruct.S < 500) {
            return;
        }
        h hVar2 = this.P1;
        try {
            w.f377876t.l().post(new y1(this, wCStoryVideoPlayReportStruct, hVar2 != null ? hVar2.f441076b : 0L));
        } catch (Exception e16) {
            m2.n(this.f179440e, e16, "reportStopLocalVideo", new Object[0]);
            wCStoryVideoPlayReportStruct.k();
        }
    }

    public final void o0(String str) {
        Object objM = j1.u().d().m(y2.USERINFO_LOCAL_SIGHT_DEBUGINFO_INT_SYNC, 0);
        o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        if (((Integer) objM).intValue() == 1) {
            TextView textView = this.S1;
            if (textView != null) {
                ((e) ((com.tencent.mm.feature.sight.api.o) n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
                textView.setText(com.tencent.mm.plugin.sight.base.e.d(str));
            }
            TextView textView2 = this.S1;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        m2.j(this.f179440e, "onCompletion, currPosMs:" + getCurrPosMs() + ", playStatus:" + this.f67525r1 + ", downloadStatus:" + this.f67524q1, null);
        if (getCurrPosMs() <= 0) {
            return;
        }
        h1 h1Var = this.f179452t;
        if (h1Var != null) {
            h1Var.F(getSessionId(), getMediaId());
        }
        super.onCompletion();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean pause() {
        m2.j(this.f179440e, "pause, isLocalVideo:" + this.J1, null);
        if (!this.J1) {
            return super.pause();
        }
        this.M1 = true;
        this.f179449q.pause();
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.v3
    public void q() {
        super.q();
        Object obj = this.f179449q;
        o.e(obj, "null cannot be cast to non-null type android.view.View");
        View view = (View) obj;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/StoryVideoView", "onTextureUpdate", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/gallery/StoryVideoView", "onTextureUpdate", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if (this.firstPlayWaitTime <= 0) {
            long j16 = this.Q1;
            boolean z16 = x8.f182599a;
            this.firstPlayWaitTime = SystemClock.elapsedRealtime() - j16;
            String str = this.f179440e;
            StringBuilder sb6 = new StringBuilder("onTextureUpdate firstPlayWaitTime ");
            sb6.append(this.firstPlayWaitTime);
            sb6.append(" storyId: ");
            h hVar = this.P1;
            sb6.append(hVar != null ? Long.valueOf(hVar.f441076b) : null);
            m2.j(str, sb6.toString(), null);
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.t3
    public void r(boolean z16) {
        if (this.J1) {
            return;
        }
        super.r(z16);
    }

    public final void setFirstPlayWaitTime(long j16) {
        this.firstPlayWaitTime = j16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void setMute(boolean z16) {
        super.setMute(z16);
        this.H1 = z16;
        w3 w3Var = this.f179449q;
        if (w3Var != null) {
            w3Var.setMute(z16);
        }
    }

    public final void setNeedShowLoading(boolean z16) {
        m2.j(this.f179440e, hashCode() + " setNeedShowLoading: " + z16, null);
        this.I1 = z16;
        if (z16) {
            return;
        }
        A();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void setScaleType(k1 k1Var) {
        super.setScaleType(k1Var);
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void start() {
        if (this.C > 0 && !this.J1) {
            m2.j(this.f179440e, "start from onError and not local video", null);
            h hVar = this.P1;
            if (hVar != null) {
                e24.o oVarB = k0.f377867a.b(hVar);
                if (oVarB.y0()) {
                    m2.j(this.f179440e, "start from onError and download finish now", null);
                    String field_filePath = oVarB.field_filePath;
                    o.f(field_filePath, "field_filePath");
                    m0(field_filePath);
                    return;
                }
            }
        }
        String filepath = this.f67521l1;
        o.f(filepath, "filepath");
        o0(filepath);
        super.start();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void stop() {
        try {
            if (this.J1) {
                n0();
                this.f179449q.stop();
                i0();
            } else {
                super.stop();
            }
            ImageView imageView = this.O1;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
        } catch (Exception e16) {
            m2.n(this.f179440e, e16, "stop error", new Object[0]);
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public w3 y(Context context) {
        StoryVideoPlayTextureView storyVideoPlayTextureView = new StoryVideoPlayTextureView(context);
        storyVideoPlayTextureView.setOpenWithNoneSurface(true);
        storyVideoPlayTextureView.setNeedResetExtractor(k0());
        storyVideoPlayTextureView.setIsOnlineVideoType(true);
        return storyVideoPlayTextureView;
    }
}
