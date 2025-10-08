package fe2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ld0;

/* loaded from: classes3.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228270d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228271e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228270d = l5Var;
        this.f228271e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228270d;
        td2.c cVar = this.f228271e;
        return new ld0((ViewGroup) l5Var.e(R.id.f41368fp0, cVar), cVar, cVar);
    }
}
