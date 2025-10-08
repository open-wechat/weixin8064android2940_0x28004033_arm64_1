package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class t80 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f127884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f127885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f127886f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f127887g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t80(ViewGroup viewGroup, int i16, FinderVideoRecycler finderVideoRecycler, di5.l lVar) {
        super(1);
        this.f127884d = viewGroup;
        this.f127885e = i16;
        this.f127886f = finderVideoRecycler;
        this.f127887g = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 videoView = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(videoView, "videoView");
        ViewGroup viewGroup = this.f127884d;
        videoView.setTag(Integer.valueOf(viewGroup.hashCode()));
        View videoView2 = videoView.getVideoView();
        int i16 = this.f127885e;
        if (i16 <= 0) {
            i16 = 0;
        }
        viewGroup.addView(videoView2, i16, new FrameLayout.LayoutParams(-1, -1));
        videoView.setTag(R.id.g4z, Long.valueOf(SystemClock.uptimeMillis()));
        this.f127886f.f125669n.put(Integer.valueOf(viewGroup.hashCode()), null);
        this.f127887g.invoke(videoView);
        return oh5.f0.f319900a;
    }
}
