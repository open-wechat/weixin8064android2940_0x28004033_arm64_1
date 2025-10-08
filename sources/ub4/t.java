package ub4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f371980d;

    public t(z zVar) {
        this.f371980d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorEditCaptionView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f371980d;
        di5.p sureClickListener = zVar.getSureClickListener();
        if (sureClickListener != null) {
            sureClickListener.invoke(Integer.valueOf(zVar.f371997d), zVar.f371999f.f371991e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorEditCaptionView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
