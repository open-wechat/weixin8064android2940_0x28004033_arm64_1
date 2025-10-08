package ba1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class i extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f13723d;

    /* renamed from: e, reason: collision with root package name */
    public final f f13724e;

    public i(List list, f fVar) {
        this.f13723d = new ArrayList(list);
        this.f13724e = fVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f13723d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        h hVar = (h) h3Var;
        hVar.f13722d.setText((CharSequence) ((ArrayList) this.f13723d).get(i16));
        hVar.f13722d.setOnClickListener(new g(this, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f44187gy, viewGroup, false);
        h hVar = new h(this, viewInflate);
        hVar.f13722d = (TextView) viewInflate.findViewById(R.id.obc);
        return hVar;
    }
}
