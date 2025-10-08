package s62;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.viewmodel.l3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import qb2.nc;
import wq4.jo1;
import wq4.lc1;
import wq4.xa1;

/* loaded from: classes.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xa1 f352194d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(xa1 xa1Var, Continuation continuation) {
        super(2, continuation);
        this.f352194d = xa1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f352194d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        f0 f0Var = (f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        f0Var.invokeSuspend(f0Var2);
        return f0Var2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        lc1 lc1Var = new lc1();
        com.tencent.mm.protobuf.g byteString = this.f352194d.getByteString(4);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            lc1Var = null;
        } else {
            try {
                lc1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        jo1 jo1Var = lc1Var != null ? (jo1) lc1Var.getCustom(0) : null;
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            Context context = k0Var.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            new l3(context, jo1Var, null, 4, null).u();
        }
        return oh5.f0.f319900a;
    }
}
