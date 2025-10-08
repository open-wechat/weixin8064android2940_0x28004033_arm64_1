package d32;

import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.j1;
import j42.a1;

/* loaded from: classes2.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f207759d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(1);
        this.f207759d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        RecyclerView recyclerView;
        Intent data = (Intent) obj;
        kotlin.jvm.internal.o.g(data, "data");
        a aVar = (a) this.f207759d.u();
        j1 j1Var = aVar.f103192f;
        if (j1Var != null && (recyclerView = j1Var.getRecyclerView()) != null) {
            a1.u(recyclerView, data, aVar.f103191e, false, null, 12, null);
        }
        return oh5.f0.f319900a;
    }
}
