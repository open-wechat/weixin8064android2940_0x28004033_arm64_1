package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n6 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f96935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f96936e;

    public n6(b32.s1 s1Var, int i16) {
        this.f96935d = s1Var;
        this.f96936e = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            StringBuilder sb6 = new StringBuilder("share namecard ");
            b32.s1 s1Var = this.f96935d;
            sb6.append(s1Var.G0());
            sb6.append('(');
            sb6.append(s1Var.O0());
            sb6.append(") to ");
            sb6.append(stringArrayListExtra);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", sb6.toString(), null);
            if (!stringArrayListExtra.isEmpty()) {
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                String strO0 = s1Var.O0();
                String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(stringArrayListExtra, ",");
                kotlin.jvm.internal.o.f(strC1, "listToString(...)");
                FinderAuthInfo finderAuthInfo = s1Var.field_authInfo;
                int authIconType = finderAuthInfo != null ? finderAuthInfo.getAuthIconType() : 0;
                f3Var.getClass();
                String str = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ',' + strO0 + ',' + strC1 + ",0," + authIconType + ',' + this.f96936e;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReportLogic", "18949 " + str, null);
                ql3.f.INSTANCE.kvStat(18949, str);
            }
            ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().h(stringArrayListExtra);
        }
    }
}
