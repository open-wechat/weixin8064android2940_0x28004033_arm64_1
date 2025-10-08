package wd1;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f390642d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f390643e;

    public g(i iVar, j jVar, ImageView imageView) {
        this.f390642d = jVar;
        this.f390643e = imageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeDialog$LoginAuthListAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f390642d;
        int i16 = jVar.f390676b;
        ImageView imageView = this.f390643e;
        if (i16 == 2) {
            imageView.setImageResource(R.drawable.c8r);
            jVar.f390676b = 1;
        } else if (i16 == 1) {
            imageView.setImageResource(R.drawable.c8p);
            jVar.f390676b = 2;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeDialog$LoginAuthListAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
