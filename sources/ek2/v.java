package ek2;

import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.replay.widget.FinderLiveReplaySeekbar;
import wq4.dz3;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final FinderLiveReplaySeekbar f221936a;

    /* renamed from: b, reason: collision with root package name */
    public final dz3 f221937b;

    /* renamed from: c, reason: collision with root package name */
    public final Drawable f221938c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveReplaySeekbar f221939d;

    public v(FinderLiveReplaySeekbar finderLiveReplaySeekbar, FinderLiveReplaySeekbar seekbar, dz3 wonderfulFragment) {
        kotlin.jvm.internal.o.g(seekbar, "seekbar");
        kotlin.jvm.internal.o.g(wonderfulFragment, "wonderfulFragment");
        this.f221939d = finderLiveReplaySeekbar;
        this.f221936a = seekbar;
        this.f221937b = wonderfulFragment;
        Drawable drawable = finderLiveReplaySeekbar.getContext().getDrawable(seekbar.getContext().getResources().getConfiguration().orientation == 2 ? R.drawable.axd : R.drawable.axe);
        kotlin.jvm.internal.o.d(drawable);
        this.f221938c = drawable;
    }
}
