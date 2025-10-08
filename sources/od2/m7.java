package od2;

import android.view.View;
import java.util.ArrayList;
import wq4.sq1;

/* loaded from: classes6.dex */
public final class m7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y7 f318387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f318388e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sq1 f318389f;

    public m7(y7 y7Var, int i16, sq1 sq1Var) {
        this.f318387d = y7Var;
        this.f318388e = i16;
        this.f318389f = sq1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y7.A(this.f318387d, this.f318388e, this.f318389f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
