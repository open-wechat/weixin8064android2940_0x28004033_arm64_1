package xy4;

import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f428414d;

    /* renamed from: e */
    public final /* synthetic */ h3 f428415e;

    /* renamed from: f */
    public final /* synthetic */ int f428416f;

    public f(g gVar, h3 h3Var, int i16) {
        this.f428414d = gVar;
        this.f428415e = h3Var;
        this.f428416f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/search/multi/adapter/FTSMultiAllResultAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f428414d;
        di5.q qVar = gVar.f428420g;
        if (qVar != null) {
            View itemView = this.f428415e.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            int i16 = this.f428416f;
            Integer numValueOf = Integer.valueOf(i16);
            Object obj = gVar.f428419f.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            qVar.invoke(itemView, numValueOf, obj);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/search/multi/adapter/FTSMultiAllResultAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
