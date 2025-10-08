package od2;

import android.view.View;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class c7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d7 f318052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x4 f318053e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y6 f318054f;

    public c7(d7 d7Var, x4 x4Var, y6 y6Var) {
        this.f318052d = d7Var;
        this.f318053e = x4Var;
        this.f318054f = y6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongListAdapter$bindSongItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d7 d7Var = this.f318052d;
        if (!d7Var.f318083i.a4(d7Var.f318084m)) {
            k72.r0 r0Var = d7Var.f318083i;
            r0Var.f286877q = this.f318053e;
            r0Var.f286878r = Integer.valueOf(d7Var.f318085n.f407038d);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongListAdapter$bindSongItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        y6 y6Var = this.f318054f;
        MMProcessBar mMProcessBar = y6Var.f318729i;
        kotlin.jvm.internal.o.f(mMProcessBar, "<get-btnProgress>(...)");
        d7Var.G(mMProcessBar, true);
        WeButton weButton = y6Var.f318728h;
        kotlin.jvm.internal.o.f(weButton, "<get-btnRequestSong>(...)");
        d7Var.G(weButton, false);
        y6 y6Var2 = this.f318054f;
        kotlinx.coroutines.x0 x0Var = y6Var2.f20430d;
        d7 d7Var2 = this.f318052d;
        ld2.u.d(d7Var2.f318083i, null, null, new b7(d7Var2, this.f318053e, x0Var, y6Var2, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongListAdapter$bindSongItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
