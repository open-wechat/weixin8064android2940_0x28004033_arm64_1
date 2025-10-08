package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.mj_template.sns.compose.widget.l5;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f321913d;

    /* renamed from: e */
    public Object f321914e;

    /* renamed from: f */
    public int f321915f;

    /* renamed from: g */
    public /* synthetic */ Object f321916g;

    /* renamed from: h */
    public final /* synthetic */ k0 f321917h;

    /* renamed from: i */
    public final /* synthetic */ String f321918i;

    /* renamed from: m */
    public final /* synthetic */ di5.l f321919m;

    /* renamed from: n */
    public final /* synthetic */ MaasSdkUIC f321920n;

    /* renamed from: o */
    public final /* synthetic */ l5 f321921o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, String str, di5.l lVar, MaasSdkUIC maasSdkUIC, l5 l5Var, Continuation continuation) {
        super(2, continuation);
        this.f321917h = k0Var;
        this.f321918i = str;
        this.f321919m = lVar;
        this.f321920n = maasSdkUIC;
        this.f321921o = l5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j0 j0Var = new j0(this.f321917h, this.f321918i, this.f321919m, this.f321920n, this.f321921o, continuation);
        j0Var.f321916g = obj;
        return j0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00d2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: os0.j0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
