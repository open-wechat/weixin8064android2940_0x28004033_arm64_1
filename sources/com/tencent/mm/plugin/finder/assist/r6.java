package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r6 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f97041d;

    public r6(b32.s1 s1Var) {
        this.f97041d = s1Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            StringBuilder sb6 = new StringBuilder("share memberArea ");
            b32.s1 s1Var = this.f97041d;
            sb6.append(s1Var.G0());
            sb6.append('(');
            sb6.append(s1Var.O0());
            sb6.append(") to ");
            sb6.append(stringArrayListExtra);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", sb6.toString(), null);
            ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().h(stringArrayListExtra);
        }
    }
}
