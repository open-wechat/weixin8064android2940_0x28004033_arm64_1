package od2;

import android.view.View;
import java.util.ArrayList;
import qb2.ee;

/* loaded from: classes3.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f318627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f318628e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f318629f;

    public v0(u0 u0Var, g1 g1Var, int i16) {
        this.f318627d = u0Var;
        this.f318628e = g1Var;
        this.f318629f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongAddAdapter$bindSong$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f318627d.f318597h.setText("");
        ee eeVar = (ee) this.f318628e.f318174i.get(this.f318629f);
        eeVar.getClass();
        eeVar.f334311a = "";
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongAddAdapter$bindSong$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
