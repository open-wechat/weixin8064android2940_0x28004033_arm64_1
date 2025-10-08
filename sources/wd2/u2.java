package wd2;

import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f391116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x3 f391117e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f391118f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(x3 x3Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f391117e = x3Var;
        this.f391118f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u2(this.f391117e, this.f391118f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        Object objB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391116d;
        x3 x3Var = this.f391117e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            new ho2.g(x3Var.getContext());
            ho2.g gVar = new ho2.g(x3Var.getContext());
            String string = x3Var.getContext().getResources().getString(R.string.f47366d55);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = x3Var.getContext().getResources().getString(R.string.d56);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            ho2.a aVar2 = new ho2.a(string, string2, "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/BsB5Jid0M6gtMOz8");
            ArrayList arrayList = new ArrayList();
            String string3 = x3Var.getContext().getResources().getString(R.string.d57);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            arrayList.add(new ho2.a(string3, null, null, 6, null));
            String string4 = x3Var.getContext().getResources().getString(R.string.d58);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            arrayList.add(new ho2.a(string4, null, null, 6, null));
            this.f391116d = 1;
            objB = gVar.b(aVar2, arrayList, this);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = obj;
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zBooleanValue) {
            return f0Var;
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_PRE_SALE_ANCHOR_LICENSE_BOOLEAN_SYNC, Boolean.TRUE);
        x3Var.h4(true);
        x3.c4(x3Var, this.f391118f);
        return f0Var;
    }
}
