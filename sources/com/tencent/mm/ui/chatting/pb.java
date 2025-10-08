package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.view.MenuItem;
import android.widget.TextView;

/* loaded from: classes.dex */
public class pb implements tw4.l4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f189848a;

    public pb(Context context) {
        this.f189848a = context;
    }

    @Override // tw4.l4
    public void a(TextView textView, MenuItem menuItem) {
        if (textView != null) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(((Object) menuItem.getTitle()) + "", true);
            if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
                textView.setText(((Object) menuItem.getTitle()) + "");
                return;
            }
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String strK2 = d3VarN.k2();
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this.f189848a, strK2, textSize));
        }
    }
}
