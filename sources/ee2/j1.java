package ee2;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.b f220640e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(r2 r2Var, td2.b bVar) {
        super(0);
        this.f220639d = r2Var;
        this.f220640e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        r2 r2Var = this.f220639d;
        td2.b bVar = this.f220640e;
        return new n62.h((ViewGroup) r2.f(r2Var, R.id.euu, bVar), bVar);
    }
}
