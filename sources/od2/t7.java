package od2;

import android.view.View;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class t7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f318584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sq1 f318585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y7 f318586f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x4 f318587g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h7 f318588h;

    public t7(int i16, sq1 sq1Var, y7 y7Var, x4 x4Var, h7 h7Var) {
        this.f318584d = i16;
        this.f318585e = sq1Var;
        this.f318586f = y7Var;
        this.f318587g = x4Var;
        this.f318588h = h7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("Request item position ");
        sb6.append(this.f318584d);
        sb6.append(", name ");
        sq1 sq1Var = this.f318585e;
        sb6.append(sq1Var.f410100o.f412736d.f411871e);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSongPlayListAdapter", sb6.toString(), null);
        y7 y7Var = this.f318586f;
        if (!y7Var.f318732i.a4(6)) {
            k72.r0 r0Var = y7Var.f318732i;
            r0Var.f286877q = this.f318587g;
            r0Var.f286878r = 2;
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        h7 h7Var = this.f318588h;
        MMProcessBar mMProcessBar = h7Var.f318237r;
        kotlin.jvm.internal.o.f(mMProcessBar, "<get-btnProgress>(...)");
        y7Var.G(mMProcessBar, true);
        WeButton weButton = h7Var.f318230h;
        kotlin.jvm.internal.o.f(weButton, "<get-btnRequestSong>(...)");
        y7Var.G(weButton, false);
        y7 y7Var2 = this.f318586f;
        y7Var2.C(2, f9.f318158g, y7Var2.f318733m, 1, sq1Var.f410100o.f412736d);
        h7 h7Var2 = this.f318588h;
        kotlinx.coroutines.x0 x0Var = h7Var2.f20430d;
        y7 y7Var3 = this.f318586f;
        ld2.u.d(y7Var3.f318732i, null, null, new s7(y7Var3, this.f318587g, x0Var, h7Var2, this.f318585e, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
