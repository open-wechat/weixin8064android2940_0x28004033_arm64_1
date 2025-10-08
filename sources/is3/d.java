package is3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.df5;
import wq4.h03;
import wq4.yf5;

/* loaded from: classes.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public Object f272344d;

    /* renamed from: e */
    public Object f272345e;

    /* renamed from: f */
    public int f272346f;

    /* renamed from: g */
    public final /* synthetic */ df5 f272347g;

    /* renamed from: h */
    public final /* synthetic */ int f272348h;

    /* renamed from: i */
    public final /* synthetic */ String f272349i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(df5 df5Var, int i16, String str, Continuation continuation) {
        super(2, continuation);
        this.f272347g = df5Var;
        this.f272348h = i16;
        this.f272349i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1");
        d dVar = new d(this.f272347g, this.f272348h, this.f272349i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1");
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1");
        Object objInvokeSuspend = ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272346f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            df5 df5Var = this.f272347g;
            int i17 = this.f272348h;
            String str = this.f272349i;
            this.f272344d = df5Var;
            this.f272345e = str;
            this.f272346f = 1;
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            b bVar = new b(rVar);
            ot3.l.a(df5Var, i17, str, bVar, (yf5) h03.class.newInstance(), true);
            rVar.l(new c(bVar, i17, df5Var));
            obj = rVar.i();
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1");
        return obj;
    }
}
