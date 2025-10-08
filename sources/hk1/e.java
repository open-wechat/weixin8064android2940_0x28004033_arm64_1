package hk1;

import androidx.recyclerview.widget.RecyclerView;
import c75.w0;
import c75.y0;
import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes3.dex */
public final class e implements y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f262351a;

    public e(o oVar) {
        this.f262351a = oVar;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, w0 data) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(data, "data");
        o oVar = this.f262351a;
        int size = oVar.C3().f143239o.size();
        if (size > 0 && data.f20466e > size - 10) {
            MvvmList mvvmListC3 = oVar.C3();
            mvvmListC3.f(null, mvvmListC3.f143232e.f326460b);
        }
        ah0.v.V(new d(oVar, data));
    }
}
