package qb2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f334174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f334175e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Context context, f0 f0Var) {
        super(0);
        this.f334174d = context;
        this.f334175e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f334174d;
        tw4.u7.h(context, context.getResources().getString(R.string.d5s));
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f334175e.f334325b;
        if (k0Var != null) {
            com.tencent.mm.plugin.finder.live.view.k0.hideLoadingLayer$default(k0Var, false, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
