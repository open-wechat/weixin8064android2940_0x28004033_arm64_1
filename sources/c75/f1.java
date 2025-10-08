package c75;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class f1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f20355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f20357f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f20358g;

    public f1(WxRecyclerAdapter wxRecyclerAdapter, int i16, View view, c cVar) {
        this.f20355d = wxRecyclerAdapter;
        this.f20356e = i16;
        this.f20357f = view;
        this.f20358g = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/recyclerview/WxRecyclerAdapter$bindViewListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WxRecyclerAdapter wxRecyclerAdapter = this.f20355d;
        h3 h3VarL0 = wxRecyclerAdapter.Y().l0(view);
        int adapterPosition = h3VarL0 != null ? h3VarL0.getAdapterPosition() : this.f20356e;
        u uVar = wxRecyclerAdapter.A;
        if (uVar != null) {
            uVar.G(this.f20357f, this.f20358g, adapterPosition);
        }
        ie0.a.h(this, "com/tencent/mm/view/recyclerview/WxRecyclerAdapter$bindViewListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
