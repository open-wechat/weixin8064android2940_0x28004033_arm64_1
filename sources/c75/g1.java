package c75;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class g1 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f20364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20365e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f20366f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f20367g;

    public g1(WxRecyclerAdapter wxRecyclerAdapter, int i16, View view, c cVar) {
        this.f20364d = wxRecyclerAdapter;
        this.f20365e = i16;
        this.f20366f = view;
        this.f20367g = cVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/recyclerview/WxRecyclerAdapter$bindViewListener$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        WxRecyclerAdapter wxRecyclerAdapter = this.f20364d;
        h3 h3VarL0 = wxRecyclerAdapter.Y().l0(view);
        int adapterPosition = h3VarL0 != null ? h3VarL0.getAdapterPosition() : this.f20365e;
        u uVar = wxRecyclerAdapter.A;
        boolean zY = uVar != null ? uVar.y(this.f20366f, this.f20367g, adapterPosition) : false;
        ie0.a.i(zY, this, "com/tencent/mm/view/recyclerview/WxRecyclerAdapter$bindViewListener$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zY;
    }
}
