package ja4;

import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f278997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f278998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f278999f;

    public a(d dVar, c cVar, int i16) {
        this.f278999f = dVar;
        this.f278997d = cVar;
        this.f278998e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/transvoice/ui/adapter/LanguageChoiceAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f278999f;
        ImageView imageView = dVar.f279006f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        c cVar = this.f278997d;
        cVar.f279003e.setVisibility(0);
        dVar.f279006f = cVar.f279003e;
        dVar.f279005e = this.f278998e;
        ie0.a.h(this, "com/tencent/mm/plugin/transvoice/ui/adapter/LanguageChoiceAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
