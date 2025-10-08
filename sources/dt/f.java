package dt;

import android.view.View;
import com.tencent.mm.mvvm.MvvmView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f215855d;

    /* renamed from: e */
    public final /* synthetic */ MvvmView f215856e;

    /* renamed from: f */
    public final /* synthetic */ rs.b f215857f;

    public f(i iVar, MvvmView mvvmView, rs.b bVar) {
        this.f215855d = iVar;
        this.f215856e = mvvmView;
        this.f215857f = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailAskShareItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f215855d.o(this.f215856e, this.f215857f);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailAskShareItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
