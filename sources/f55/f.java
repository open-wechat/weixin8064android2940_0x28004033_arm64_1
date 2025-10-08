package f55;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;
import k55.t;
import k55.u;

/* loaded from: classes12.dex */
public class f extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public List f226038d;

    /* renamed from: e, reason: collision with root package name */
    public final u f226039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f226040f;

    public f(g gVar, List list, u uVar) {
        this.f226040f = gVar;
        this.f226038d = list;
        this.f226039e = uVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f226038d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        e eVar = (e) h3Var;
        t tVar = (t) this.f226038d.get(i16);
        eVar.f226037d.setText(tVar.f286517a);
        eVar.f226037d.setTag(tVar);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.boo, viewGroup, false);
        e eVar = new e(this, viewInflate);
        viewInflate.setOnClickListener(new d(this));
        return eVar;
    }
}
