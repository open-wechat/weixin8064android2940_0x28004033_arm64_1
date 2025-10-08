package xp4;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class i2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f425989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f425990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j2 f425991f;

    public i2(j2 j2Var, ViewGroup viewGroup, int i16) {
        this.f425991f = j2Var;
        this.f425989d = viewGroup;
        this.f425990e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/applet/ContactListRow$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        zw.h hVar = this.f425991f.f426010f;
        if (hVar != null) {
            ((r1) hVar).a(this.f425989d, view, this.f425990e);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/applet/ContactListRow$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
