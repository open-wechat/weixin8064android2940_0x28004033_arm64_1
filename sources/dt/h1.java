package dt;

import android.view.View;
import com.tencent.mm.mvvm.MvvmView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class h1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i1 f215867d;

    /* renamed from: e */
    public final /* synthetic */ MvvmView f215868e;

    /* renamed from: f */
    public final /* synthetic */ rs.b f215869f;

    public h1(i1 i1Var, MvvmView mvvmView, rs.b bVar) {
        this.f215867d = i1Var;
        this.f215868e = mvvmView;
        this.f215869f = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailUrlItemConvert$onBindContainerView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f215867d.o(this.f215868e, this.f215869f);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailUrlItemConvert$onBindContainerView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
