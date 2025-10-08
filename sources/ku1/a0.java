package ku1;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeUI;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3TabView;
import com.tencent.mm.ui.base.CustomViewPager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class a0 implements ea.d {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV3HomeUI f294055d;

    public a0(EmojiStoreV3HomeUI emojiStoreV3HomeUI) {
        this.f294055d = emojiStoreV3HomeUI;
    }

    @Override // ea.c
    public void W1(ea.i iVar) {
        Objects.toString(iVar != null ? iVar.f219937c : null);
    }

    @Override // ea.c
    public void j1(ea.i iVar) throws Resources.NotFoundException {
        EmojiStoreV3HomeUI emojiStoreV3HomeUI = this.f294055d;
        List list = emojiStoreV3HomeUI.f92933q;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                v vVar = (v) next;
                ea.i iVar2 = vVar.f294138b;
                if (iVar2 != null && iVar2.equals(iVar)) {
                    EmojiStoreV3TabView emojiStoreV3TabView = vVar.f294140d;
                    if (emojiStoreV3TabView != null) {
                        emojiStoreV3TabView.setTitleTextColor(emojiStoreV3HomeUI.getContext().getResources().getColor(R.color.FG_0));
                    }
                    View view = vVar.f294141e;
                    if (view != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$initTabLayout$2", "onTabSelected", "(Lcom/google/android/material/tabs/TabLayout$Tab;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$initTabLayout$2", "onTabSelected", "(Lcom/google/android/material/tabs/TabLayout$Tab;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view2 = vVar.f294141e;
                    if (view2 != null) {
                        view2.setBackgroundColor(emojiStoreV3HomeUI.getContext().getResources().getColor(R.color.FG_0));
                    }
                    CustomViewPager customViewPager = emojiStoreV3HomeUI.f92932p;
                    if (customViewPager != null) {
                        customViewPager.setCurrentItem(i16, true);
                        return;
                    }
                    return;
                }
                i16 = i17;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x002a  */
    @Override // ea.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m2(ea.i r14) {
        /*
            r13 = this;
            com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeUI r0 = r13.f294055d
            java.util.List r1 = r0.f92933q
            if (r1 == 0) goto Lad
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = r2
        Le:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Lad
            java.lang.Object r4 = r1.next()
            int r5 = r3 + 1
            if (r3 < 0) goto La8
            ku1.v r4 = (ku1.v) r4
            ea.i r3 = r4.f294138b
            if (r3 == 0) goto L2a
            boolean r3 = r3.equals(r14)
            r6 = 1
            if (r3 != r6) goto L2a
            goto L2b
        L2a:
            r6 = r2
        L2b:
            if (r6 == 0) goto La5
            com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3TabView r14 = r4.f294140d
            if (r14 == 0) goto L43
            androidx.appcompat.app.AppCompatActivity r1 = r0.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r3 = 2131099880(0x7f0600e8, float:1.7812126E38)
            int r1 = r1.getColor(r3)
            r14.setTitleTextColor(r1)
        L43:
            android.view.View r14 = r4.f294141e
            if (r14 == 0) goto L59
            androidx.appcompat.app.AppCompatActivity r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131102423(0x7f060ad7, float:1.7817284E38)
            int r0 = r0.getColor(r1)
            r14.setBackgroundColor(r0)
        L59:
            android.view.View r14 = r4.f294141e
            if (r14 != 0) goto L5e
            goto La4
        L5e:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            r1 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            java.util.Collections.reverse(r0)
            java.lang.Object[] r6 = r0.toArray()
            java.lang.String r7 = "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$initTabLayout$2"
            java.lang.String r8 = "onTabUnselected"
            java.lang.String r9 = "(Lcom/google/android/material/tabs/TabLayout$Tab;)V"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setVisibility"
            java.lang.String r12 = "(I)V"
            r5 = r14
            ie0.a.d(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r14.setVisibility(r0)
            java.lang.String r6 = "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$initTabLayout$2"
            java.lang.String r7 = "onTabUnselected"
            java.lang.String r8 = "(Lcom/google/android/material/tabs/TabLayout$Tab;)V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            ie0.a.f(r5, r6, r7, r8, r9, r10, r11)
        La4:
            return
        La5:
            r3 = r5
            goto Le
        La8:
            ph5.c0.p()
            r14 = 0
            throw r14
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ku1.a0.m2(ea.i):void");
    }
}
