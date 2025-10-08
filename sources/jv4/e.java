package jv4;

import com.tencent.mm.timelineedit.TimelineEditor;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditor f284356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f284357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f284358f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(TimelineEditor timelineEditor, String str, int i16) {
        super(0);
        this.f284356d = timelineEditor;
        this.f284357e = str;
        this.f284358f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        TimelineEditor timelineEditor = this.f284356d;
        return timelineEditor.nCreateTrack(timelineEditor.f184835a, this.f284357e, this.f284358f);
    }
}
