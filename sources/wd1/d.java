package wd1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f390626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f390627e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f390628f;

    public d(k kVar, ArrayList arrayList, f fVar, b bVar) {
        this.f390626d = arrayList;
        this.f390627e = fVar;
        this.f390628f = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        while (true) {
            ArrayList arrayList3 = this.f390626d;
            if (i16 >= arrayList3.size()) {
                m2.j("MicroMsg.AppBrandAuthorizeDialog", "stev rejectButton click!", null);
                this.f390627e.a(2, arrayList2);
                this.f390628f.dismiss();
                ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (((j) arrayList3.get(i16)).f390676b == 2 || ((j) arrayList3.get(i16)).f390676b == 3) {
                arrayList2.add(((j) arrayList3.get(i16)).f390675a);
            }
            i16++;
        }
    }
}
