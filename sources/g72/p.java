package g72;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f236566d;

    public p(w wVar) {
        this.f236566d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel$plusKeyListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f236566d;
        int i16 = wVar.U;
        if (i16 < wVar.T) {
            wVar.U = i16 + 1;
            wVar.S();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel$plusKeyListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
