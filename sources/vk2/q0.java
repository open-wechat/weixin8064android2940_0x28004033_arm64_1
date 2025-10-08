package vk2;

import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oe2.z3;
import wq4.in1;

/* loaded from: classes.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f383874d;

    /* renamed from: e, reason: collision with root package name */
    public Object f383875e;

    /* renamed from: f, reason: collision with root package name */
    public int f383876f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f383877g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f383878h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, Continuation continuation) {
        super(2, continuation);
        this.f383877g = h0Var;
        this.f383878h = h0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f383877g, this.f383878h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        kotlin.jvm.internal.h0 h0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f383876f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.h0 h0Var2 = this.f383877g;
            if (h0Var2.f292782d != null) {
                StringBuilder sb6 = new StringBuilder("FinderLiveGetProductPromoteReplayWidgetResponse has_replay:");
                in1 in1Var = (in1) h0Var2.f292782d;
                sb6.append(in1Var != null ? Boolean.valueOf(in1Var.getBoolean(0)) : null);
                sb6.append(", video_url:");
                in1 in1Var2 = (in1) h0Var2.f292782d;
                sb6.append(in1Var2 != null ? in1Var2.getString(1) : null);
                sb6.append(", video_img_url:");
                in1 in1Var3 = (in1) h0Var2.f292782d;
                sb6.append(in1Var3 != null ? in1Var3.getString(2) : null);
                m2.j("Finder.LiveShoppingListAdapter", sb6.toString(), null);
                in1 in1Var4 = (in1) h0Var2.f292782d;
                if (in1Var4 != null && in1Var4.getBoolean(0)) {
                    in1 in1Var5 = (in1) h0Var2.f292782d;
                    String string2 = in1Var5 != null ? in1Var5.getString(2) : null;
                    if (!(string2 == null || string2.length() == 0)) {
                        in1 in1Var6 = (in1) h0Var2.f292782d;
                        if (in1Var6 == null || (string = in1Var6.getString(2)) == null) {
                            string = "";
                        }
                        this.f383874d = string;
                        kotlin.jvm.internal.h0 h0Var3 = this.f383878h;
                        this.f383875e = h0Var3;
                        this.f383876f = 1;
                        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
                        rVar.j();
                        us4.n nVar = new us4.n(rVar);
                        oe2.p1 p1Var = oe2.p1.f319052a;
                        gj0.c cVarB = p1Var.e().b(new z3(string, f40.f119621e), p1Var.h(oe2.o1.f319037s));
                        p0 p0Var = new p0(nVar);
                        cVarB.getClass();
                        cVarB.f247285d = p0Var;
                        cVarB.f();
                        obj = rVar.i();
                        if (obj == aVar) {
                            return aVar;
                        }
                        h0Var = h0Var3;
                    }
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        h0Var = (kotlin.jvm.internal.h0) this.f383875e;
        ResultKt.throwOnFailure(obj);
        h0Var.f292782d = obj;
        return oh5.f0.f319900a;
    }
}
