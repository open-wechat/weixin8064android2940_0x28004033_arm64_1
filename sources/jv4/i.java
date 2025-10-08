package jv4;

import com.tencent.mm.timelineedit.TimelineEditor;

/* loaded from: classes13.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditor f284362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f284363e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(TimelineEditor timelineEditor, long j16) {
        super(0);
        this.f284362d = timelineEditor;
        this.f284363e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        TimelineEditor timelineEditor = this.f284362d;
        return timelineEditor.nGetSingleFullRangeComposition(timelineEditor.f184835a, this.f284363e);
    }
}
