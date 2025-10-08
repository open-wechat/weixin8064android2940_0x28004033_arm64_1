package uf2;

import android.content.Context;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import dz0.w6;
import kotlin.jvm.internal.o;
import oe2.r;
import pp2.k4;
import wq4.bb2;

/* loaded from: classes2.dex */
public final class g implements h {

    /* renamed from: d */
    public final Context f372629d;

    /* renamed from: e */
    public final bb2 f372630e;

    /* renamed from: f */
    public FinderThumbPlayerProxy f372631f;

    public g(Context context, bb2 musicInfo) {
        o.g(context, "context");
        o.g(musicInfo, "musicInfo");
        this.f372629d = context;
        this.f372630e = musicInfo;
        b();
    }

    @Override // uf2.h
    public long a() {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f372631f;
        if (finderThumbPlayerProxy != null) {
            return finderThumbPlayerProxy.getCurrentPlayMs();
        }
        return 0L;
    }

    public final void b() {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f372631f;
        if (finderThumbPlayerProxy != null) {
            if (!(finderThumbPlayerProxy.currentPlayState == 1 || finderThumbPlayerProxy.currentPlayState == 11)) {
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("init musicId:");
        bb2 bb2Var = this.f372630e;
        sb6.append(bb2Var.getString(0));
        sb6.append(",musicName:");
        sb6.append(bb2Var.getString(2));
        sb6.append(" mediaStreamingUrl:");
        sb6.append(bb2Var.getString(5));
        sb6.append(' ');
        sb6.append(hashCode());
        sb6.append(' ');
        m2.j("FinderMusicTPPlayer", sb6.toString(), null);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        FinderThumbPlayerProxy finderThumbPlayerProxy2 = new FinderThumbPlayerProxy(context);
        finderThumbPlayerProxy2.setOnlyAudio(true);
        finderThumbPlayerProxy2.setLoop(true);
        ((FinderVideoRecycler) u.f207372a.e(w6.class).a(FinderVideoRecycler.class)).C3(finderThumbPlayerProxy2);
        finderThumbPlayerProxy2.setIMMVideoViewCallback(new e());
        this.f372631f = finderThumbPlayerProxy2;
        String string = bb2Var.getString(5);
        if (string == null) {
            string = "";
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy3 = this.f372631f;
        if (finderThumbPlayerProxy3 != null) {
            r rVar = new r(string);
            FeedData feedData = new FeedData();
            String string2 = bb2Var.getString(2);
            feedData.setDescription(string2 != null ? string2 : "");
            finderThumbPlayerProxy3.v(rVar, false, feedData);
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy4 = this.f372631f;
        if (finderThumbPlayerProxy4 != null) {
            finderThumbPlayerProxy4.D();
        }
        StringBuilder sb7 = new StringBuilder("track player: ");
        FinderThumbPlayerProxy finderThumbPlayerProxy5 = this.f372631f;
        sb7.append(finderThumbPlayerProxy5 != null ? Integer.valueOf(finderThumbPlayerProxy5.hashCode()) : null);
        sb7.append(", musicId=");
        sb7.append(bb2Var.getString(0));
        m2.j("FinderMusicTPPlayer", sb7.toString(), null);
    }

    @Override // uf2.h
    public long getDurationMs() {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f372631f;
        if (finderThumbPlayerProxy != null) {
            return finderThumbPlayerProxy.getVideoDurationMs();
        }
        return 0L;
    }

    @Override // uf2.h
    public boolean isPlaying() {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f372631f;
        return finderThumbPlayerProxy != null && finderThumbPlayerProxy.isPlaying();
    }

    @Override // uf2.h
    public void pause() {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f372631f;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.setVideoViewFocused(false);
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy2 = this.f372631f;
        if (finderThumbPlayerProxy2 != null) {
            finderThumbPlayerProxy2.pause();
        }
    }

    @Override // uf2.h
    public void play() {
        b();
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f372631f;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.setVideoViewFocused(true);
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy2 = this.f372631f;
        if (finderThumbPlayerProxy2 != null) {
            k4.o(finderThumbPlayerProxy2, null, 1, null);
        }
    }

    @Override // uf2.h
    public void release() {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f372631f;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.c();
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy2 = this.f372631f;
        if (finderThumbPlayerProxy2 != null) {
            finderThumbPlayerProxy2.b();
        }
        ((FinderVideoRecycler) u.f207372a.e(w6.class).a(FinderVideoRecycler.class)).B3(new f(this));
        this.f372631f = null;
    }

    @Override // uf2.h
    public void seekTo(long j16) {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f372631f;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.b0(j16, true, 3);
        }
    }

    @Override // uf2.h
    public void setMute(boolean z16) {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f372631f;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.setMute(z16);
        }
    }

    @Override // uf2.h
    public void stop() {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f372631f;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.setVideoViewFocused(false);
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy2 = this.f372631f;
        if (finderThumbPlayerProxy2 != null) {
            finderThumbPlayerProxy2.stop();
        }
    }
}
