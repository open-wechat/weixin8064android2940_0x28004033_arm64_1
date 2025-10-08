package pl3;

import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ad5;

/* loaded from: classes.dex */
public final class t2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v2 f328312d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(v2 v2Var, Continuation continuation) {
        super(2, continuation);
        this.f328312d = v2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t2(this.f328312d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t2 t2Var = (t2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ft4.f stateCenter;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ad5 ad5Var = new ad5();
        v2 v2Var = this.f328312d;
        byte[] byteArrayExtra = v2Var.getIntent().getByteArrayExtra("key_config_item");
        if (byteArrayExtra != null) {
            ad5Var.parseFrom(byteArrayExtra);
        }
        BaseMvvmActivity baseMvvmActivityC3 = v2Var.C3();
        if (baseMvvmActivityC3 != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter.v(new ol3.a(ad5Var));
        }
        return oh5.f0.f319900a;
    }
}
