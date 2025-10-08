package i74;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f268135d;

    public x(di5.a aVar) {
        this.f268135d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/audiopush/TingAudioPushTipsManager$show$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f268135d.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/ting/audiopush/TingAudioPushTipsManager$show$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
