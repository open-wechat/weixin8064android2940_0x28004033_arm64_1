package qt2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339877d;

    public j1(AlbumPreviewUI albumPreviewUI) {
        this.f339877d = albumPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AlbumPreviewUI albumPreviewUI = this.f339877d;
        boolean z16 = !albumPreviewUI.f130151x1;
        albumPreviewUI.f130151x1 = z16;
        if (z16) {
            albumPreviewUI.f130149x.setImageResource(R.raw.radio_on);
        } else {
            albumPreviewUI.f130149x.setImageResource(R.raw.radio_off);
        }
        boolean z17 = albumPreviewUI.f130151x1;
        albumPreviewUI.getClass();
        albumPreviewUI.C7(albumPreviewUI.f130129m.F());
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
