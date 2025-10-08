package t42;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f360803d;

    /* renamed from: e */
    public final /* synthetic */ y42.l0 f360804e;

    /* renamed from: f */
    public final /* synthetic */ b52.h f360805f;

    /* renamed from: g */
    public final /* synthetic */ e6 f360806g;

    /* renamed from: h */
    public final /* synthetic */ String f360807h;

    /* renamed from: i */
    public final /* synthetic */ FinderJumpInfo f360808i;

    /* renamed from: m */
    public final /* synthetic */ View f360809m;

    /* renamed from: n */
    public final /* synthetic */ a7 f360810n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(y42.l0 l0Var, b52.h hVar, e6 e6Var, String str, FinderJumpInfo finderJumpInfo, View view, a7 a7Var, Continuation continuation) {
        super(2, continuation);
        this.f360804e = l0Var;
        this.f360805f = hVar;
        this.f360806g = e6Var;
        this.f360807h = str;
        this.f360808i = finderJumpInfo;
        this.f360809m = view;
        this.f360810n = a7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b6(this.f360804e, this.f360805f, this.f360806g, this.f360807h, this.f360808i, this.f360809m, this.f360810n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f360803d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y42.l0 l0Var = this.f360804e;
            y42.k0 k0Var = l0Var.f429618h;
            boolean z16 = false;
            if (k0Var != null && !k0Var.a()) {
                z16 = true;
            }
            if (!z16 && !this.f360805f.l(l0Var)) {
                StringBuilder sb6 = new StringBuilder("cache.iconUrl=");
                y42.k0 k0Var2 = l0Var.f429618h;
                sb6.append(k0Var2 != null ? k0Var2.f429595c : null);
                sb6.append(" cache.title=");
                y42.k0 k0Var3 = l0Var.f429618h;
                sb6.append((Object) (k0Var3 != null ? k0Var3.f429593a : null));
                sb6.append("cache.desc=");
                y42.k0 k0Var4 = l0Var.f429618h;
                sb6.append((Object) (k0Var4 != null ? k0Var4.f429594b : null));
                sb6.append(" info.wording=");
                sb6.append(this.f360808i.getWording());
                this.f360806g.a("onChanged", this.f360807h, sb6.toString());
                return f0Var;
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            a6 a6Var = new a6(this.f360805f, this.f360806g, this.f360809m, this.f360804e, this.f360810n, null);
            this.f360803d = 1;
            if (kotlinx.coroutines.l.g(f3Var, a6Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
