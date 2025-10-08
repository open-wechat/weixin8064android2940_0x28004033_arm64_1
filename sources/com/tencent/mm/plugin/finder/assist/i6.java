package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import wq4.al2;
import wq4.om2;

/* loaded from: classes6.dex */
public final class i6 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.g f96767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f96768e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ om2 f96769f;

    public i6(pp2.g gVar, Context context, om2 om2Var) {
        this.f96767d = gVar;
        this.f96768e = context;
        this.f96769f = om2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "share collection " + this.f96767d.f329451b + " to " + stringArrayListExtra, null);
            ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().h(stringArrayListExtra);
            arrayList = stringArrayListExtra;
        }
        long j16 = i17 == -1 ? 1L : 2L;
        AppCompatActivity activity = (AppCompatActivity) this.f96768e;
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        om2 om2Var = this.f96769f;
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ";");
        kotlin.jvm.internal.o.f(strC1, "listToString(...)");
        f3Var.Wc(om2Var, j16, strC1, arrayList.size(), al2VarJ3);
    }
}
