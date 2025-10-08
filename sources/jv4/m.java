package jv4;

import com.tencent.mm.timelineedit.TimelineEditor;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditor f284368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f284369e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(TimelineEditor timelineEditor, boolean z16) {
        super(0);
        this.f284368d = timelineEditor;
        this.f284369e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        TimelineEditor timelineEditor = this.f284368d;
        return timelineEditor.nRestore(timelineEditor.f184835a, this.f284369e);
    }
}
