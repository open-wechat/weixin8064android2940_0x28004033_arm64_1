package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class m9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164177d;

    public m9(TextStatusEditActivity textStatusEditActivity) {
        this.f164177d = textStatusEditActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, IOException {
        String string;
        String string2;
        String string3;
        s44.o0 o0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusEditActivity textStatusEditActivity = this.f164177d;
        String strG = null;
        if (!textStatusEditActivity.T6().isEnabled()) {
            textStatusEditActivity.K5(null);
            ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        textStatusEditActivity.f1(textStatusEditActivity.Z6().getText().toString());
        ux1.i iVar = ux1.o.f376758a;
        if (ux1.o.f376763f != null) {
            ((f12.y0) ((m00.i0) bv4.n0.c(m00.i0.class))).getClass();
            ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).getClass();
            if (md2.k4.f304092a.A1()) {
                ux1.o.f376764g++;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "5");
                pp2.ra raVar = (pp2.ra) bv4.n0.c(pp2.ra.class);
                yc2.i4 i4Var = yc2.i4.f434008m;
                String string4 = jSONObject.toString();
                ((yc2.j0) raVar).getClass();
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.L6((pp2.qa) mVarC, i4Var, string4, null, 4, null);
            } else {
                ux1.o.f376764g++;
                ((yc2.p0) ((y00.w0) bv4.n0.c(y00.w0.class))).Ye(ux1.o.f376763f, yc2.o4.f434198g, ph5.q0.f327432d);
            }
        }
        s44.h0 h0Var = textStatusEditActivity.f163647i2;
        if (h0Var != null && (o0Var = ((h64.v0) h0Var).f259486e) != null) {
            strG = o0Var.g();
        }
        if (kotlin.jvm.internal.o.b(strG, "2")) {
            m00.i0 i0Var = (m00.i0) bv4.n0.c(m00.i0.class);
            oh5.l[] lVarArr = new oh5.l[3];
            ConcurrentHashMap concurrentHashMap = ux1.o.P;
            Object obj = concurrentHashMap.get("share_scene");
            String str = "";
            if (obj == null || (string = obj.toString()) == null) {
                string = "";
            }
            lVarArr[0] = new oh5.l("share_scene", string);
            Object obj2 = concurrentHashMap.get("live_id");
            if (obj2 == null || (string2 = obj2.toString()) == null) {
                string2 = "";
            }
            lVarArr[1] = new oh5.l("liveid", string2);
            Object obj3 = concurrentHashMap.get("feed_id");
            if (obj3 != null && (string3 = obj3.toString()) != null) {
                str = string3;
            }
            lVarArr[2] = new oh5.l("feedid", str);
            ((f12.y0) i0Var).fa(false, ph5.c1.h(lVarArr));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
