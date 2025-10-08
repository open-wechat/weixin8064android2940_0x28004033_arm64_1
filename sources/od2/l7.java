package od2;

import android.view.View;
import java.util.ArrayList;
import wq4.sq1;

/* loaded from: classes6.dex */
public final class l7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y7 f318371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f318372e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sq1 f318373f;

    public l7(y7 y7Var, int i16, sq1 sq1Var) {
        this.f318371d = y7Var;
        this.f318372e = i16;
        this.f318373f = sq1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y7.A(this.f318371d, this.f318372e, this.f318373f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
