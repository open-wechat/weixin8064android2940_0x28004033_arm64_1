package sk2;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.a7;
import fk2.o3;
import java.util.ArrayList;
import java.util.Collections;
import m00.k0;
import nt0.kc;
import wq4.al2;

/* loaded from: classes2.dex */
public final class m extends j {

    /* renamed from: r, reason: collision with root package name */
    public Runnable f356991r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f356992s;

    /* renamed from: t, reason: collision with root package name */
    public float f356993t;

    /* renamed from: u, reason: collision with root package name */
    public final int f356994u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f356993t = -1.0f;
        this.f356994u = ViewConfiguration.getTouchSlop();
    }

    @Override // sk2.j
    public int E3() {
        return R.id.fvq;
    }

    @Override // sk2.j
    public void G3(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.G3(recyclerView);
        View view = this.f356979e;
        if (view != null) {
            view.setOnClickListener(new k(this));
        }
    }

    @Override // sk2.j
    public boolean M3() {
        if (this.f356992s) {
            return false;
        }
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119122m3).getValue()).p()).intValue() == 1 || ((a7) ((k0) n0.c(k0.class))).f217060d) {
            return false;
        }
        ((Number) ((o32.g) ((oh5.n) a20.D2).getValue()).p()).intValue();
        return false;
    }

    @Override // sk2.j
    public void N3() throws Resources.NotFoundException {
        View view;
        if (this.f356980f || I3() || (view = this.f356979e) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/share/FinderShareGuideEntranceUIC", "popupEntrance", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/share/FinderShareGuideEntranceUIC", "popupEntrance", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/share/FinderShareGuideEntranceUIC", "popupEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/share/FinderShareGuideEntranceUIC", "popupEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        L3(is4.a.b(getContext(), 80), 300L);
        view.animate().alpha(1.0f).setDuration(300L).start();
        this.f356980f = true;
        view.removeCallbacks(this.f356991r);
        l lVar = new l(this);
        this.f356991r = lVar;
        view.postDelayed(lVar, 10000L);
        String string = getString(R.string.cmp);
        o3 o3Var = o3.f230525a;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        long jC = kc.c();
        kotlin.jvm.internal.o.d(string);
        o3.a(o3Var, al2VarJ3, 1, jC, 0, 2, string, 0, null, 128, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f356992s = getIntent().getBooleanExtra("is_from_ad", false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        View view = this.f356979e;
        if (view != null) {
            view.removeCallbacks(this.f356991r);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f356993t = -1.0f;
        this.f356994u = ViewConfiguration.getTouchSlop();
    }
}
