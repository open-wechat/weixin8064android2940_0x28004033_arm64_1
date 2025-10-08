package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public abstract class sb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public long f196591d = -1;

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMCustomClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCustomClickListener", "button onclick", null);
        if (this.f196591d != -1) {
            long jNanoTime = (System.nanoTime() - this.f196591d) / 1000000;
            if (jNanoTime < 3000) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCustomClickListener", "click time limited limitetime:%d, delaytime:%d", Long.valueOf(jNanoTime), 3000L);
                ie0.a.h(this, "com/tencent/mm/ui/MMCustomClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        this.f196591d = System.nanoTime();
        a(view);
        ie0.a.h(this, "com/tencent/mm/ui/MMCustomClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
