package t15;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class l extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f360270d;

    public l(List data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f360270d = data;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f360270d.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (i16 == 0) {
            return;
        }
        u15.p pVar = (u15.p) this.f360270d.get(i16 - 1);
        o oVar = (o) holder;
        Object value = ((oh5.n) oVar.f360273d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((TextView) value).setText("So: " + pVar.f368991a);
        Object value2 = ((oh5.n) oVar.f360274e).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((TextView) value2).setText("Alloc Size: " + pVar.f368992b + " Byte");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 0) {
            return new k(LayoutInflater.from(parent.getContext()).inflate(R.layout.bx6, parent, false));
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bx7, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new o(viewInflate);
    }
}
