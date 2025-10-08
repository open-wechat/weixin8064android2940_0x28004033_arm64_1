package g24;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class q extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f235274d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public e24.j f235275e;

    /* renamed from: f, reason: collision with root package name */
    public di5.p f235276f;

    /* renamed from: g, reason: collision with root package name */
    public di5.a f235277g;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f235274d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((x14.a) this.f235274d.get(i16)).f419403g ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        l holder = (l) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f235274d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        holder.i(i16, (x14.a) obj);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cwb, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new m(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.cwa, parent, false);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        return new p(this, viewInflate2);
    }

    public final void v(List storyComments) {
        kotlin.jvm.internal.o.g(storyComments, "storyComments");
        ArrayList arrayList = this.f235274d;
        arrayList.clear();
        arrayList.addAll(storyComments);
    }
}
