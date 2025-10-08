package eb3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.free.MusicMvFreeMakerPreviewUI;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes4.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MusicMvFreeMakerPreviewUI f220085d;

    public e0(MusicMvFreeMakerPreviewUI musicMvFreeMakerPreviewUI) {
        this.f220085d = musicMvFreeMakerPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/free/MusicMvFreeMakerPreviewUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMvFreeMakerPreviewUI musicMvFreeMakerPreviewUI = this.f220085d;
        ah0.v.J(null, new d0(musicMvFreeMakerPreviewUI, e1.P(musicMvFreeMakerPreviewUI.getContext(), "", musicMvFreeMakerPreviewUI.getContext().getString(R.string.ggc), true, false, null)));
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/free/MusicMvFreeMakerPreviewUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
