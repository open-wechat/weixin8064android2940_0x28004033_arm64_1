package com.tencent.mm.ui.chatting;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.ui.chatting.viewitems.gt;
import dl.jx;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class h5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.q0 f189585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f189586e;

    public h5(rn0.q0 q0Var, String str) {
        this.f189585d = q0Var;
        this.f189586e = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingItemHelper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar = (gt) view.getTag();
        rn0.q0 q0Var = this.f189585d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemHelper", "on app brand(%s) button1 click", q0Var.f347520r);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        String str = q0Var.f347520r;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        jxVar.f213337b = q0Var.f347521s;
        jxVar.f213338c = q0Var.f347523u;
        jxVar.f213344i = q0Var.f347522t;
        jxVar.f213348m = true;
        jxVar.f213339d = 1076;
        jxVar.f213340e = this.f189586e + ":" + gtVar.f180291a.P0() + ":" + gtVar.B;
        startAppBrandUIFromOuterEvent.e();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingItemHelper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
