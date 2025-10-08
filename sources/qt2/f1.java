package qt2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339807d;

    public f1(AlbumPreviewUI albumPreviewUI) {
        this.f339807d = albumPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AlbumPreviewUI albumPreviewUI = this.f339807d;
        albumPreviewUI.f130145v.performClick();
        if (albumPreviewUI.D) {
            albumPreviewUI.f130141t.setContentDescription(albumPreviewUI.getResources().getString(R.string.fhk));
        } else {
            albumPreviewUI.f130141t.setContentDescription(albumPreviewUI.getResources().getString(R.string.fhm));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
