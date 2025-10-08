package r93;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes9.dex */
public final class c0 implements c93.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f343561a;

    public c0(e0 e0Var) {
        this.f343561a = e0Var;
    }

    @Override // c93.b
    public final void a(List list) {
        m2.j("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "refreshData, info.size: " + list.size(), null);
        ah0.v.V(new b0(list, this.f343561a));
    }
}
