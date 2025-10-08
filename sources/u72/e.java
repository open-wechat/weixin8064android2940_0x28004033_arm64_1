package u72;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes2.dex */
public final class e extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f370725d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f370726e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f370727f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f370728g;

    /* renamed from: h, reason: collision with root package name */
    public di5.l f370729h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f370730i;

    public e(m mVar, LinkedList optionList) {
        o.g(optionList, "optionList");
        this.f370730i = mVar;
        this.f370725d = optionList;
        this.f370726e = new LinkedList();
        this.f370727f = oh5.h.a(new b(mVar));
        this.f370728g = oh5.h.a(new a(mVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f370725d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        f holder = (f) h3Var;
        o.g(holder, "holder");
        Object obj = this.f370725d.get(i16);
        holder.itemView.setOnClickListener(new c(holder));
        CheckBox checkBox = holder.f370731d;
        checkBox.setChecked(false);
        checkBox.setOnCheckedChangeListener(new d(this, obj));
        View view = holder.f370733f;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(i16 == getItemCount() + (-1) ? ((Number) ((n) this.f370728g).getValue()).intValue() : ((Number) ((n) this.f370727f).getValue()).intValue(), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        } else {
            marginLayoutParams = null;
        }
        view.setLayoutParams(marginLayoutParams);
        di5.l lVar = this.f370730i.f370749g;
        holder.f370732e.setText(lVar != null ? (String) lVar.invoke(obj) : null);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.f44974dh0, parent, false);
        o.d(viewInflate);
        return new f(viewInflate);
    }
}
