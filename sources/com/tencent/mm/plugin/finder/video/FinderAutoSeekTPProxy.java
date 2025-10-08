package com.tencent.mm.plugin.finder.video;

import ah0.v;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import dz0.w6;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pp2.ma;
import to2.e2;
import to2.i2;
import xm2.ha;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u000f\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderAutoSeekTPProxy;", "Lcom/tencent/mm/plugin/finder/video/FinderThumbPlayerProxy;", "", "getStartPlayMs", "V1", "J", "getContinuePlayTimeLimitMs", "()J", "setContinuePlayTimeLimitMs", "(J)V", "continuePlayTimeLimitMs", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public class FinderAutoSeekTPProxy extends FinderThumbPlayerProxy {
    public final i2 U1;

    /* renamed from: V1, reason: from kotlin metadata */
    public long continuePlayTimeLimitMs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderAutoSeekTPProxy(Context context) {
        super(context);
        o.g(context, "context");
        c1 c1VarA = u.f207372a.e(w6.class).a(i2.class);
        o.f(c1VarA, "get(...)");
        this.U1 = (i2) c1VarA;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
    public boolean O(String invokeSource) {
        ma videoViewCallback;
        o.g(invokeSource, "invokeSource");
        boolean zO = super.O(invokeSource);
        if (zO && (videoViewCallback = getVideoViewCallback()) != null) {
            ha mediaSource = getMediaSource();
            videoViewCallback.i2("", mediaSource != null ? mediaSource.f424937c : null);
        }
        return zO;
    }

    public final long getContinuePlayTimeLimitMs() {
        return this.continuePlayTimeLimitMs;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, xm2.o9
    public /* bridge */ /* synthetic */ ImageView getCoverImage() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
    public long getStartPlayMs() {
        FeedData feedData;
        ha f122832n = getF118002p();
        if (f122832n != null && (feedData = f122832n.f424940f) != null) {
            long feedId = feedData.getFeedId();
            e2 e2VarF3 = this.U1.F3(feedId, false);
            if (e2VarF3 != null) {
                boolean z16 = this.continuePlayTimeLimitMs <= 0 || System.currentTimeMillis() - e2VarF3.f366206f < this.continuePlayTimeLimitMs;
                m2.j(getFTPPTag(), "getStartPlayMs: enableContinuePlay=" + z16 + ", playTimeMs=" + e2VarF3.f366204d + ", feedId=" + v.t(feedId) + ", continuePlayTimeLimitMs=" + this.continuePlayTimeLimitMs, null);
                if (z16) {
                    return e2VarF3.f366204d;
                }
            }
        }
        return 0L;
    }

    public void j0(String source) {
        FeedData feedData;
        o.g(source, "source");
        ha f122832n = getF118002p();
        if (f122832n == null || (feedData = f122832n.f424940f) == null) {
            return;
        }
        long feedId = feedData.getFeedId();
        long currentPlayMs = getCurrentPlayMs();
        long videoDurationMs = getVideoDurationMs();
        int i16 = (int) ((currentPlayMs / videoDurationMs) * 500);
        m2.j(getFTPPTag(), "storeVideoProgress: source=" + source + ", progress=" + i16 + ", currentPlayMs=" + currentPlayMs + ", videoDurationMs=" + videoDurationMs, null);
        if (currentPlayMs < 0 || videoDurationMs <= 0) {
            return;
        }
        this.U1.L3(feedId, 0, i16, currentPlayMs, 1.0f, (96 & 32) != 0 ? 1 : 0, (96 & 64) != 0 ? false : false);
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public boolean pause() {
        boolean zPause = super.pause();
        if (zPause) {
            j0("pause");
        }
        return zPause;
    }

    public final void setContinuePlayTimeLimitMs(long j16) {
        this.continuePlayTimeLimitMs = j16;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public void stop() {
        if (T()) {
            j0("stop");
        }
        super.stop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderAutoSeekTPProxy(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        c1 c1VarA = u.f207372a.e(w6.class).a(i2.class);
        o.f(c1VarA, "get(...)");
        this.U1 = (i2) c1VarA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderAutoSeekTPProxy(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        c1 c1VarA = u.f207372a.e(w6.class).a(i2.class);
        o.f(c1VarA, "get(...)");
        this.U1 = (i2) c1VarA;
    }
}
