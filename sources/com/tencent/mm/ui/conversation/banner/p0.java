package com.tencent.mm.ui.conversation.banner;

import android.view.View;
import com.tencent.mm.autogen.events.TriggerInitEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class p0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q0 f194657d;

    public p0(q0 q0Var) {
        this.f194657d = q0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/TryNewInitBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.TryNewInitBanner", "summerinit onClick trynewinit layout start try", null);
        this.f194657d.l(8);
        new TriggerInitEvent().e();
        m2.j("MicroMsg.TryNewInitBanner", "summerinit onClick tryNeeInitAgain done callBack (now by event to notice initbanner)", null);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/TryNewInitBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
