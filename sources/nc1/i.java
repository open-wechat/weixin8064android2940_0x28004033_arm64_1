package nc1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;
import wq4.kb;

/* loaded from: classes8.dex */
public class i extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f309829d;

    public i(List list) {
        this.f309829d = list;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f309829d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        h hVar = (h) h3Var;
        kb kbVar = (kb) this.f309829d.get(i16);
        if (kbVar == null) {
            return;
        }
        hVar.f309826d.setText(kbVar.f403011d);
        hVar.f309827e.setText(kbVar.f403012e);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new h(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f44142fb, viewGroup, false));
    }
}
