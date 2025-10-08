package h05;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import c75.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.LauncherUIBottomTabView;
import com.tencent.mm.ui.contact.ContactCountView;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import com.tencent.mm.ui.t3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmAddressUIFragment f257329d;

    public z(MvvmAddressUIFragment mvvmAddressUIFragment) {
        this.f257329d = mvvmAddressUIFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View rootView;
        int i16 = MvvmAddressUIFragment.S;
        MvvmAddressUIFragment mvvmAddressUIFragment = this.f257329d;
        View viewFindViewById = mvvmAddressUIFragment.findViewById(R.id.imk);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/contact/address/MvvmAddressUIFragment", "markLoadingGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/contact/address/MvvmAddressUIFragment", "markLoadingGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ContactCountView contactCountView = new ContactCountView(mvvmAddressUIFragment.getContext());
        contactCountView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        t3 t3Var = t3.f196665a;
        FragmentActivity fragmentActivityThisActivity = mvvmAddressUIFragment.thisActivity();
        kotlin.jvm.internal.o.f(fragmentActivityThisActivity, "thisActivity(...)");
        if (t3Var.a(fragmentActivityThisActivity)) {
            contactCountView.setBackgroundColor(mvvmAddressUIFragment.getResources().getColor(R.color.f35332c));
            View view = mvvmAddressUIFragment.getView();
            LauncherUIBottomTabView launcherUIBottomTabView = (view == null || (rootView = view.getRootView()) == null) ? null : (LauncherUIBottomTabView) rootView.findViewById(R.id.huj);
            if (launcherUIBottomTabView != null) {
                contactCountView.setPadding(0, 0, 0, launcherUIBottomTabView.getHeight());
            }
        }
        n0.L(mvvmAddressUIFragment.d0(), contactCountView, contactCountView.hashCode(), false, 4, null);
        mvvmAddressUIFragment.f193676y = contactCountView;
    }
}
