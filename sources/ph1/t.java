package ph1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class t extends k {

    /* renamed from: f, reason: collision with root package name */
    public boolean f327276f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u f327277g;

    public t(u uVar) {
        this.f327277g = uVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f327277g.selectedUsers.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return i16 == 0 ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View view = holder.itemView;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) view;
        if (i16 == 0) {
            if (this.f327276f) {
                imageView.setImageResource(R.drawable.ctw);
                return;
            } else {
                imageView.setImageResource(R.drawable.cw9);
                return;
            }
        }
        u uVar = this.f327277g;
        Object obj = uVar.selectedUsers.get(i16 - 1);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        String str = (String) obj;
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str);
        imageView.setOnClickListener(new r(uVar, str));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dus, parent, false);
        if (i16 == 1) {
            int dimension = (int) parent.getResources().getDimension(R.dimen.f36550dv);
            viewInflate.setPadding(dimension, dimension, dimension, dimension);
            viewInflate.setOnClickListener(new s(this));
        }
        kotlin.jvm.internal.o.d(viewInflate);
        q qVar = new q(this, viewInflate);
        viewInflate.setTag(qVar);
        return qVar;
    }
}
