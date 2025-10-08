package com.tencent.mm.plugin.finder.uniComments;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class p1 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final fm2.d f122576d;

    /* renamed from: e, reason: collision with root package name */
    public final String f122577e;

    public p1(fm2.d commentItem, String feedUsername, boolean z16) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        kotlin.jvm.internal.o.g(feedUsername, "feedUsername");
        this.f122576d = commentItem;
        this.f122577e = feedUsername;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (contextMenu != null) {
            contextMenu.add(0, 0, 0, R.string.f46330sr);
            fm2.a aVar = this.f122576d.f231773d;
            aVar.getClass();
            if (kotlin.jvm.internal.o.b(nt0.w1.s(), aVar.K0()) || kotlin.jvm.internal.o.b(this.f122577e, tf1.a.a())) {
                contextMenu.add(0, 1, 2, R.string.f46338t0);
            }
        }
    }
}
