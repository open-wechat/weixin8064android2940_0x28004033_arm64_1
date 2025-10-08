package ek2;

import android.content.Context;
import android.util.Size;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;
import oe2.p4;
import qb2.wd;

/* loaded from: classes3.dex */
public final class a0 {

    /* renamed from: a */
    public final FinderLiveThumbPlayerProxy f221889a;

    /* renamed from: b */
    public wd f221890b;

    /* renamed from: c */
    public final di5.p f221891c;

    public a0(Context context, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = new FinderLiveThumbPlayerProxy(context);
        this.f221889a = finderLiveThumbPlayerProxy;
        finderLiveThumbPlayerProxy.setFullScreenEnjoy(true);
        finderLiveThumbPlayerProxy.setLoop(false);
        finderLiveThumbPlayerProxy.setMute(false);
        m2.j("FinderLiveReplayerWidget", "init " + hashCode() + " playerView:" + finderLiveThumbPlayerProxy.hashCode(), null);
        this.f221891c = new y(this);
    }

    public final void a(p4 data, String key, boolean z16, FeedData feedData) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(feedData, "feedData");
        StringBuilder sb6 = new StringBuilder("bindMediaInfo ");
        sb6.append(hashCode());
        sb6.append(" key:");
        sb6.append(key);
        sb6.append(", playerView:");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f221889a;
        sb6.append(finderLiveThumbPlayerProxy.hashCode());
        sb6.append(",newContainer:");
        sb6.append(data.f319079e.getString(9));
        m2.j("FinderLiveReplayerWidget", sb6.toString(), null);
        finderLiveThumbPlayerProxy.setDecryptionKey(key);
        finderLiveThumbPlayerProxy.v(data, z16, feedData);
    }

    public final void b(ViewGroup newContainer, Integer num, Size mediaSize, k1 scaleType, boolean z16) {
        kotlin.jvm.internal.o.g(newContainer, "newContainer");
        kotlin.jvm.internal.o.g(mediaSize, "mediaSize");
        kotlin.jvm.internal.o.g(scaleType, "scaleType");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f221889a;
        boolean zIsPlaying = finderLiveThumbPlayerProxy.isPlaying();
        m2.j("FinderLiveReplayerWidget", "moveToNewContainer " + hashCode() + " playerView:" + finderLiveThumbPlayerProxy.hashCode() + ",newContainer:" + newContainer.hashCode() + ",isPlaying:" + zIsPlaying + ",index:" + num + ",scaleType:" + scaleType, null);
        finderLiveThumbPlayerProxy.D = true;
        finderLiveThumbPlayerProxy.animate().cancel();
        finderLiveThumbPlayerProxy.animate().setListener(null);
        k4.f304092a.Q2(finderLiveThumbPlayerProxy);
        if (z16) {
            finderLiveThumbPlayerProxy.setClipToOutline(true);
            finderLiveThumbPlayerProxy.setOutlineProvider(new qi0.p(is4.a.b(a3.f181960a, 8)));
        } else {
            finderLiveThumbPlayerProxy.setClipToOutline(false);
        }
        if (newContainer.indexOfChild(finderLiveThumbPlayerProxy) == -1) {
            if (num != null) {
                newContainer.addView(finderLiveThumbPlayerProxy, num.intValue(), new ViewGroup.LayoutParams(-1, -1));
            } else {
                newContainer.addView(finderLiveThumbPlayerProxy, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        newContainer.post(new z(this, newContainer, mediaSize, scaleType, zIsPlaying));
    }

    public final void c(ViewGroup newContainer, Size mediaSize, k1 scaleType, boolean z16) {
        kotlin.jvm.internal.o.g(newContainer, "newContainer");
        kotlin.jvm.internal.o.g(mediaSize, "mediaSize");
        kotlin.jvm.internal.o.g(scaleType, "scaleType");
        b(newContainer, 0, mediaSize, scaleType, z16);
    }

    public final void d() {
        StringBuilder sb6 = new StringBuilder("pauseVideo ");
        sb6.append(hashCode());
        sb6.append(" playerView:");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f221889a;
        sb6.append(finderLiveThumbPlayerProxy.hashCode());
        m2.j("FinderLiveReplayerWidget", sb6.toString(), null);
        finderLiveThumbPlayerProxy.pause();
    }

    public final void e(Integer num) {
        StringBuilder sb6 = new StringBuilder("playVideo ");
        sb6.append(hashCode());
        sb6.append(" playerView:");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f221889a;
        sb6.append(finderLiveThumbPlayerProxy.hashCode());
        sb6.append(",offset:");
        sb6.append(num);
        m2.j("FinderLiveReplayerWidget", sb6.toString(), null);
        finderLiveThumbPlayerProxy.setMute(false);
        finderLiveThumbPlayerProxy.setVideoViewFocused(true);
        finderLiveThumbPlayerProxy.H(num);
    }

    public final void f() {
        StringBuilder sb6 = new StringBuilder("release ");
        sb6.append(hashCode());
        sb6.append(" playerView:");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f221889a;
        sb6.append(finderLiveThumbPlayerProxy.hashCode());
        m2.j("FinderLiveReplayerWidget", sb6.toString(), null);
        finderLiveThumbPlayerProxy.c();
        finderLiveThumbPlayerProxy.b();
    }

    public final void g() {
        StringBuilder sb6 = new StringBuilder("setFillScaleType ");
        sb6.append(hashCode());
        sb6.append(" playerView:");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f221889a;
        sb6.append(finderLiveThumbPlayerProxy.hashCode());
        m2.j("FinderLiveReplayerWidget", sb6.toString(), null);
        finderLiveThumbPlayerProxy.setScaleType(k1.COVER);
    }

    public final void h() {
        StringBuilder sb6 = new StringBuilder("setFitScaleType ");
        sb6.append(hashCode());
        sb6.append(" playerView:");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f221889a;
        sb6.append(finderLiveThumbPlayerProxy.hashCode());
        m2.j("FinderLiveReplayerWidget", sb6.toString(), null);
        finderLiveThumbPlayerProxy.setScaleType(k1.CONTAIN);
    }

    public final void i() {
        StringBuilder sb6 = new StringBuilder("stopVideo ");
        sb6.append(hashCode());
        sb6.append(" playerView:");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f221889a;
        sb6.append(finderLiveThumbPlayerProxy.hashCode());
        m2.j("FinderLiveReplayerWidget", sb6.toString(), null);
        finderLiveThumbPlayerProxy.stop();
    }
}
