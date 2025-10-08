package g24;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public int f235235d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f235236e = new ArrayList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f235236e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        a holder = (a) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z16 = i16 == this.f235235d;
        View view = holder.f235225d;
        view.setSelected(z16);
        boolean zF = s14.f.f351463b.f();
        ArrayList arrayList = this.f235236e;
        if (zF) {
            view.setActivated(((z14.f) arrayList.get(i16)).f441065a.F0());
        } else {
            view.setActivated(((z14.f) arrayList.get(i16)).f441070f.f441058d);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45541cx2, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new a(this, viewInflate);
    }
}
