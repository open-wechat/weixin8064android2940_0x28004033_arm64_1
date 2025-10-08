package bb3;

import android.view.View;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerPreviewUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerPreviewUI f14000d;

    public b(MusicMvMakerPreviewUI musicMvMakerPreviewUI) {
        this.f14000d = musicMvMakerPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/MusicMvMakerPreviewUI$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f14000d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/MusicMvMakerPreviewUI$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
