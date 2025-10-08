package fe2;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228139e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228138d = l5Var;
        this.f228139e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        MMActivity mMActivity = (MMActivity) this.f228138d.f389182b;
        td2.c cVar = this.f228139e;
        return new d62.h(mMActivity, cVar, cVar);
    }
}
