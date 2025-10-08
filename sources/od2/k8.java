package od2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class k8 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final MMActivity f318338d;

    /* renamed from: e */
    public final List f318339e;

    /* renamed from: f */
    public final oh5.g f318340f;

    /* renamed from: g */
    public di5.l f318341g;

    public k8(MMActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f318338d = activity;
        this.f318339e = new ArrayList();
        this.f318340f = oh5.h.a(new j8(this));
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f318339e).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        i8 holder = (i8) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        String word = (String) ((ArrayList) this.f318339e).get(i16);
        kotlin.jvm.internal.o.g(word, "word");
        holder.f318274f = word;
        holder.f318273e.setText(word);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ayz, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new i8(this, viewInflate);
    }
}
