package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class sc implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveDescEditView f113128d;

    public sc(FinderLiveDescEditView finderLiveDescEditView) {
        this.f113128d = finderLiveDescEditView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveDescEditView$show$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveDescEditView finderLiveDescEditView = this.f113128d;
        boolean z16 = finderLiveDescEditView.f111131i;
        v72.n nVar = finderLiveDescEditView.f111130h;
        if (z16) {
            di5.l lVar = finderLiveDescEditView.f111128f;
            if (lVar != null) {
                lVar.invoke(new nc(true, wk5.n0.q0(nVar.f379882f.getText().toString()).toString(), wk5.n0.q0(nVar.f379880d.getText().toString()).toString()));
            }
        } else {
            di5.l lVar2 = finderLiveDescEditView.f111128f;
            if (lVar2 != null) {
                lVar2.invoke(new nc(false, wk5.n0.q0(nVar.f379880d.getText().toString()).toString(), ""));
            }
        }
        finderLiveDescEditView.a();
        String string = wk5.n0.q0((finderLiveDescEditView.f111131i ? nVar.f379882f : nVar.f379880d).getText().toString()).toString();
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (string == null) {
            string = "";
        }
        String strB = eo.r0.b(string, ProtocolPackage.ServerEncoding);
        if (finderLiveDescEditView.fromScene == 1) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("content", strB);
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            h4Var.O = string2;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            kotlin.jvm.internal.o.d(strB);
            yc2.p4 p4Var = h4Var.T;
            p4Var.getClass();
            p4Var.f434250c = strB;
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf(qaVar, 8L, string2, null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa qaVar2 = (pp2.qa) mVarC2;
            yc2.i4 i4Var = yc2.i4.T;
            JSONObject jSONObject2 = new JSONObject();
            yc2.c1[] c1VarArr = yc2.c1.f433768d;
            yc2.d1[] d1VarArr = yc2.d1.f433828d;
            jSONObject2.put("type", 3);
            jSONObject2.put("live_version", finderLiveDescEditView.f111131i ? 1 : 0);
            if (finderLiveDescEditView.f111131i) {
                jSONObject2.put("title_before", finderLiveDescEditView.f111132m);
                jSONObject2.put("title_after", wk5.n0.q0(nVar.f379882f.getText().toString()).toString());
                jSONObject2.put("describe_before", finderLiveDescEditView.f111133n);
                jSONObject2.put("describe_after", wk5.n0.q0(nVar.f379880d.getText().toString()).toString());
            } else {
                jSONObject2.put("title_before", finderLiveDescEditView.f111133n);
                jSONObject2.put("title_after", wk5.n0.q0(nVar.f379880d.getText().toString()).toString());
                jSONObject2.put("describe_before", "");
                jSONObject2.put("describe_after", "");
            }
            pp2.qa.L6(qaVar2, i4Var, jSONObject2.toString(), null, 4, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveDescEditView$show$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
