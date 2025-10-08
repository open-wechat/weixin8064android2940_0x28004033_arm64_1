package te2;

import android.content.res.Resources;
import com.tencent.pigeon.live_multiplatform.LiveSelectNoticeAction;
import wq4.rv1;

/* loaded from: classes6.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f363974d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(o2 o2Var) {
        super(2);
        this.f363974d = o2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        LiveSelectNoticeAction action = (LiveSelectNoticeAction) obj;
        rv1 rv1Var = (rv1) obj2;
        kotlin.jvm.internal.o.g(action, "action");
        if (action != LiveSelectNoticeAction.NONE) {
            o2 o2Var = this.f363974d;
            f fVar = o2Var.f363997f;
            if (fVar != null) {
                x0 x0Var = (x0) fVar;
                x0Var.f364116q = rv1Var;
                x0Var.f(x0Var.f364110h, true);
            }
            o2Var.s();
        }
        return oh5.f0.f319900a;
    }
}
