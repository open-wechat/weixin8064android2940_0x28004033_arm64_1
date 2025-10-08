package ch;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class t extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f23760d = new ArrayList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f23760d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((h) ((ArrayList) this.f23760d).get(i16)).a();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        ((s) h3Var).h((h) ((ArrayList) this.f23760d).get(i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        switch (i16) {
            case 0:
                return new q(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cvr, viewGroup, false));
            case 1:
                return new m(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cvl, viewGroup, false));
            case 2:
                return new n(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cvi, viewGroup, false));
            case 3:
                return new o(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cvj, viewGroup, false));
            case 4:
                return new r(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cvs, viewGroup, false));
            case 5:
                return new p(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cvq, viewGroup, false));
            case 6:
                return new j(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cvk, viewGroup, false));
            default:
                throw new IllegalStateException("Unknown view type: " + i16);
        }
    }
}
