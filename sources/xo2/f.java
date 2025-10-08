package xo2;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import d05.u;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import lq1.v;
import pp2.ia;
import zp2.v0;

/* loaded from: classes7.dex */
public final class f extends UIComponent implements yp2.b {

    /* renamed from: d */
    public boolean f425721d;

    /* renamed from: e */
    public final e f425722e;

    /* renamed from: f */
    public int f425723f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f425722e = new e(this);
        this.f425723f = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B3(int r17, di5.a r18) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xo2.f.B3(int, di5.a):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("FinderTeenModeFloatPageUIC", "onActivityResult\uff1a requestCode=" + i16 + ", resultCode=" + i17 + ", activity=" + getActivity().getClass().getSimpleName(), null);
        if (i16 == 11111) {
            if (i17 == -1) {
                v0.f446720a.a(getActivity());
                return;
            }
            if (i17 != 11112) {
                return;
            }
            if (this.f425723f != 7) {
                boolean z16 = getActivity().getIntent().getIntExtra("FROM_SCENE_KEY", 2) == 6;
                v0.f446720a.a(getActivity());
                if (!z16 && !(getActivity() instanceof FinderShareFeedRelUI)) {
                    Intent intent2 = new Intent();
                    intent2.addFlags(67108864);
                    intent2.addFlags(268435456);
                    intent2.putExtra("preferred_tab", 2);
                    oq4.l.u(getActivity(), ".ui.LauncherUI", intent2, null);
                }
            }
            if (!getActivity().isFinishing() && !getActivity().isDestroyed()) {
                if (getActivity() instanceof FinderHomeAffinityUI) {
                    getActivity().finishAndRemoveTask();
                } else {
                    getActivity().finish();
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.f425721d = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.f425721d = false;
        if (!((ad0) ((ia) n0.c(ia.class))).isTeenMode()) {
            View viewFindViewById = findViewById(R.id.nzs);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/teenmode/FinderTeenModeFloatPageUIC", "checkTeenModeIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/teenmode/FinderTeenModeFloatPageUIC", "checkTeenModeIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = findViewById(R.id.kw8);
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/teenmode/FinderTeenModeFloatPageUIC", "checkTeenModeIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/teenmode/FinderTeenModeFloatPageUIC", "checkTeenModeIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById3 = findViewById(R.id.nzs);
        if (viewFindViewById3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/teenmode/FinderTeenModeFloatPageUIC", "checkTeenModeIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/viewmodel/teenmode/FinderTeenModeFloatPageUIC", "checkTeenModeIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setOnClickListener(new b(this));
            kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
            aVar.pe(viewFindViewById3, "teen_mode_umbrella");
            aVar.ae(viewFindViewById3, 8, 25496);
            aVar.da(viewFindViewById3, new c(this));
        }
        View viewFindViewById4 = findViewById(R.id.kw8);
        if (viewFindViewById4 == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/teenmode/FinderTeenModeFloatPageUIC", "checkTeenModeIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/viewmodel/teenmode/FinderTeenModeFloatPageUIC", "checkTeenModeIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        FinderTeenModeLimitVM finderTeenModeLimitVM = (FinderTeenModeLimitVM) u.f207372a.e(w6.class).a(FinderTeenModeLimitVM.class);
        e listener = this.f425722e;
        finderTeenModeLimitVM.getClass();
        kotlin.jvm.internal.o.g(listener, "listener");
        synchronized (finderTeenModeLimitVM.f128533f) {
            finderTeenModeLimitVM.f128533f.add(listener);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        FinderTeenModeLimitVM finderTeenModeLimitVM = (FinderTeenModeLimitVM) u.f207372a.e(w6.class).a(FinderTeenModeLimitVM.class);
        e listener = this.f425722e;
        finderTeenModeLimitVM.getClass();
        kotlin.jvm.internal.o.g(listener, "listener");
        synchronized (finderTeenModeLimitVM.f128533f) {
            finderTeenModeLimitVM.f128533f.remove(listener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f425722e = new e(this);
        this.f425723f = -1;
    }
}
