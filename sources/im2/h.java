package im2;

import com.tencent.mm.plugin.finder.storage.kd0;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f270969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ld0 f270970e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, ld0 ld0Var) {
        super(1);
        this.f270969d = lVar;
        this.f270970e = ld0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        l lVar = l.f270995d;
        this.f270969d.getClass();
        StringBuilder sb6 = new StringBuilder("onPostCommentContentProgress ");
        ld0 ld0Var = this.f270970e;
        sb6.append(ld0Var.field_localCommentId);
        sb6.append(' ');
        sb6.append(iIntValue);
        m2.j("Finder.FinderActionManager", sb6.toString(), null);
        if (ld0Var.field_state == 3) {
            ld0Var.f119981p1 = iIntValue;
            ((w6) bv4.n0.c(w6.class)).qc().O0(ld0Var.field_feedId, ld0Var.y0(), ld0Var.field_localCommentId, kd0.U, ld0Var);
        }
        return oh5.f0.f319900a;
    }
}
