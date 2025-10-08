package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes7.dex */
public class z0 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f180352a;

    /* renamed from: b */
    public final /* synthetic */ a1 f180353b;

    public z0(a1 a1Var, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f180353b = a1Var;
        this.f180352a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        b1 b1Var = this.f180353b.f179858e;
        c1 c1Var = b1Var.f179888e;
        ChatFooter chatFooter = c1Var.f179916b;
        Context context = c1Var.f179915a;
        Uri uri = b1Var.f179887d;
        ai4.l lVar = ChatFooter.f179661y5;
        chatFooter.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new d1(chatFooter, context, uri));
        this.f180352a.z();
    }
}
