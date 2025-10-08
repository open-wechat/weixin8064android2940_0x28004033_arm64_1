package h05;

import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import tw4.o9;

/* loaded from: classes.dex */
public final class y implements o9 {

    /* renamed from: d */
    public final /* synthetic */ MvvmAddressUIFragment f257328d;

    public y(MvvmAddressUIFragment mvvmAddressUIFragment) {
        this.f257328d = mvvmAddressUIFragment;
    }

    @Override // tw4.o9
    public final void Q0(String str) {
        System.currentTimeMillis();
        MvvmAddressUIFragment mvvmAddressUIFragment = this.f257328d;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 35) {
                if (iHashCode != 8593) {
                    if (iHashCode == 9734 && str.equals("\u2606")) {
                        mvvmAddressUIFragment.f0(32);
                        return;
                    }
                } else if (str.equals("\u2191")) {
                    WxLinearLayoutManager wxLinearLayoutManager = mvvmAddressUIFragment.K;
                    if (wxLinearLayoutManager != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(wxLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/ui/contact/address/MvvmAddressUIFragment$onTabCreate$2", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        wxLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                        ie0.a.f(wxLinearLayoutManager, "com/tencent/mm/ui/contact/address/MvvmAddressUIFragment$onTabCreate$2", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        return;
                    }
                    return;
                }
            } else if (str.equals("#")) {
                mvvmAddressUIFragment.f0(123);
                return;
            }
        }
        kotlin.jvm.internal.o.d(str);
        char[] charArray = str.toCharArray();
        kotlin.jvm.internal.o.f(charArray, "toCharArray(...)");
        Character chO = ph5.z.O(charArray, 0);
        if (chO != null) {
            mvvmAddressUIFragment.f0(chO.charValue());
        }
    }
}
