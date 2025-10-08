package k55;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes12.dex */
public class i extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public List f286459d;

    /* renamed from: e, reason: collision with root package name */
    public final v f286460e;

    /* renamed from: f, reason: collision with root package name */
    public final u f286461f;

    public i(List list, u uVar, v vVar) {
        this.f286459d = list;
        this.f286461f = uVar;
        this.f286460e = vVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f286459d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        h hVar = (h) h3Var;
        t tVar = (t) this.f286459d.get(i16);
        hVar.f286457d.setText(tVar.f286517a);
        hVar.f286457d.setTag(tVar);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.boo, viewGroup, false);
        h hVar = new h(this, viewInflate);
        viewInflate.setOnClickListener(new g(this));
        return hVar;
    }
}
