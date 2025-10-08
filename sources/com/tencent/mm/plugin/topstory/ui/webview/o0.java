package com.tencent.mm.plugin.topstory.ui.webview;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.km3;
import wq4.vs3;

/* loaded from: classes6.dex */
public class o0 implements sj1.z {

    /* renamed from: a, reason: collision with root package name */
    public final String f165266a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f165267b;

    public o0(l lVar, String str) {
        this.f165267b = lVar;
        this.f165266a = str;
    }

    @Override // sj1.z
    public boolean a(TransferRequestInfo transferRequestInfo) {
        return false;
    }

    @Override // sj1.z
    public void b(TransferResultInfo transferResultInfo) throws JSONException {
        vs3 vs3Var = transferResultInfo.f88509f;
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "TopStoryTransferRequestResultCallback.onResult errCode: %s errMsg: %s, response: %s", Integer.valueOf(transferResultInfo.f88507d), transferResultInfo.f88508e, vs3Var);
        JSONObject jSONObject = new JSONObject();
        ((vk1.m) ((sj1.y) j1.s(sj1.y.class))).getClass();
        jSONObject.put("h5auth", transferResultInfo.f88510g ? 1 : 0);
        jSONObject.put("retry", transferResultInfo.f88511h ? 1 : 0);
        try {
            jSONObject.put("objectid", this.f165266a);
        } catch (Exception unused) {
        }
        l lVar = this.f165267b;
        try {
            if (vs3Var == null) {
                b.a(lVar, "onExtTransferReady", lVar.f().toString());
                return;
            }
            if (x8.K0(vs3Var.f412796f)) {
                jSONObject.put("result", "");
            } else {
                jSONObject.put("result", vs3Var.f412796f);
            }
            LinkedList linkedList = vs3Var.f412797g;
            if (linkedList != null && linkedList.size() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                Iterator it = vs3Var.f412797g.iterator();
                while (it.hasNext()) {
                    km3 km3Var = (km3) it.next();
                    if (!x8.K0(km3Var.f403255d)) {
                        try {
                            jSONObject2.put(km3Var.f403255d, km3Var.f403256e);
                        } catch (JSONException unused2) {
                        }
                    }
                }
                jSONObject.put("header", jSONObject2);
            }
            jSONObject.put("ret", vs3Var.f412794d);
            b.a(lVar, "onExtTransferReady", jSONObject.toString());
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "onResult", new Object[0]);
            b.a(lVar, "onExtTransferReady", lVar.f().toString());
        }
    }
}
