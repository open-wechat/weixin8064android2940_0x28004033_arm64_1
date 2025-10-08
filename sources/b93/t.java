package b93;

import bv4.n0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.r30;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f13428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r30 f13429e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, r30 r30Var) {
        super(0);
        this.f13428d = vVar;
        this.f13429e = r30Var;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        StringBuilder sb6 = new StringBuilder("auto hideUIC, id:");
        MultiTaskInfo multiTaskInfo = this.f13428d.f13397a;
        sb6.append(multiTaskInfo != null ? multiTaskInfo.field_id : null);
        m2.j("MicroMsg.PageMultiTaskHelper", sb6.toString(), null);
        l0 l0Var = (l0) n0.c(l0.class);
        r30 r30Var = this.f13429e;
        if (r30Var == null || (string = r30Var.getString(3)) == null) {
            string = "";
        }
        ((p1) l0Var).Ba(0, "MultiTaskForSnapshotMinusScreen", 1048576, string);
        return f0.f319900a;
    }
}
