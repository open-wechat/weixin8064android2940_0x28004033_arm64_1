package tb4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f3 extends androidx.recyclerview.widget.c2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f363100d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public int f363101e;

    /* renamed from: f, reason: collision with root package name */
    public di5.l f363102f;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f363100d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        e3 holder = (e3) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        fj0.e eVar = fj0.e.f229621a;
        s.e.a(this.f363100d.get(i16));
        throw null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/TemplateModeContainer$TemplateListAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer num = (Integer) (view != null ? view.getTag() : null);
        int iIntValue = num != null ? num.intValue() : -1;
        if (iIntValue >= 0) {
            this.f363101e = iIntValue;
            notifyDataSetChanged();
            di5.l lVar = this.f363102f;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(iIntValue));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/TemplateModeContainer$TemplateListAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        View viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.cyd, view, false);
        viewInflate.setOnClickListener(this);
        return new e3(viewInflate);
    }
}
