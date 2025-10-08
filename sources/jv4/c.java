package jv4;

import com.tencent.mm.timelineedit.TimelineEditor;

/* loaded from: classes13.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditor f284353d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f284354e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(TimelineEditor timelineEditor, String str) {
        super(0);
        this.f284353d = timelineEditor;
        this.f284354e = str;
    }

    @Override // di5.a
    public Object invoke() {
        TimelineEditor timelineEditor = this.f284353d;
        return timelineEditor.nAddWrapDurationAudioTrack(timelineEditor.f184835a, this.f284354e);
    }
}
