package jv4;

import com.tencent.mm.timelineedit.TimelineEditor;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditor f284371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kv4.b f284372e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(TimelineEditor timelineEditor, kv4.b bVar) {
        super(0);
        this.f284371d = timelineEditor;
        this.f284372e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        TimelineEditor timelineEditor = this.f284371d;
        return timelineEditor.nUpdateConfig(timelineEditor.f184835a, this.f284372e.b());
    }
}
