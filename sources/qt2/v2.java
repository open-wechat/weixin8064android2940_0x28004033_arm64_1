package qt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class v2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageFolderMgrView f340063d;

    public v2(ImageFolderMgrView imageFolderMgrView) {
        this.f340063d = imageFolderMgrView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AlbumPreviewUI albumPreviewUI;
        ImageFolderMgrView imageFolderMgrView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/ImageFolderMgrView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c3 c3Var = this.f340063d.f130173s;
        if (c3Var != null && (imageFolderMgrView = (albumPreviewUI = ((w0) c3Var).f340072a).f130137r) != null && imageFolderMgrView.f130167m) {
            imageFolderMgrView.d();
            albumPreviewUI.playActionBarOperationAreaAnim();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImageFolderMgrView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
