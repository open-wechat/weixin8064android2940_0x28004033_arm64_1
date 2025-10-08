package jv4;

import com.tencent.mm.timelineedit.TimelineEditor;

/* loaded from: classes13.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditor f284365d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kv4.f f284366e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(TimelineEditor timelineEditor, kv4.f fVar) {
        super(0);
        this.f284365d = timelineEditor;
        this.f284366e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        TimelineEditor timelineEditor = this.f284365d;
        return timelineEditor.nRemoveTrack(timelineEditor.f184835a, this.f284366e.b());
    }
}
