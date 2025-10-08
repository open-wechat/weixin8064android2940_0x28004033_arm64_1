package qb2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class r7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f334867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f334868e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(kotlin.jvm.internal.f0 f0Var, Context context) {
        super(0);
        this.f334867d = f0Var;
        this.f334868e = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f334868e;
        s65.a1.f(new q7(context));
        this.f334867d.f292775d = 3;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", String.valueOf(context.getResources().getString(R.string.dax)), null);
        return oh5.f0.f319900a;
    }
}
