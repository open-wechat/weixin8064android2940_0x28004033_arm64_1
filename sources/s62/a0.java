package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.w6;
import wq4.jo1;
import wq4.wc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f352170d;

    /* renamed from: e */
    public int f352171e;

    /* renamed from: f */
    public /* synthetic */ Object f352172f;

    /* renamed from: g */
    public final /* synthetic */ vk5.l f352173g;

    /* renamed from: h */
    public final /* synthetic */ e0 f352174h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(vk5.l lVar, e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f352173g = lVar;
        this.f352174h = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a0 a0Var = new a0(this.f352173g, this.f352174h, continuation);
        a0Var.f352172f = obj;
        return a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        kotlinx.coroutines.x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f352171e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var2 = (kotlinx.coroutines.x0) this.f352172f;
            it = this.f352173g.iterator();
            x0Var = x0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f352170d;
            x0Var = (kotlinx.coroutines.x0) this.f352172f;
            ResultKt.throwOnFailure(obj);
        }
        while (true) {
            if (!it.hasNext()) {
                e0 e0Var = this.f352174h;
                List listW = vk5.d0.w(vk5.d0.n(this.f352173g, new z(e0Var)));
                m2.j(e0Var.f352192c, "#dealWithMsgList after trans to giftShowInfo. size=" + ((ArrayList) listW).size(), null);
                ((ld2.e1) ((zd2.v0) e0Var.f342852a.a(zd2.v0.class)).f444149g).a(listW);
                return oh5.f0.f319900a;
            }
            xa1 xa1Var = (xa1) it.next();
            wc1 wc1Var = new wc1();
            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG == null) {
                wc1Var = null;
            } else {
                try {
                    wc1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            jo1 jo1Var = wc1Var != null ? (jo1) wc1Var.getCustom(3) : null;
            if (jo1Var != null && kotlinx.coroutines.y0.h(x0Var)) {
                w6 w6Var = w6.f335063a;
                this.f352172f = x0Var;
                this.f352170d = it;
                this.f352171e = 1;
                if (w6Var.k(jo1Var, this) == aVar) {
                    return aVar;
                }
            }
        }
    }
}
