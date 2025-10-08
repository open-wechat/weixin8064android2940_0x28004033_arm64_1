package com.tencent.mm.ui;

import android.view.View;
import com.tencent.mm.autogen.events.BroadcastEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class oa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f196276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f196277e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y9 f196278f;

    public oa(y9 y9Var, String str, int i16) {
        this.f196278f = y9Var;
        this.f196276d = str;
        this.f196277e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMActivityController$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BroadcastEvent broadcastEvent = new BroadcastEvent();
        dl.e1 e1Var = broadcastEvent.f51360g;
        e1Var.f212672a = 1;
        e1Var.f212673b = this.f196276d;
        e1Var.f212674c = this.f196277e;
        broadcastEvent.e();
        View view2 = this.f196278f.f199231e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/MMActivityController$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/MMActivityController$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/ui/MMActivityController$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
