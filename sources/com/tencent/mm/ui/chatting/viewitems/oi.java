package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class oi implements nt0.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f191992a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f191993b;

    public oi(TextView textView, Context context) {
        this.f191992a = textView;
        this.f191993b = context;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) throws Resources.NotFoundException {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        Context context = this.f191993b;
        TextView textView = this.f191992a;
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0 || !nt0.b2.E(str)) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String string = context.getResources().getString(R.string.aj6);
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize));
            return;
        }
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strC = nt0.x1.c(str);
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        float textSize2 = textView.getTextSize();
        ((w90.e) xVar2).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strC, textSize2));
    }
}
