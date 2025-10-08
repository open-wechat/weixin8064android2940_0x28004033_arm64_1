package jv4;

import com.tencent.mm.timelineedit.TimelineEditor;

/* loaded from: classes13.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditor f284350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kv4.f f284351e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(TimelineEditor timelineEditor, kv4.f fVar) {
        super(0);
        this.f284350d = timelineEditor;
        this.f284351e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        TimelineEditor timelineEditor = this.f284350d;
        return timelineEditor.nAddTrack(timelineEditor.f184835a, this.f284351e.b());
    }
}
