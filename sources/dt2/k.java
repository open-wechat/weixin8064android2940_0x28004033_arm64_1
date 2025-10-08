package dt2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f215988d;

    public k(m mVar) {
        this.f215988d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/mjtemplate/MaasAlbumTipPopup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f215988d;
        mVar.getClass();
        m2.j("MicroMsg.MaasAlbumTipPopup", "onPositiveClick: ", null);
        di5.l lVar = mVar.f215992n;
        if (lVar != null) {
            lVar.invoke(mVar.f215990l);
        }
        mVar.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/mjtemplate/MaasAlbumTipPopup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
