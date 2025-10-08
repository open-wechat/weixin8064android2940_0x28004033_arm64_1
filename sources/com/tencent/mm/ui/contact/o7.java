package com.tencent.mm.ui.contact;

import android.view.View;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.OpenIMAddressUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class o7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ OpenIMAddressUI.OpenIMAddressUIFragment f194132d;

    public o7(OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment) {
        this.f194132d = openIMAddressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMAddressUI", "post to first init finish", null);
        OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment = this.f194132d;
        View viewFindViewById = openIMAddressUIFragment.findViewById(R.id.imk);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.startAnimation(AnimationUtils.loadAnimation(openIMAddressUIFragment.getContext(), R.anim.bd));
        }
    }
}
