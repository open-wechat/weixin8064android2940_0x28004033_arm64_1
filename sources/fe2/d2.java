package fe2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.pd;

/* loaded from: classes3.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228066e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228065d = l5Var;
        this.f228066e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228065d;
        td2.c cVar = this.f228066e;
        return new pd((ViewGroup) l5Var.e(R.id.fp6, cVar), cVar);
    }
}
