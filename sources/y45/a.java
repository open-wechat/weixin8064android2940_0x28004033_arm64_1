package y45;

import android.view.View;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.ui.widget.AlbumChooserView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AlbumChooserView f429765d;

    public a(AlbumChooserView albumChooserView) {
        this.f429765d = albumChooserView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/AlbumChooserView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f429765d.f197856g;
        if (dVar != null) {
            qt2.v0 v0Var = (qt2.v0) dVar;
            v0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "onAlbumChooserViewClick.", null);
            AlbumPreviewUI albumPreviewUI = v0Var.f340056a;
            albumPreviewUI.N1 = null;
            at2.m.f9124a.f9128d = 1;
            albumPreviewUI.R++;
            albumPreviewUI.playActionBarOperationAreaAnim();
            albumPreviewUI.f130137r.d();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/AlbumChooserView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
