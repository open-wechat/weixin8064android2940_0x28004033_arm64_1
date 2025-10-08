package jv4;

import com.tencent.mm.timelineedit.TimelineEditor;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditor f284360d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(TimelineEditor timelineEditor) {
        super(0);
        this.f284360d = timelineEditor;
    }

    @Override // di5.a
    public Object invoke() {
        TimelineEditor timelineEditor = this.f284360d;
        return timelineEditor.nGetNoTransitionComposition(timelineEditor.f184835a);
    }
}
