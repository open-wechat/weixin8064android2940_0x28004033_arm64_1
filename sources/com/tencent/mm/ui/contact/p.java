package com.tencent.mm.ui.contact;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.AddressUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f194137d;

    public p(q qVar) {
        this.f194137d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f194137d;
        AddressUI.AddressUIFragment addressUIFragment = qVar.f194182d;
        addressUIFragment.f193377o.setAdapter((ListAdapter) addressUIFragment.f193379q);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddressUI", "post to first init finish", null);
        View viewFindViewById = qVar.f194182d.findViewById(R.id.imk);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$21$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$21$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.startAnimation(AnimationUtils.loadAnimation(qVar.f194182d.getContext(), R.anim.bd));
            qVar.f194182d.N.a();
        }
    }
}
