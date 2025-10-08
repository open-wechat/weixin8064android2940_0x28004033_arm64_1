package ke2;

import android.view.View;
import java.util.ArrayList;
import kotlinx.coroutines.x0;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f288945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f288946e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x0 f288947f;

    public y(d0 d0Var, int i16, x0 x0Var) {
        this.f288945d = d0Var;
        this.f288946e = i16;
        this.f288947f = x0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongTabView$initSubTabs$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f288945d.b(this.f288946e, null, this.f288947f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongTabView$initSubTabs$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
