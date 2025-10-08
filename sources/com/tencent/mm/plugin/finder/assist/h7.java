package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import wq4.po0;

/* loaded from: classes6.dex */
public final class h7 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f96733d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f96734e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f96735f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ po0 f96736g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MMActivity f96737h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f96738i;

    public h7(String str, int i16, long j16, po0 po0Var, MMActivity mMActivity, int i17) {
        this.f96733d = str;
        this.f96734e = i16;
        this.f96735f = j16;
        this.f96736g = po0Var;
        this.f96737h = mMActivity;
        this.f96738i = i17;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        ArrayList<String> arrayList = new ArrayList<>();
        String str = this.f96733d;
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            arrayList = stringArrayListExtra;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "share topic " + str + " to " + arrayList, null);
            ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().h(arrayList);
        }
        if (this.f96734e == 7) {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            boolean z16 = i17 == -1;
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ",");
            kotlin.jvm.internal.o.f(strC1, "listToString(...)");
            long j16 = this.f96735f;
            po0 po0Var = this.f96736g;
            String string = po0Var != null ? po0Var.getString(0) : null;
            MMActivity activity = this.f96737h;
            kotlin.jvm.internal.o.g(activity, "activity");
            f3Var.Nc(1, z16, strC1, j16, string, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
            return;
        }
        fk2.f3 f3Var2 = (fk2.f3) bv4.n0.c(fk2.f3.class);
        boolean z17 = i17 == -1;
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        int i18 = this.f96734e;
        long j17 = this.f96735f;
        String strC12 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ",");
        kotlin.jvm.internal.o.f(strC12, "listToString(...)");
        f3Var2.Cd(1, z17, str2, i18, j17, strC12, this.f96738i);
    }
}
