package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.database.Cursor;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class y8 extends o2 {

    /* renamed from: J */
    public final String f195330J;
    public final HashSet K;

    public y8(String str, Context context, com.tencent.mm.ui.q9 q9Var) {
        super(context, q9Var);
        this.f195330J = str;
        this.K = new HashSet();
        ((ht4.y0) nt0.n8.b().s()).a(this);
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        s(((com.tencent.mm.storage.q3) nt0.n8.b().s()).s(6, null, this.f195330J, -1));
        Object[] objArr = new Object[1];
        Cursor cursorJ = j();
        objArr[0] = cursorJ != null ? Integer.valueOf(cursorJ.getCount()) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuConversationAdapter", "resetCursor count: %s", objArr);
        com.tencent.mm.ui.q9 q9Var = this.f196428h;
        if (q9Var != null) {
            q9Var.b(null);
        }
        notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.conversation.o2
    public void v(String str, n2 n2Var) {
        LinearLayout linearLayout = n2Var != null ? n2Var.f194984a : null;
        if (linearLayout != null) {
            linearLayout.setDescendantFocusability(393216);
        }
        ImageView imageView = n2Var != null ? n2Var.f194985b : null;
        if (imageView != null) {
            imageView.setClickable(false);
        }
        ImageView imageView2 = n2Var != null ? n2Var.f194985b : null;
        if (imageView2 != null) {
            imageView2.setLongClickable(false);
        }
        HashSet hashSet = this.K;
        if (hashSet.contains(str)) {
            return;
        }
        hashSet.add(str);
    }

    @Override // com.tencent.mm.ui.conversation.o2
    public void w() {
        ((ht4.y0) nt0.n8.b().s()).e(this);
    }
}
