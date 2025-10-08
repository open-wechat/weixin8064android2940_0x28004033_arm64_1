package bb3;

import android.view.View;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMakerUI f14066d;

    public x(MusicMvMakerUI musicMvMakerUI) {
        this.f14066d = musicMvMakerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMvMakerUI.L6(this.f14066d);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
