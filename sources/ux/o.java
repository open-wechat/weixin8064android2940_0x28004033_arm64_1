package ux;

import com.tencent.pigeon.ecs.EcsNativeRouterRequest;
import gf5.i6;

/* loaded from: classes12.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EcsNativeRouterRequest f376623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f376624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f376625f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(EcsNativeRouterRequest ecsNativeRouterRequest, p pVar, di5.l lVar) {
        super(1);
        this.f376623d = ecsNativeRouterRequest;
        this.f376624e = pVar;
        this.f376625f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i6 i6Var = (i6) obj;
        int i16 = 1 ^ ((i6Var == null || i6Var.f240893f != 0) ? 0 : 1);
        Long type = this.f376623d.getType();
        tx.a[] aVarArr = tx.a.f367896d;
        if (type != null && type.longValue() == 7) {
            p pVar = this.f376624e;
            long j16 = i16;
            String str = i6Var != null ? i6Var.f240897m[4] ? i6Var.f240894g : "" : null;
            if (str == null) {
                str = "";
            }
            String str2 = i6Var != null ? i6Var.f240897m[5] ? i6Var.f240895h : "" : null;
            pVar.a(j16, str, str2 == null ? "" : str2, this.f376625f);
        }
        return oh5.f0.f319900a;
    }
}
