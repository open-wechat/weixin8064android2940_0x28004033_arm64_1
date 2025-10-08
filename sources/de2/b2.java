package de2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ri;
import com.tencent.mm.plugin.finder.live.plugin.rk;

/* loaded from: classes3.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.a f210334e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(k4 k4Var, td2.a aVar) {
        super(0);
        this.f210333d = k4Var;
        this.f210334e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        k4 k4Var = this.f210333d;
        td2.a aVar = this.f210334e;
        return new rk((ViewGroup) k4.j(k4Var, R.id.f1i, aVar), aVar, ri.f108112e);
    }
}
