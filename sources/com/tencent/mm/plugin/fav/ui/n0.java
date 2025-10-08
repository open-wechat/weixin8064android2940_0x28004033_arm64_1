package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.qc;

/* loaded from: classes3.dex */
public final class n0 {
    public n0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(MMActivity context, String tagName, qc onActResult) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(onActResult, "onActResult");
        Intent intent = new Intent(context, (Class<?>) FavChangeTagUI.class);
        intent.putExtra("origin_name", tagName);
        context.mmStartActivityForResult(onActResult, intent, 52428);
    }
}
