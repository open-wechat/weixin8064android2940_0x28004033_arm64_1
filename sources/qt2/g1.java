package qt2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339823d;

    public g1(AlbumPreviewUI albumPreviewUI) {
        this.f339823d = albumPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AlbumPreviewUI albumPreviewUI = this.f339823d;
        albumPreviewUI.D = !albumPreviewUI.D;
        if (aw0.b3.s() && albumPreviewUI.f130144u1 == 3) {
            a aVar = albumPreviewUI.f130129m;
            aVar.f339707p = albumPreviewUI.D;
            aVar.notifyDataSetChanged();
        }
        if (aw0.b3.s()) {
            AlbumPreviewUI.P6(albumPreviewUI);
        } else {
            AlbumPreviewUI.S6(albumPreviewUI);
        }
        albumPreviewUI.f130141t.setText(albumPreviewUI.getContext().getString(R.string.f48032fj0));
        if (albumPreviewUI.D) {
            albumPreviewUI.D7(true);
            if (aw0.b3.s() && (((i16 = albumPreviewUI.f130144u1) == 3 || i16 == 16) && albumPreviewUI.D)) {
                albumPreviewUI.t7();
            } else {
                albumPreviewUI.f130143u.setVisibility(8);
            }
        } else {
            albumPreviewUI.D7(false);
            albumPreviewUI.f130143u.setVisibility(8);
            if (aw0.b3.s()) {
                albumPreviewUI.E7(albumPreviewUI.f130129m.F());
            }
        }
        if (!aw0.b3.s()) {
            rt2.g gVar = (rt2.g) d05.z.f207384a.a(albumPreviewUI).a(rt2.g.class);
            int size = albumPreviewUI.f130129m.f339701g.size();
            gVar.getClass();
            gVar.q3(size > 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
