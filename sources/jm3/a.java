package jm3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f281245d;

    public a(d dVar) {
        this.f281245d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/widget/CommonRingtoneLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g.a(this.f281245d, e.f281268e, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/widget/CommonRingtoneLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
