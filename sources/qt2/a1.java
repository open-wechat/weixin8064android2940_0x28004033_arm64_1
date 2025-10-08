package qt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339718d;

    public a1(AlbumPreviewUI albumPreviewUI) {
        this.f339718d = albumPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = AlbumPreviewUI.f130122b2;
        AlbumPreviewUI albumPreviewUI = this.f339718d;
        albumPreviewUI.s7();
        ft2.p0.j().d();
        albumPreviewUI.r7();
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
