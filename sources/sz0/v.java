package sz0;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class v implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMContactInviteUI f359776d;

    public v(FindMContactInviteUI findMContactInviteUI) {
        this.f359776d = findMContactInviteUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        rw4.g gVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/ui/FindMContactInviteUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        rz0.m0 m0Var = this.f359776d.f68903g;
        if (m0Var != null && (gVar = m0Var.f350969o) != null) {
            gVar.c(motionEvent);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/account/friend/ui/FindMContactInviteUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
