package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;

/* loaded from: classes7.dex */
public final class db {
    public db(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent(context, (Class<?>) TextStatusLikeListActivity.class);
        intent.putExtra("status_id", str);
        d05.j0.a(intent, p.class);
        j15.c cVar = new j15.c();
        cVar.d(intent);
        cVar.f276078a.f276079a = context;
        cVar.e(true);
        cVar.b(MMHalfScreenDialogFragment.class);
        cVar.a("com.tencent.mm.plugin.textstatus.ui.TextStatusHalfScreenLikeListUI");
        cVar.g(1);
    }
}
