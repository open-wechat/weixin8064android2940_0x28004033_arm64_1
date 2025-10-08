package bb3;

import android.view.View;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMakerUI f14064d;

    public w(MusicMvMakerUI musicMvMakerUI) {
        this.f14064d = musicMvMakerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f14064d.onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
