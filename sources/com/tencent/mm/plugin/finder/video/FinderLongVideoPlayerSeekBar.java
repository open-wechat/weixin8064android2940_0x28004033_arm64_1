package com.tencent.mm.plugin.finder.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;
import di5.a;
import di5.l;
import kotlin.Metadata;
import md2.j4;
import oh5.g;
import oh5.h;
import xm2.a4;
import xm2.x3;
import xm2.z3;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\u000fB\u001d\b\u0016\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\b\u00102\u001a\u0004\u0018\u000101\u00a2\u0006\u0004\b3\u00104B%\b\u0016\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\b\u00102\u001a\u0004\u0018\u000101\u0012\u0006\u00105\u001a\u00020\u0002\u00a2\u0006\u0004\b3\u00106J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u001c\u0010\u000e\u001a\u00020\u00062\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR0\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\u00a8\u00067"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderLongVideoPlayerSeekBar;", "Lcom/tencent/mm/pluginsdk/ui/tools/RedesignVideoPlayerSeekBar;", "", "getLayoutId", "", "isPlay", "Loh5/f0;", "setIsPlay", "playTime", "setPlayTimeText", "_len", "setVideoTotalTime", "Lkotlin/Function1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setVideoLongPressStateChangeListener", "Lxm2/x3;", "H", "Lxm2/x3;", "getPlayStatusListener", "()Lxm2/x3;", "setPlayStatusListener", "(Lxm2/x3;)V", "playStatusListener", "Lkotlin/Function0;", "I", "Ldi5/a;", "getOnSeekStart", "()Ldi5/a;", "setOnSeekStart", "(Ldi5/a;)V", "onSeekStart", "J", "getOnSeekEnd", "setOnSeekEnd", "onSeekEnd", "K", "Ldi5/l;", "getOnCustomLoadingStatusChange", "()Ldi5/l;", "setOnCustomLoadingStatusChange", "(Ldi5/l;)V", "onCustomLoadingStatusChange", ExifInterface.LATITUDE_SOUTH, "Loh5/g;", "getTouchSlop", "()I", "touchSlop", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderLongVideoPlayerSeekBar extends RedesignVideoPlayerSeekBar {

    /* renamed from: H, reason: from kotlin metadata */
    public x3 playStatusListener;

    /* renamed from: I, reason: from kotlin metadata */
    public a onSeekStart;

    /* renamed from: J, reason: collision with root package name and from kotlin metadata */
    public a onSeekEnd;

    /* renamed from: K, reason: from kotlin metadata */
    public l onCustomLoadingStatusChange;
    public l L;
    public GestureDetector M;
    public boolean N;
    public int P;
    public int Q;
    public boolean R;

    /* renamed from: S, reason: from kotlin metadata */
    public final g touchSlop;
    public int T;
    public int U;

    public FinderLongVideoPlayerSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.touchSlop = h.a(new a4(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getTouchSlop() {
        return ((Number) this.touchSlop.getValue()).intValue();
    }

    public void A(long j16) {
        x3 x3Var = this.playStatusListener;
        if (x3Var != null) {
            x3Var.c(j16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getLayoutId() {
        return R.layout.f45156ba1;
    }

    public final l getOnCustomLoadingStatusChange() {
        return this.onCustomLoadingStatusChange;
    }

    public final a getOnSeekEnd() {
        return this.onSeekEnd;
    }

    public final a getOnSeekStart() {
        return this.onSeekStart;
    }

    public final x3 getPlayStatusListener() {
        return this.playStatusListener;
    }

    public void onVideoEnded() {
        setIsPlay(false);
        x3 x3Var = this.playStatusListener;
        if (x3Var != null) {
            x3Var.onVideoEnded();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d
    public void setIsPlay(boolean z16) {
        if (this.f181004z == z16) {
            return;
        }
        super.setIsPlay(z16);
        x3 x3Var = this.playStatusListener;
        if (x3Var != null) {
            x3Var.e(z16);
        }
    }

    public final void setOnCustomLoadingStatusChange(l lVar) {
        this.onCustomLoadingStatusChange = lVar;
    }

    public final void setOnSeekEnd(a aVar) {
        this.onSeekEnd = aVar;
    }

    public final void setOnSeekStart(a aVar) {
        this.onSeekStart = aVar;
    }

    public final void setPlayStatusListener(x3 x3Var) {
        this.playStatusListener = x3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar
    public void setPlayTimeText(int i16) {
        this.f152725m.setText(j4.f304079a.l(i16));
    }

    public final void setVideoLongPressStateChangeListener(l lVar) {
        if (this.M == null) {
            this.M = new GestureDetector(getContext(), new z3(this));
        }
        this.L = lVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d, com.tencent.mm.pluginsdk.ui.f1
    public void setVideoTotalTime(int i16) {
        this.f152727o = i16;
        this.f152728p = 0;
        this.f152726n.setText(j4.f304079a.l(i16));
        o();
    }

    public FinderLongVideoPlayerSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.touchSlop = h.a(new a4(this));
    }
}
