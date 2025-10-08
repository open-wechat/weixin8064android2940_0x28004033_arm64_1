package hf2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import wq4.jn0;

/* loaded from: classes2.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f261219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f261220e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f261221f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderItem f261222g;

    public w(x xVar, int i16, int i17, FinderItem finderItem) {
        this.f261219d = xVar;
        this.f261220e = i16;
        this.f261221f = i17;
        this.f261222g = finderItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC$updateCurLive$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = this.f261219d;
        if (((jn0) xVar.f11289d) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC$updateCurLive$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        AppCompatActivity activity = xVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((jz) d05.z.f207384a.a(activity).a(jz.class)).getClass();
        int i16 = this.f261220e;
        if (i16 <= 0) {
            i16 = this.f261221f;
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).xf(xVar.getContext(), this.f261222g, i16, "204");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC$updateCurLive$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
