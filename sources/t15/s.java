package t15;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;
import wk5.a;

/* loaded from: classes3.dex */
public final class s extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f360277d;

    public s(List glInfoList) {
        kotlin.jvm.internal.o.g(glInfoList, "glInfoList");
        this.f360277d = glInfoList;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f360277d.size() + 1;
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
        vh.e eVar = (vh.e) this.f360277d.get(i16 - 1);
        c0 c0Var = (c0) holder;
        Object value = ((oh5.n) c0Var.f360246d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((TextView) value).setText("UI: " + eVar.f381632k.f391943b + '@' + eVar.f381632k.f391942a);
        Object value2 = ((oh5.n) c0Var.f360247e).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((TextView) value2).setText("Type: " + eVar.f381626e.name());
        Object value3 = ((oh5.n) c0Var.f360248f).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((TextView) value3).setText("res ID: " + eVar.f381623b);
        TextView textViewH = c0Var.h();
        a.a(16);
        String string = Long.toString(eVar.f381628g, 16);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        textViewH.setText("EGLContext: 0x".concat(string));
        c0Var.k().setText("ThreadId: " + eVar.f381622a);
        c0Var.i().setText("Java: " + eVar.a());
        c0Var.j().setText("Native: " + eVar.b());
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 0) {
            return new r(LayoutInflater.from(parent.getContext()).inflate(R.layout.bx9, parent, false));
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bx_, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new c0(viewInflate);
    }
}
