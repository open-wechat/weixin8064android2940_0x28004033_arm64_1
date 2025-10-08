package uz3;

import android.content.Context;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import uh5.a;

/* loaded from: classes2.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f377133d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f377134e;

    /* renamed from: f */
    public final /* synthetic */ long f377135f;

    /* renamed from: g */
    public final /* synthetic */ String f377136g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ImageView imageView, long j16, String str, Continuation continuation) {
        super(2, continuation);
        this.f377134e = imageView;
        this.f377135f = j16;
        this.f377136g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$bindActivityIcon$1$1");
        j jVar = new j(this.f377134e, this.f377135f, this.f377136g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$bindActivityIcon$1$1");
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$bindActivityIcon$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$bindActivityIcon$1$1");
        Object objInvokeSuspend = ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$bindActivityIcon$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$bindActivityIcon$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$bindActivityIcon$1$1");
        a aVar = a.f373049d;
        int i16 = this.f377133d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.x0 x0Var = (s00.x0) n0.c(s00.x0.class);
            Context context = this.f377134e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long j16 = this.f377135f;
            String str = this.f377136g;
            ImageView imageView = this.f377134e;
            this.f377133d = 1;
            if (((v4) x0Var).Db(context, j16, str, imageView, 3, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$bindActivityIcon$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$bindActivityIcon$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$bindActivityIcon$1$1");
        return f0Var;
    }
}
