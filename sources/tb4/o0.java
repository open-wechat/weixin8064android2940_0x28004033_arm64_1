package tb4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p0 f363236d;

    /* renamed from: e */
    public final /* synthetic */ int f363237e;

    /* renamed from: f */
    public final /* synthetic */ jb4.e f363238f;

    public o0(p0 p0Var, int i16, jb4.e eVar) {
        this.f363236d = p0Var;
        this.f363237e = i16;
        this.f363238f = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/MagicPanelAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f363236d.f363251e;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(this.f363237e), this.f363238f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/MagicPanelAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
