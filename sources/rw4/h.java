package rw4;

import android.view.View;
import com.tencent.mm.ui.applet.SecurityImage;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SecurityImage f350378d;

    public h(SecurityImage securityImage) {
        this.f350378d = securityImage;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/applet/SecurityImage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SecurityImage.f185596p;
        SecurityImage securityImage = this.f350378d;
        securityImage.a(false);
        k kVar = securityImage.f185605o;
        if (kVar != null) {
            kVar.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/applet/SecurityImage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
