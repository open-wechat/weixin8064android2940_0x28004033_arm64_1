package q92;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class a implements b {

    /* renamed from: a */
    public final ka2.w f333874a;

    /* renamed from: b */
    public final String f333875b;

    public a(ka2.w plugin) {
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f333874a = plugin;
        this.f333875b = y();
    }

    public abstract ViewGroup c();

    public wa2.l0 d(String str) {
        Object obj;
        Iterator it = u().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            xd2.p curBindLinkMicUser = ((gb2.m) ((wa2.l0) next)).getCurBindLinkMicUser();
            if (kotlin.jvm.internal.o.b(curBindLinkMicUser != null ? curBindLinkMicUser.f422719a : null, str)) {
                obj = next;
                break;
            }
        }
        return (wa2.l0) obj;
    }

    public wa2.l0 e(String str) {
        ViewGroup viewGroupC = c();
        if (viewGroupC != null) {
            int childCount = viewGroupC.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                KeyEvent.Callback childAt = viewGroupC.getChildAt(i16);
                if (childAt instanceof gb2.m) {
                    xd2.p curBindLinkMicUser = ((gb2.m) childAt).getCurBindLinkMicUser();
                    if (kotlin.jvm.internal.o.b(curBindLinkMicUser != null ? curBindLinkMicUser.f422721c : null, str)) {
                        return (wa2.l0) childAt;
                    }
                }
            }
        }
        return null;
    }

    @Override // q92.b
    public void p(int i16, String str) {
    }

    @Override // q92.b
    public void t(String str, boolean z16) {
    }

    @Override // q92.b
    public ArrayList u() {
        ArrayList arrayList = new ArrayList();
        ViewGroup viewGroupC = c();
        if (viewGroupC != null) {
            int childCount = viewGroupC.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroupC.getChildAt(i16);
                if (childAt instanceof gb2.m) {
                    arrayList.add(childAt);
                }
            }
        }
        return arrayList;
    }

    public abstract String y();

    public final void z(int i16) {
        m2.j(this.f333875b, "setVisible " + i16, null);
        View viewA = a();
        if (viewA == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/core/BaseLiveCoverLogicCore", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/plugin/finder/live/mic/core/BaseLiveCoverLogicCore", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
