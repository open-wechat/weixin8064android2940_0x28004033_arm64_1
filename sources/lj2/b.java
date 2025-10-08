package lj2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import wq4.bf4;

/* loaded from: classes7.dex */
public final class b extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f298337d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f298338e;

    public b(j jVar) {
        this.f298338e = jVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f298337d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        h holder = (h) h3Var;
        o.g(holder, "holder");
        Object obj = this.f298337d.get(i16);
        o.f(obj, "get(...)");
        bf4 bf4Var = (bf4) obj;
        TextView textView = (TextView) holder.itemView.findViewById(R.id.obc);
        RecyclerView recyclerView = (RecyclerView) holder.itemView.findViewById(R.id.jr_);
        textView.setText(bf4Var.getString(0));
        sj.a(textView);
        recyclerView.setLayoutManager(new LinearLayoutManager(holder.itemView.getContext()));
        e eVar = new e(this.f298338e);
        recyclerView.setAdapter(eVar);
        eVar.f298343d.addAll(bf4Var.getList(1));
        eVar.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dh6, parent, false);
        o.d(viewInflate);
        return new h(this.f298338e, viewInflate);
    }
}
