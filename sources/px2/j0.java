package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;

/* loaded from: classes6.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f331730d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(MultiTaskInfo multiTaskInfo) {
        super(0);
        this.f331730d = multiTaskInfo;
    }

    @Override // di5.a
    public Object invoke() {
        HandOff handOffA = qx2.a.f340863a.a(this.f331730d);
        if (handOffA != null) {
            l0.f331752d.ma(handOffA);
        }
        return oh5.f0.f319900a;
    }
}
