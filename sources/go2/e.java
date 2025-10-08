package go2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class e extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f254809d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public int f254810e;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f254809d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        f holder = (f) h3Var;
        o.g(holder, "holder");
        holder.itemView.setOnClickListener(new d(this, holder, i16));
        int i17 = this.f254810e;
        ImageView imageView = holder.f254811d;
        if (i17 == i16) {
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.ayt);
            }
        } else if (imageView != null) {
            imageView.setBackgroundResource(R.drawable.afl);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bl7, parent, false);
        o.f(viewInflate, "inflate(...)");
        return new f(viewInflate);
    }
}
