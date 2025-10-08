package com.tencent.mm.ui.contact;

import android.view.View;
import android.widget.ListAdapter;
import com.tencent.mm.ui.base.AlphabetScrollBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class t4 implements m4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMBaseSelectContactUI f194242d;

    public t4(MMBaseSelectContactUI mMBaseSelectContactUI) {
        this.f194242d = mMBaseSelectContactUI;
    }

    @Override // com.tencent.mm.ui.contact.m4
    public void d4(String str, int i16, boolean z16) {
        AlphabetScrollBar alphabetScrollBar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseSelectContactUI", "Callback SearchEnd Count=%d", Integer.valueOf(i16));
        MMBaseSelectContactUI mMBaseSelectContactUI = this.f194242d;
        View view = mMBaseSelectContactUI.f193529o;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI$5", "end", "(Ljava/lang/String;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/contact/MMBaseSelectContactUI$5", "end", "(Ljava/lang/String;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (z16 && i16 == 0) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                mMBaseSelectContactUI.j7();
                return;
            } else {
                MMBaseSelectContactUI.M6(mMBaseSelectContactUI);
                return;
            }
        }
        mMBaseSelectContactUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseSelectContactUI", "setSearchStatus", null);
        mMBaseSelectContactUI.i7(mMBaseSelectContactUI.f193522e, 8);
        mMBaseSelectContactUI.f193522e.setAdapter((ListAdapter) mMBaseSelectContactUI.f193525h);
        mMBaseSelectContactUI.f193525h.notifyDataSetChanged();
        if (mMBaseSelectContactUI.d7() && (alphabetScrollBar = mMBaseSelectContactUI.f193523f) != null) {
            alphabetScrollBar.setVisibility(mMBaseSelectContactUI.f193525h.v() ? 0 : 8);
        }
        View view2 = mMBaseSelectContactUI.f193534t;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "setSearchStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "setSearchStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        mMBaseSelectContactUI.f193522e.setVisibility(0);
    }
}
