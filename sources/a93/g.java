package a93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.dw;

/* loaded from: classes9.dex */
public final class g implements com.tencent.wechat.aff.star.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f1778a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dw f1779b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f1780c;

    public g(q qVar, dw dwVar, MultiTaskInfo multiTaskInfo) {
        this.f1778a = qVar;
        this.f1779b = dwVar;
        this.f1780c = multiTaskInfo;
    }

    @Override // com.tencent.wechat.aff.star.a
    public final void complete(boolean z16) {
        m2.j("MicroMsg.MultiTaskAffFsc", "checkAndMove deleteByIdAndTypeAsync result: " + z16, null);
        MultiTaskInfo multiTaskInfo = this.f1780c;
        dw dwVar = this.f1779b;
        q qVar = this.f1778a;
        if (z16) {
            qVar.getClass();
            com.tencent.wechat.aff.star.d.f202965b.f(dwVar, new k(true, true, multiTaskInfo, qVar));
        } else {
            qVar.getClass();
            com.tencent.wechat.aff.star.d.f202965b.f(dwVar, new k(false, true, multiTaskInfo, qVar));
        }
    }
}
