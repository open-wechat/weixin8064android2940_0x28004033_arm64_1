package xy4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f428425d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f428426e;

    public j(ArrayList titles, di5.l clickCallback) {
        kotlin.jvm.internal.o.g(titles, "titles");
        kotlin.jvm.internal.o.g(clickCallback, "clickCallback");
        this.f428425d = titles;
        this.f428426e = clickCallback;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f428425d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        c holder = (c) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Integer numValueOf = Integer.valueOf(i16);
        TextView textView = holder.f428406d;
        textView.setTag(numValueOf);
        textView.setText((CharSequence) this.f428425d.get(i16));
        final di5.l lVar = this.f428426e;
        textView.setOnClickListener(new View.OnClickListener(lVar) { // from class: xy4.i

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.l f428424d;

            {
                kotlin.jvm.internal.o.g(lVar, "function");
                this.f428424d = lVar;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/chatting/search/multi/adapter/FTSMultiEduGirdAdapter$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                this.f428424d.invoke(view);
                ie0.a.h(this, "com/tencent/mm/ui/chatting/search/multi/adapter/FTSMultiEduGirdAdapter$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bc9, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new c(viewInflate);
    }
}
