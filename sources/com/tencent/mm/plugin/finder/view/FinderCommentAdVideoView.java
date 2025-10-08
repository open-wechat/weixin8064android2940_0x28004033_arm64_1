package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010X\u001a\u00020W\u0012\b\u0010Z\u001a\u0004\u0018\u00010Y\u00a2\u0006\u0004\b[\u0010\\B#\b\u0016\u0012\u0006\u0010X\u001a\u00020W\u0012\b\u0010Z\u001a\u0004\u0018\u00010Y\u0012\u0006\u0010]\u001a\u00020\u0007\u00a2\u0006\u0004\b[\u0010^J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\b\u001a\u00020\u0007R\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R6\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010#\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'R6\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010\u001b\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001fR6\u00104\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u0010\u001b\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u0010\u001fR*\u00108\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u0010#\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R*\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b9\u0010#\u001a\u0004\b:\u0010%\"\u0004\b;\u0010'R*\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b=\u0010#\u001a\u0004\b>\u0010%\"\u0004\b?\u0010'R\"\u0010D\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bA\u0010\u0013\u001a\u0004\bB\u0010\u0015\"\u0004\bC\u0010\u0017R\"\u0010H\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bE\u0010\u0013\u001a\u0004\bF\u0010\u0015\"\u0004\bG\u0010\u0017R\"\u0010K\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010V\u001a\u00020O8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010U\u00a8\u0006_"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderCommentAdVideoView;", "Lcom/tencent/mm/plugin/mmplayer/player/view/MMVideoFrameLayout;", "Lj63/q;", "", "mute", "Loh5/f0;", "setMute", "", "getPlayerState", "Lfn2/c;", "t", "Lfn2/c;", "getMediaReporter", "()Lfn2/c;", "setMediaReporter", "(Lfn2/c;)V", "mediaReporter", "", "u", "J", "getAid", "()J", "setAid", "(J)V", "aid", "Lkotlin/Function2;", BaseSwitches.V, "Ldi5/p;", "getOnVideoSizeChange", "()Ldi5/p;", "setOnVideoSizeChange", "(Ldi5/p;)V", "onVideoSizeChange", "Lkotlin/Function0;", "w", "Ldi5/a;", "getOnFirstFrameRendered", "()Ldi5/a;", "setOnFirstFrameRendered", "(Ldi5/a;)V", "onFirstFrameRendered", "x", "getOnVideoReplay", "setOnVideoReplay", "onVideoReplay", "y", "getOnProgressChange", "setOnProgressChange", "onProgressChange", "z", "getOnStateChange", "setOnStateChange", "onStateChange", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getOnVideoComplete", "setOnVideoComplete", "onVideoComplete", "B", "getOnVideoError", "setOnVideoError", "onVideoError", "C", "getOnVideoBufferingStart", "setOnVideoBufferingStart", "onVideoBufferingStart", "D", "getCurStartPlayTime", "setCurStartPlayTime", "curStartPlayTime", ExifInterface.LONGITUDE_EAST, "getVideoTotalTime", "setVideoTotalTime", "videoTotalTime", "F", "Z", "isAttached", "()Z", "setAttached", "(Z)V", "", "G", "Ljava/lang/String;", "getMediaId", "()Ljava/lang/String;", "setMediaId", "(Ljava/lang/String;)V", "mediaId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderCommentAdVideoView extends MMVideoFrameLayout<j63.q> {

    /* renamed from: A, reason: from kotlin metadata */
    public di5.a onVideoComplete;

    /* renamed from: B, reason: from kotlin metadata */
    public di5.a onVideoError;

    /* renamed from: C, reason: from kotlin metadata */
    public di5.a onVideoBufferingStart;

    /* renamed from: D, reason: from kotlin metadata */
    public long curStartPlayTime;

    /* renamed from: E, reason: from kotlin metadata */
    public long videoTotalTime;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean isAttached;

    /* renamed from: G, reason: from kotlin metadata */
    public String mediaId;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public fn2.c mediaReporter;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public long aid;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public di5.p onVideoSizeChange;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public di5.a onFirstFrameRendered;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public di5.a onVideoReplay;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public di5.p onProgressChange;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public di5.p onStateChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCommentAdVideoView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaId = "";
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void c() {
        getMediaReporter().d(this.aid);
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void d(String str) {
        di5.a aVar = this.onVideoBufferingStart;
        if (aVar != null) {
            aVar.invoke();
        }
        fn2.c mediaReporter = getMediaReporter();
        long j16 = this.aid;
        if (j16 == 0) {
            mediaReporter.getClass();
            return;
        }
        fn2.b bVar = (fn2.b) mediaReporter.f231981a.get(Long.valueOf(j16));
        if (bVar != null) {
            bVar.f231976z = nt0.kc.c();
            bVar.f231963m++;
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void e() {
        di5.a aVar = this.onVideoComplete;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void f(int i16, dm.g gVar) {
        getMediaReporter().b(this.aid, i16, gVar);
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void g(int i16, int i17, boolean z16) {
        fn2.c mediaReporter = getMediaReporter();
        long j16 = this.aid;
        long j17 = this.curStartPlayTime;
        if (j16 == 0) {
            mediaReporter.getClass();
            return;
        }
        fn2.b bVar = (fn2.b) mediaReporter.f231981a.get(Long.valueOf(j16));
        if (bVar != null) {
            if (!(bVar.f231971u == 0)) {
                bVar = null;
            }
            if (bVar != null) {
                long jC = nt0.kc.c();
                bVar.f231974x = jC;
                long j18 = jC - j17;
                bVar.f231971u = j18 >= 0 ? j18 : 0L;
            }
        }
    }

    public final long getAid() {
        return this.aid;
    }

    public final long getCurStartPlayTime() {
        return this.curStartPlayTime;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final fn2.c getMediaReporter() {
        fn2.c cVar = this.mediaReporter;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.o.o("mediaReporter");
        throw null;
    }

    public final di5.a getOnFirstFrameRendered() {
        return this.onFirstFrameRendered;
    }

    public final di5.p getOnProgressChange() {
        return this.onProgressChange;
    }

    public final di5.p getOnStateChange() {
        return this.onStateChange;
    }

    public final di5.a getOnVideoBufferingStart() {
        return this.onVideoBufferingStart;
    }

    public final di5.a getOnVideoComplete() {
        return this.onVideoComplete;
    }

    public final di5.a getOnVideoError() {
        return this.onVideoError;
    }

    public final di5.a getOnVideoReplay() {
        return this.onVideoReplay;
    }

    public final di5.p getOnVideoSizeChange() {
        return this.onVideoSizeChange;
    }

    public final int getPlayerState() {
        return getPlayer().getState();
    }

    public final long getVideoTotalTime() {
        return this.videoTotalTime;
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void h(dm.n nVar, dm.g gVar) {
        getMediaReporter().b(this.aid, 0, gVar);
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void i(j63.o mp5, int i16, int i17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        super.i(mp5, i16, i17);
        di5.a aVar = this.onVideoError;
        if (aVar != null) {
            aVar.invoke();
        }
        fn2.c mediaReporter = getMediaReporter();
        long j16 = this.aid;
        if (j16 == 0) {
            mediaReporter.getClass();
            return;
        }
        fn2.b bVar = (fn2.b) mediaReporter.f231981a.get(Long.valueOf(j16));
        if (bVar != null) {
            bVar.f231960j = i17;
            bVar.f231968r = i17;
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void j(String invokeSource, int i16) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        super.j(invokeSource, i16);
        di5.a aVar = this.onFirstFrameRendered;
        if (aVar != null) {
            aVar.invoke();
        }
        fn2.c mediaReporter = getMediaReporter();
        long j16 = this.aid;
        long j17 = this.curStartPlayTime;
        if (j16 == 0) {
            mediaReporter.getClass();
            return;
        }
        fn2.b bVar = (fn2.b) mediaReporter.f231981a.get(Long.valueOf(j16));
        if (bVar != null) {
            if (!(bVar.f231962l == 0)) {
                bVar = null;
            }
            if (bVar != null) {
                long jC = nt0.kc.c();
                long j18 = bVar.f231973w;
                if (j18 > 0) {
                    long j19 = jC - j18;
                    bVar.f231962l = j19;
                    if (bVar.f231959i == -1) {
                        bVar.f231959i = j19;
                    }
                }
                if (bVar.f231972v == 0) {
                    long j26 = bVar.f231974x;
                    bVar.f231972v = j26 > 0 ? jC - j26 : jC - j17;
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void l(j63.o mp5, long j16, long j17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        di5.p pVar = this.onProgressChange;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(j16), Long.valueOf(j17));
        }
        int i16 = j17 != 0 ? (int) ((j16 * 100.0f) / j17) : 0;
        fn2.c mediaReporter = getMediaReporter();
        long j18 = this.aid;
        if (j18 == 0) {
            mediaReporter.getClass();
            return;
        }
        fn2.b bVar = (fn2.b) mediaReporter.f231981a.get(Long.valueOf(j18));
        if (bVar == null || bVar.A >= i16) {
            return;
        }
        bVar.A = i16;
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void m() {
        super.m();
        di5.a aVar = this.onVideoReplay;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void n(int i16, int i17) {
        di5.p pVar = this.onVideoSizeChange;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }

    public final void setAid(long j16) {
        this.aid = j16;
    }

    public final void setAttached(boolean z16) {
        this.isAttached = z16;
    }

    public final void setCurStartPlayTime(long j16) {
        this.curStartPlayTime = j16;
    }

    public final void setMediaId(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.mediaId = str;
    }

    public final void setMediaReporter(fn2.c cVar) {
        kotlin.jvm.internal.o.g(cVar, "<set-?>");
        this.mediaReporter = cVar;
    }

    public final void setMute(boolean z16) {
        getPlayer().setOutputMute(z16);
    }

    public final void setOnFirstFrameRendered(di5.a aVar) {
        this.onFirstFrameRendered = aVar;
    }

    public final void setOnProgressChange(di5.p pVar) {
        this.onProgressChange = pVar;
    }

    public final void setOnStateChange(di5.p pVar) {
        this.onStateChange = pVar;
    }

    public final void setOnVideoBufferingStart(di5.a aVar) {
        this.onVideoBufferingStart = aVar;
    }

    public final void setOnVideoComplete(di5.a aVar) {
        this.onVideoComplete = aVar;
    }

    public final void setOnVideoError(di5.a aVar) {
        this.onVideoError = aVar;
    }

    public final void setOnVideoReplay(di5.a aVar) {
        this.onVideoReplay = aVar;
    }

    public final void setOnVideoSizeChange(di5.p pVar) {
        this.onVideoSizeChange = pVar;
    }

    public final void setVideoTotalTime(long j16) {
        this.videoTotalTime = j16;
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void t() {
        if (this.isAttached) {
            super.t();
        }
        this.onVideoSizeChange = null;
        this.onFirstFrameRendered = null;
        this.onProgressChange = null;
        this.onStateChange = null;
        this.onVideoComplete = null;
        this.onVideoError = null;
        this.onVideoBufferingStart = null;
    }

    public final void u(String url, di5.a onCreateView) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(onCreateView, "onCreateView");
        if (url.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.CommentAdVideoView", "loadVideo return for url:".concat(url), null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentAdVideoView", "loadVideo start play url:".concat(url), null);
        j63.q qVar = new j63.q();
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        String strB = com.tencent.mm.sdk.platformtools.z2.b(url.getBytes());
        kotlin.jvm.internal.o.f(strB, "getMD5String(...)");
        this.mediaId = strB;
        o63.b dVar = new o63.d(this.mediaId, url, o63.d.f316884d.a(this.mediaId, url, kt0.a.f294009a.a("", strB, url)));
        oa0.s sVar = (oa0.s) bv4.n0.c(oa0.s.class);
        String str = this.mediaId;
        qVar.d(dVar, ((na0.z) sVar).fa(qVar, dVar, str, str));
        onCreateView.invoke();
        a(qVar, dVar);
        this.isAttached = true;
        MMVideoFrameLayout.p(this, true, 0, 0, 0, 0, null, 62, null);
    }

    public void v() {
        getMediaReporter().d(this.aid);
        t();
        getPlayer().release();
        this.aid = 0L;
        this.mediaId = "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCommentAdVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaId = "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCommentAdVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaId = "";
    }
}
