package ix2;

import android.animation.Animator;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class z implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274976d;

    public z(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274976d = groupSolitatireEditUI;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        View view;
        GroupSolitatireEditUI groupSolitatireEditUI = this.f274976d;
        if (groupSolitatireEditUI.H) {
            groupSolitatireEditUI.W6(4);
            return;
        }
        groupSolitatireEditUI.getClass();
        try {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i16 = 1;
            while (true) {
                int size = groupSolitatireEditUI.C.N.size();
                arrayList = groupSolitatireEditUI.N;
                if (i16 > size) {
                    break;
                }
                hx2.b bVar = (hx2.b) groupSolitatireEditUI.C.N.get(Integer.valueOf(i16));
                if (bVar != null) {
                    if (x8.K0(bVar.f265588e.trim()) && ((View) arrayList.get(i16 - 1)).getTag() == null) {
                        arrayList2.add(Integer.valueOf(i16));
                    } else {
                        arrayList3.add(bVar);
                    }
                }
                i16++;
            }
            Collections.sort(arrayList2, new v(groupSolitatireEditUI));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                if (num.intValue() - 1 < arrayList.size() && (view = (View) arrayList.get(num.intValue() - 1)) != null) {
                    groupSolitatireEditUI.f133759o.removeView(view);
                    arrayList.remove(num.intValue() - 1);
                }
            }
            Iterator it5 = arrayList.iterator();
            int i17 = 0;
            while (it5.hasNext()) {
                i17++;
                ((TextView) ((View) it5.next()).findViewById(R.id.gud)).setText(i17 + "");
            }
            groupSolitatireEditUI.C.N.clear();
            Iterator it6 = arrayList3.iterator();
            int i18 = 0;
            while (it6.hasNext()) {
                i18++;
                groupSolitatireEditUI.C.N.put(Integer.valueOf(i18), (hx2.b) it6.next());
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "updateContent Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
        if (groupSolitatireEditUI.C.N.size() < gx2.g.w()) {
            groupSolitatireEditUI.W6(0);
        }
        groupSolitatireEditUI.f133762r.setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        GroupSolitatireEditUI groupSolitatireEditUI = this.f274976d;
        if (groupSolitatireEditUI.H) {
            groupSolitatireEditUI.f133762r.setVisibility(0);
        }
    }
}
