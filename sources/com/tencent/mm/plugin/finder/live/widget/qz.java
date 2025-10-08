package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.R;
import org.json.JSONException;
import wq4.zx1;

/* loaded from: classes3.dex */
public final class qz implements com.tencent.mm.plugin.finder.live.plugin.tn {

    /* renamed from: a */
    public final /* synthetic */ Context f112971a;

    /* renamed from: b */
    public final /* synthetic */ zx1 f112972b;

    /* renamed from: c */
    public final /* synthetic */ b00 f112973c;

    public qz(Context context, zx1 zx1Var, b00 b00Var) {
        this.f112971a = context;
        this.f112972b = zx1Var;
        this.f112973c = b00Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.tn
    public void a(boolean z16, int i16, com.tencent.mm.plugin.finder.live.plugin.sn errType, String str, Long l16, int i17, String str2, String str3, rb2.v1 v1Var) throws JSONException {
        Context context;
        kotlin.jvm.internal.o.g(errType, "errType");
        md2.k4 k4Var = md2.k4.f304092a;
        Context context2 = this.f112971a;
        kotlin.jvm.internal.o.f(context2, "$context");
        k4Var.g3(context2, false);
        String string = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveVisitorGameTeamPaymentBottomPage", "sendGiftCallback, success:" + z16 + " errCode:" + i16 + " errType:" + errType + " balance:" + l16, null);
        zx1 zx1Var = this.f112972b;
        b00 b00Var = this.f112973c;
        if (!z16) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).ld(26, zx1Var.getInteger(1), "errCode:" + i16 + " errType:" + errType + " errMsg:" + str3, null);
            b00Var.f111298t = 0L;
            int iOrdinal = errType.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 2) {
                    ah0.v.V(new vz(str3, b00Var));
                    return;
                } else {
                    if (i16 != 10000) {
                        if (i16 != 10003) {
                            ah0.v.V(new vz(null, b00Var));
                            return;
                        } else {
                            ah0.v.V(new zz(b00Var));
                            return;
                        }
                    }
                    return;
                }
            }
            return;
        }
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.sd((yc2.p0) mVarC, 25, zx1Var.getInteger(1), null, null, 8, null);
        if (l16 != null) {
            com.tencent.mm.plugin.finder.live.plugin.i iVar = b00Var.f111297s;
            if (iVar != null) {
                aj0.b bVar = aj0.b.S1;
                Bundle bundle = new Bundle();
                bundle.putLong("PARAM_FINDER_LIVE_GIFT_UPDATE_WECOIN", l16.longValue());
                iVar.M0(bVar, bundle);
            }
        } else {
            com.tencent.mm.plugin.finder.live.plugin.i iVar2 = b00Var.f111297s;
            if (iVar2 != null) {
                iVar2.M0(aj0.b.S1, null);
            }
        }
        pz pzVar = b00Var.f111293o;
        if (pzVar != null) {
            u00 u00Var = (u00) pzVar;
            k20 k20Var = u00Var.f113252a;
            com.tencent.mm.ui.widget.dialog.v1 v1Var2 = k20Var.f112276o;
            if (v1Var2 != null) {
                v1Var2.o();
            }
            if (!u00Var.f113253b) {
                u00Var.f113254c.run();
                return;
            }
            TextView textView = k20Var.f112268g;
            Context context3 = textView != null ? textView.getContext() : null;
            TextView textView2 = k20Var.f112268g;
            if (textView2 != null && (context = textView2.getContext()) != null) {
                string = context.getString(R.string.czq);
            }
            tw4.u7.h(context3, string);
        }
    }
}
