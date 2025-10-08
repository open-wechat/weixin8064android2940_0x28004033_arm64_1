package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ChattingItemFooter extends LinearLayout implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f190445d;

    public ChattingItemFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f190445d = context;
    }

    public final void a(bu0.g0 g0Var) {
        nt0.n8.e().g(new bu0.n2(null, 1, g0Var.b(), null, getContext() instanceof Activity ? ((Activity) getContext()).getIntent().getStringExtra("uinserve_search_click_id") : ""));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        if (!(tag instanceof bu0.g0)) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        bu0.g0 g0Var = (bu0.g0) tag;
        int i16 = g0Var.f17828b;
        if (i16 == 1) {
            g0Var.f17834h = "menu_click";
            a(g0Var);
        } else if (i16 == 2) {
            g0Var.f17834h = "menu_click";
            a(g0Var);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", g0Var.f17831e);
            intent.putExtra("showShare", false);
            intent.putExtra("geta8key_username", (String) null);
            intent.putExtra("key_enable_teen_mode_check", true);
            intent.putExtra("key_enable_fts_quick", true);
            oq4.l.j(this.f190445d, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
