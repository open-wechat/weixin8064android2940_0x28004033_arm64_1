package y62;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.ey3;

/* loaded from: classes3.dex */
public final class eg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sg f430536d;

    public eg(sg sgVar) {
        this.f430536d = sgVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController$bubble$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sg sgVar = this.f430536d;
        com.tencent.mm.sdk.platformtools.m2.j(sgVar.f431695m, "bubble click", null);
        sgVar.X3(ey3.ClickController, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController$bubble$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
