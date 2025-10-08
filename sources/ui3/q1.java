package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;

/* loaded from: classes13.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordPluginLayout f373177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(RecordPluginLayout recordPluginLayout) {
        super(2);
        this.f373177d = recordPluginLayout;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String tag = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(tag, "tag");
        dn0.j recordController = this.f373177d.getRecordController();
        if (recordController != null) {
            recordController.f215043b.l(tag, iIntValue);
        }
        return oh5.f0.f319900a;
    }
}
