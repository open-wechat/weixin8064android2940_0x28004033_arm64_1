package od2;

import android.view.View;
import java.util.ArrayList;
import wq4.kr1;

/* loaded from: classes3.dex */
public final class c3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f318046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f318047e;

    public c3(f3 f3Var, kotlin.jvm.internal.h0 h0Var) {
        this.f318046d = f3Var;
        this.f318047e = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveDelCommentManagerAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f318046d.f318118g;
        if (lVar != null) {
            String string = ((kr1) this.f318047e.f292782d).getString(0);
            if (string == null) {
                string = "";
            }
            lVar.invoke(string);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveDelCommentManagerAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
