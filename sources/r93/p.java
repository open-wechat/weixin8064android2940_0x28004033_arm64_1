package r93;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.List;

/* loaded from: classes9.dex */
public final class p implements c93.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f343610a;

    public p(e0 e0Var) {
        this.f343610a = e0Var;
    }

    @Override // c93.b
    public final void a(List list) {
        e0.J3(this.f343610a, list, true, false, false);
        this.f343610a.getClass();
        m2.j("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "initBallInfo", null);
        this.f343610a.getClass();
        m2.j("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "transDataFilePath", null);
        boolean z16 = r4.H("multitask_tips_config").getBoolean("multitask_first_trans_img_path", true);
        m2.j("MicroMsg.MultiTaskTipsHelper", "needMultiTaskTransImgFile, needTrans: " + z16, null);
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).p(new d0(list));
        }
    }
}
