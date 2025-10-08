package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class q4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final fm2.i f122611d;

    /* renamed from: e, reason: collision with root package name */
    public final String f122612e;

    public q4(fm2.i commentItem, String feedUsername) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        kotlin.jvm.internal.o.g(feedUsername, "feedUsername");
        this.f122611d = commentItem;
        this.f122612e = feedUsername;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 menu) {
        kotlin.jvm.internal.o.g(menu, "menu");
        String str = this.f122612e;
        if (j42.k.g(str)) {
            boolean z16 = false;
            menu.a(0, R.string.f46330sr);
            fm2.i iVar = this.f122611d;
            String strR0 = iVar.f231789d.R0();
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (!kotlin.jvm.internal.o.b(strR0, np2.c.e(context)) && !kotlin.jvm.internal.o.b(iVar.f231789d.R0(), nt0.w1.s())) {
                z16 = true;
            }
            if (z16) {
                menu.a(2, R.string.f46365tr);
            }
            menu.a(1, R.string.f46338t0);
            if (z16 && j42.k.g(str)) {
                if (!iVar.f231789d.S0()) {
                    menu.a(3, R.string.cki);
                } else if (a20.f118939a.i()) {
                    menu.a(3, R.string.cki);
                }
            }
        }
    }
}
