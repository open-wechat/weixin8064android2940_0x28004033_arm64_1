package com.tencent.mm.plugin.finder.view;

import android.content.Context;

/* loaded from: classes2.dex */
public final class c0 {
    public c0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(Context context, sf2.y0 commentItem, String feedUsername, boolean z16, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        kotlin.jvm.internal.o.g(feedUsername, "feedUsername");
        if (z16) {
            if ((((np2.c.e(context).length() > 0) && kotlin.jvm.internal.o.b(np2.c.e(context), str)) || commentItem.f355659d.g1(context)) && !commentItem.f355659d.r1()) {
                return true;
            }
        } else if ((commentItem.f355659d.g1(context) || j42.k.g(feedUsername)) && !commentItem.f355659d.r1()) {
            return true;
        }
        return false;
    }
}
