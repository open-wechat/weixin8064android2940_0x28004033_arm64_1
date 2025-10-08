package xp4;

import android.view.View;
import java.util.ArrayList;
import wq4.fl6;

/* loaded from: classes7.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.i3 f425942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f425943e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f425944f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f425945g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f425946h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ fl6 f425947i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ a f425948m;

    public e(a aVar, tw4.i3 i3Var, int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var, fl6 fl6Var) {
        this.f425948m = aVar;
        this.f425942d = i3Var;
        this.f425943e = i16;
        this.f425944f = i17;
        this.f425945g = str;
        this.f425946h = n1Var;
        this.f425947i = fl6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/applet/AddContact$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f425942d.z();
        this.f425948m.j(this.f425943e, this.f425944f, this.f425945g, this.f425946h, this.f425947i.f399158g);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/applet/AddContact$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
