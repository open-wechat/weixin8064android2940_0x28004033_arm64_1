package g72;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f236565d;

    public o(w wVar) {
        this.f236565d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel$minusKeyListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f236565d;
        int i16 = wVar.U;
        if (i16 > wVar.S) {
            wVar.U = i16 - 1;
            wVar.S();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel$minusKeyListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
