package xp4;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class g2 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f425968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f425969e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j2 f425970f;

    public g2(j2 j2Var, ViewGroup viewGroup, int i16) {
        this.f425970f = j2Var;
        this.f425968d = viewGroup;
        this.f425969e = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/applet/ContactListRow$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        boolean zA = this.f425970f.f426011g.a(this.f425968d, view, this.f425969e);
        ie0.a.i(zA, this, "com/tencent/mm/pluginsdk/ui/applet/ContactListRow$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zA;
    }
}
