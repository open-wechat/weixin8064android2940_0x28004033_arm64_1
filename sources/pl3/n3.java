package pl3;

import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class n3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ r3 f328267d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f328267d = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n3(this.f328267d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n3 n3Var = (n3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ft4.f stateCenter;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ad5 ad5Var = new ad5();
        r3 r3Var = this.f328267d;
        byte[] byteArrayExtra = r3Var.getIntent().getByteArrayExtra("key_config_item_list");
        if (byteArrayExtra != null) {
            ad5Var.parseFrom(byteArrayExtra);
        }
        r3Var.I3(ad5Var);
        BaseMvvmActivity baseMvvmActivityC3 = r3Var.C3();
        if (baseMvvmActivityC3 != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter.v(new ol3.d(r3Var.f328300e));
        }
        return oh5.f0.f319900a;
    }
}
