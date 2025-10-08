package qb2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f335112d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f335113e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(kotlin.jvm.internal.f0 f0Var, Context context) {
        super(0);
        this.f335112d = f0Var;
        this.f335113e = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f335113e;
        s65.a1.f(new w7(context));
        this.f335112d.f292775d = 3;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "checkAppBrand:" + context.getResources().getString(R.string.f47413db0), null);
        return oh5.f0.f319900a;
    }
}
