package qt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class i1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339859d;

    public i1(AlbumPreviewUI albumPreviewUI) {
        this.f339859d = albumPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f339859d.f130149x.performClick();
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
