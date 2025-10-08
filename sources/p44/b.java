package p44;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f324391d;

    public b(ArrayList list) {
        o.g(list, "list");
        this.f324391d = list;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f324391d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 _holder, int i16) {
        o.g(_holder, "_holder");
        c cVar = (c) _holder;
        Object obj = this.f324391d.get(i16);
        o.f(obj, "get(...)");
        a aVar = (a) obj;
        cVar.f324394f.setText(aVar.f324387a);
        ImageView imageView = cVar.f324393e;
        Integer num = aVar.f324388b;
        if (num != null) {
            imageView.setImageResource(num.intValue());
        }
        Drawable drawable = aVar.f324389c;
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        cVar.f324392d.setOnClickListener(aVar.f324390d);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.clk, parent, false);
        o.f(viewInflate, "inflate(...)");
        return new c(viewInflate);
    }
}
