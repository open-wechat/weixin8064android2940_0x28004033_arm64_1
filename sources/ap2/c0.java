package ap2;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c0 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f8499d = new ArrayList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f8499d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Resources.NotFoundException {
        a0 holder = (a0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f8499d;
        holder.f8488d.setText(((b0) arrayList.get(i16)).f8492a);
        holder.f8489e.setText(holder.itemView.getContext().getResources().getString(R.string.ej6, String.valueOf(((b0) arrayList.get(i16)).f8493b)));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.b1p, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new a0(this, viewInflate);
    }
}
