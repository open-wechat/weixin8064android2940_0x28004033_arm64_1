package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import nt0.kc;
import org.json.JSONObject;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class n2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f118349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sw0 f118350e;

    public n2(p2 p2Var, sw0 sw0Var) {
        this.f118349d = p2Var;
        this.f118350e = sw0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String username;
        String username2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderHotSearchInfoDialog$initDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p2 p2Var = this.f118349d;
        p2Var.getClass();
        sw0 sw0Var = this.f118350e;
        if (sw0Var != null) {
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) sw0Var.getCustom(15);
            Context context = p2Var.f118370a;
            if (finderJumpInfo != null) {
                int jumpinfo_type = finderJumpInfo.getJumpinfo_type();
                if (jumpinfo_type == 1) {
                    StringBuilder sb6 = new StringBuilder();
                    FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
                    if (finderContact == null || (username2 = finderContact.getUsername()) == null) {
                        username2 = "";
                    }
                    sb6.append(username2);
                    sb6.append(':');
                    sb6.append(x8.r0());
                    String string = sb6.toString();
                    y42.l0 l0Var = new y42.l0(finderJumpInfo);
                    l0Var.f429622l = string;
                    y42.t2.L(y42.t2.f429717a, p2Var.f118370a, l0Var, com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX, false, null, 0.0f, 56, null);
                } else if (jumpinfo_type == 2) {
                    y42.t2.f429717a.G(context, new y42.l0(finderJumpInfo), null);
                }
            } else {
                finderJumpInfo = null;
            }
            if (finderJumpInfo == null) {
                StringBuilder sb7 = new StringBuilder();
                FinderContact finderContact2 = (FinderContact) sw0Var.getCustom(1);
                if (finderContact2 == null || (username = finderContact2.getUsername()) == null) {
                    username = "";
                }
                sb7.append(username);
                sb7.append(':');
                sb7.append(x8.r0());
                String string2 = sb7.toString();
                com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                Context context2 = p2Var.f118370a;
                String string3 = sw0Var.getString(9);
                String str = string3 == null ? "" : string3;
                String string4 = sw0Var.getString(10);
                j0Var.rh(context2, str, string4 == null ? "" : string4, com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX, string2);
                String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                String str2 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126832o;
                String strValueOf = String.valueOf(kc.a());
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("TopicId", "");
                    jSONObject.put("TopicName", "");
                } catch (Throwable unused) {
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.HotSearchInfoDialog", "report21875 sessionId:" + strYa + " contextId:" + str2 + " commentScene:59 action:1 eid:link_miniprogram udf_kv:" + jSONObject, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21875, strYa, str2, 59, 1, strValueOf, "link_miniprogram", jSONObject.toString());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderHotSearchInfoDialog$initDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
