package tv2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o9.i f367254d;

    public l(m mVar, o9.i iVar) {
        this.f367254d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f367254d.cancel();
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
