package ge3;

import android.view.View;
import java.util.ArrayList;
import tw4.h3;

/* loaded from: classes4.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f237781d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f237782e;

    public e(j jVar, h3 h3Var) {
        this.f237782e = jVar;
        this.f237781d = h3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/patmsg/ui/PatHandler$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f237781d.z();
        fe3.c cVar = this.f237782e.f237793c;
        ie0.a.h(this, "com/tencent/mm/plugin/patmsg/ui/PatHandler$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
