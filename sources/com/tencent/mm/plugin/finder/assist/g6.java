package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes6.dex */
public final class g6 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.f f96699d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f96700e;

    public g6(pp2.f fVar, al2 al2Var) {
        this.f96699d = fVar;
        this.f96700e = al2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        pp2.f fVar = this.f96699d;
        if (i17 != -1) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Vc(ah0.v.Y(fVar.f329444b.getString(0)), 3, 2L, "", 0L, this.f96700e);
            return;
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>(0);
        }
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(stringArrayListExtra, ";");
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        long jY = ah0.v.Y(fVar.f329444b.getString(0));
        kotlin.jvm.internal.o.d(strC1);
        f3Var.Vc(jY, 3, 1L, strC1, stringArrayListExtra.size(), this.f96700e);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "[shareAlbumToChat] " + fVar.f329444b.getString(1) + " to " + stringArrayListExtra, null);
        ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().h(stringArrayListExtra);
    }
}
