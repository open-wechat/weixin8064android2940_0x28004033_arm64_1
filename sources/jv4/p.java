package jv4;

import com.tencent.mm.timelineedit.TimelineEditor;

/* loaded from: classes13.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ TimelineEditor f284373d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(TimelineEditor timelineEditor) {
        super(1);
        this.f284373d = timelineEditor;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        byte[] it = (byte[]) obj;
        kotlin.jvm.internal.o.h(it, "it");
        lv4.i compositionInfo = lv4.i.n(it);
        kotlin.jvm.internal.o.c(compositionInfo, "compositionInfo");
        return kv4.a.d(compositionInfo, this.f284373d);
    }
}
