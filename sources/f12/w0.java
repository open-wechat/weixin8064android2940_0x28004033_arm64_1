package f12;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.f5;
import wq4.ko1;
import wq4.yl1;

/* loaded from: classes.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f225618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f225619e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(m82.h hVar, Continuation continuation, Context context) {
        super(2, continuation);
        this.f225618d = hVar;
        this.f225619e = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f225618d, continuation, this.f225619e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w0 w0Var = (w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.protobuf.g byteString;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        yl1 yl1Var = (yl1) ((m82.i) this.f225618d).f303345b;
        FinderJumpInfo finderJumpInfo = null;
        com.tencent.mm.sdk.platformtools.m2.j("requestWxGiftInfoAndJump", "getJumpInfo succ", null);
        FinderJumpInfo finderJumpInfo2 = new FinderJumpInfo();
        ko1 ko1Var = (ko1) yl1Var.getCustom(2);
        byte[] bArrG = (ko1Var == null || (byteString = ko1Var.getByteString(10)) == null) ? null : byteString.g();
        if (bArrG != null) {
            try {
                finderJumpInfo2.parseFrom(bArrG);
                finderJumpInfo = finderJumpInfo2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (finderJumpInfo != null) {
            Context context = (Activity) com.tencent.mm.app.x.k().get();
            if (context == null) {
                context = this.f225619e;
            }
            Context context2 = context;
            ((f5) bv4.n0.c(f5.class)).getClass();
            kotlin.jvm.internal.o.g(context2, "context");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context2, l0Var, 0, null, 8, null);
        }
        return oh5.f0.f319900a;
    }
}
