package dt2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f215989d;

    public l(m mVar) {
        this.f215989d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/mjtemplate/MaasAlbumTipPopup$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f215989d;
        mVar.getClass();
        m2.j("MicroMsg.MaasAlbumTipPopup", "onNegativeClick: ", null);
        di5.a aVar = mVar.f215993o;
        if (aVar != null) {
            aVar.invoke();
        }
        mVar.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/mjtemplate/MaasAlbumTipPopup$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
