package com.tencent.mm.plugin.finder.service;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.finder.feed.ui.FinderConvAliasUI;
import com.tencent.mm.plugin.finder.ui.FinderConversationParentUI;
import com.tencent.mm.plugin.finder.ui.FinderConversationTempUI;
import com.tencent.mm.plugin.finder.ui.FinderConversationUI;
import com.tencent.mm.plugin.finder.ui.FinderConversationXXUI;

/* loaded from: classes7.dex */
public final class v1 implements x90.r {

    /* renamed from: a */
    public static final v1 f118798a = new v1();

    @Override // x90.r
    public final void a(Context context, x90.t tVar) {
        if (context instanceof FinderConversationParentUI) {
            ((com.tencent.mm.pluginsdk.ui.span.h1) tVar).f180769w = ph5.p1.b(68);
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            String stringExtra = activity.getIntent().getStringExtra("key_chat_from");
            String stringExtra2 = activity.getIntent().getStringExtra("Chat_User");
            if (kotlin.jvm.internal.o.b(stringExtra, FinderConversationTempUI.class.getName()) || kotlin.jvm.internal.o.b(stringExtra, FinderConversationXXUI.class.getName()) || kotlin.jvm.internal.o.b(stringExtra, FinderConvAliasUI.class.getName()) || kotlin.jvm.internal.o.b(stringExtra, FinderConversationUI.class.getName()) || com.tencent.mm.storage.d3.O3(stringExtra2)) {
                ((com.tencent.mm.pluginsdk.ui.span.h1) tVar).f180769w = ph5.p1.b(68);
            }
        }
    }
}
