package xb2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import y62.kt;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f422171d;

    public a(d dVar) {
        this.f422171d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/guide/panel/LiveNoticeGuidePanel$openPanel$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("LiveNoticeGuidePanel", "onclick: leave", null);
        d dVar = this.f422171d;
        String string = dVar.f422176i.getString(4);
        if (string == null) {
            string = "";
        }
        dVar.w(2, 1, string);
        dVar.a();
        ((kt) dVar.f422175h).a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/guide/panel/LiveNoticeGuidePanel$openPanel$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
