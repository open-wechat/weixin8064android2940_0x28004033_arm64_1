package jv4;

import com.tencent.mm.timelineedit.TimelineEditor;

/* loaded from: classes13.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditor f284374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kv4.f f284375e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(TimelineEditor timelineEditor, kv4.f fVar) {
        super(0);
        this.f284374d = timelineEditor;
        this.f284375e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        TimelineEditor timelineEditor = this.f284374d;
        return timelineEditor.nUpdateTrack(timelineEditor.f184835a, this.f284375e.b());
    }
}
