package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class z6 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.k f97256d;

    public z6(pp2.k kVar) {
        this.f97256d = kVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        new ArrayList();
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "share poi " + this.f97256d.f329492b + " to " + stringArrayListExtra, null);
            ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().h(stringArrayListExtra);
        }
    }
}
