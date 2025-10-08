package l35;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m35.a f295629d;

    public a(m35.a aVar) {
        this.f295629d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/viewfactory/FooterBarFactoryView$onUpdateViewModel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m35.a aVar = this.f295629d;
        if (aVar != null && (onClickListener = aVar.f302199e) != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/viewfactory/FooterBarFactoryView$onUpdateViewModel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
