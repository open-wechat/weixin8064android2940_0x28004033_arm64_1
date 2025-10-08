package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidClickStruct;
import com.tencent.mm.ui.qc;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.er2;

/* loaded from: classes9.dex */
public final class q6 implements qc {

    /* renamed from: d */
    public final /* synthetic */ Context f97015d;

    /* renamed from: e */
    public final /* synthetic */ er2 f97016e;

    /* renamed from: f */
    public final /* synthetic */ al2 f97017f;

    public q6(Context context, er2 er2Var, al2 al2Var) {
        this.f97015d = context;
        this.f97016e = er2Var;
        this.f97017f = al2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
        String string;
        String string2;
        String string3;
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames");
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            Context context = this.f97015d;
            tw4.e1.S(context, context.getString(R.string.yi));
            FinderBroadcastEidClickStruct finderBroadcastEidClickStruct = new FinderBroadcastEidClickStruct();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            finderBroadcastEidClickStruct.f53678d = System.currentTimeMillis();
            finderBroadcastEidClickStruct.u("");
            finderBroadcastEidClickStruct.p("");
            finderBroadcastEidClickStruct.B("");
            finderBroadcastEidClickStruct.y("");
            al2 al2Var = this.f97017f;
            if (al2Var == null || (string = al2Var.getString(0)) == null) {
                string = "";
            }
            finderBroadcastEidClickStruct.w(string);
            finderBroadcastEidClickStruct.r(al2Var != null ? al2Var.getString(1) : null);
            if (al2Var == null || (string2 = Integer.valueOf(al2Var.getInteger(5)).toString()) == null) {
                string2 = "";
            }
            finderBroadcastEidClickStruct.q(string2);
            if (al2Var == null || (string3 = al2Var.getString(2)) == null) {
                string3 = "";
            }
            finderBroadcastEidClickStruct.A(string3);
            finderBroadcastEidClickStruct.x("");
            finderBroadcastEidClickStruct.v("");
            finderBroadcastEidClickStruct.s("square_topic_page_share_success");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("share_type", 2);
            String string4 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            finderBroadcastEidClickStruct.t(wk5.i0.r(string4, ",", ";", false));
            finderBroadcastEidClickStruct.z(((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md());
            finderBroadcastEidClickStruct.k();
            ((fk2.f3) ((pp2.j9) bv4.n0.c(pp2.j9.class))).Dg(finderBroadcastEidClickStruct);
            StringBuilder sb6 = new StringBuilder("shareFinderLiveThemeToSnsTimeLine: themeId=");
            er2 er2Var = this.f97016e;
            sb6.append(er2Var.f398438g);
            sb6.append(", main_title=");
            sb6.append(er2Var.f398435d);
            sb6.append(" to ");
            sb6.append(stringArrayListExtra);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", sb6.toString(), null);
        }
    }
}
