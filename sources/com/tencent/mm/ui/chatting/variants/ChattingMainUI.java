package com.tencent.mm.ui.chatting.variants;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.half.NotificationHalfScreenChattingUIC;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.q0;
import qz4.b;
import rd5.t0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/chatting/variants/ChattingMainUI;", "Lcom/tencent/mm/ui/chatting/ChattingUI;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ChattingMainUI extends ChattingUI {

    /* renamed from: q, reason: collision with root package name */
    public final g f190255q = h.a(b.f341262d);

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m2.j("MicroMsg.ChattingMainUI", "[onNewIntent]...?", null);
        m2.j("MicroMsg.ChattingMainUI", "[reportOnNewIntent]", null);
        ((a) ((v) n0.c(v.class))).lc("chat_on_new_intent", q0.f327432d, 36085);
        finish();
        ((t0) t0.f344539d).B(new qz4.a(intent));
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataFragmentActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        StringBuilder sb6 = new StringBuilder("[superImportUIComponents]: ");
        g gVar = this.f190255q;
        sb6.append(((Boolean) ((n) gVar).getValue()).booleanValue());
        m2.j("MicroMsg.ChattingMainUI", sb6.toString(), null);
        if (((Boolean) ((n) gVar).getValue()).booleanValue()) {
            set.add(NotificationHalfScreenChattingUIC.class);
        }
    }
}
