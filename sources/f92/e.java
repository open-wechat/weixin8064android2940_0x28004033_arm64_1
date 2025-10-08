package f92;

import android.view.View;
import gb2.m;
import java.util.ArrayList;
import r82.o2;
import wa2.o0;

/* loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o0 f227503d;

    /* renamed from: e */
    public final /* synthetic */ i f227504e;

    public e(o0 o0Var, i iVar) {
        this.f227503d = o0Var;
        this.f227504e = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/widget/KTVSingMicAudioCoverWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o0 o0Var = this.f227503d;
        if (o0Var.V()) {
            n92.b bVarB = o0Var.b();
            if (bVarB != null) {
                ((o2) bVarB).o4(4);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/widget/KTVSingMicAudioCoverWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        i iVar = this.f227504e;
        if (iVar.E()) {
            m.O(iVar, 0, 1, null);
        } else {
            iVar.R();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/widget/KTVSingMicAudioCoverWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
