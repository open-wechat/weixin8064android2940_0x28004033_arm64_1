package n45;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.vas.fragment.VASBaseFragment;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASBaseFragment f308732d;

    public a(VASBaseFragment vASBaseFragment) {
        this.f308732d = vASBaseFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VASBaseFragment vASBaseFragment = this.f308732d;
        m2.j(vASBaseFragment.getF197751d(), "[onViewFocused] " + vASBaseFragment.getClass().getSimpleName() + '@' + vASBaseFragment.hashCode() + " focusState=" + vASBaseFragment.f197752e, null);
        Iterator it = vASBaseFragment.f197753f.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onUserVisibleFocused();
        }
    }
}
