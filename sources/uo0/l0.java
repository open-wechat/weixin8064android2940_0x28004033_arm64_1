package uo0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration.DurationModifyTimelineView;

/* loaded from: classes3.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DurationModifyTimelineView f374592d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(DurationModifyTimelineView durationModifyTimelineView) {
        super(0);
        this.f374592d = durationModifyTimelineView;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f374592d.getState() == g0.f374574d);
    }
}
