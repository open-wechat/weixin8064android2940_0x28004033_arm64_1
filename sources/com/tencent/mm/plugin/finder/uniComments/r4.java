package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class r4 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final fm2.i f122621d;

    /* renamed from: e, reason: collision with root package name */
    public final String f122622e;

    public r4(fm2.i commentItem, String feedUsername, boolean z16) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        kotlin.jvm.internal.o.g(feedUsername, "feedUsername");
        this.f122621d = commentItem;
        this.f122622e = feedUsername;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (contextMenu != null) {
            contextMenu.add(0, 0, 0, R.string.f46330sr);
            fm2.i iVar = this.f122621d;
            String strR0 = iVar.f231789d.R0();
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            boolean z16 = (kotlin.jvm.internal.o.b(strR0, np2.c.e(context)) || kotlin.jvm.internal.o.b(iVar.f231789d.R0(), nt0.w1.s())) ? false : true;
            if (z16) {
                contextMenu.add(0, 2, 1, R.string.f46365tr);
            }
            fm2.c cVar = iVar.f231789d;
            cVar.getClass();
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            boolean z17 = kotlin.jvm.internal.o.b(np2.c.e(context2), cVar.R0()) || kotlin.jvm.internal.o.b(nt0.w1.s(), cVar.R0());
            String str = this.f122622e;
            if (z17 || j42.k.g(str)) {
                contextMenu.add(0, 1, 2, R.string.f46338t0);
            }
            if (z16 && j42.k.g(str) && (!iVar.f231789d.S0() || a20.f118939a.i())) {
                contextMenu.add(0, 3, 3, R.string.cki);
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }
}
