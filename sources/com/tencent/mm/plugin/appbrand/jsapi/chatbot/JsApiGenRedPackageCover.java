package com.tencent.mm.plugin.appbrand.jsapi.chatbot;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import bv4.n0;
import bw.d0;
import bw.m1;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.n2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import f51.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import u41.g;
import wk5.i0;
import zc1.e0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/chatbot/JsApiGenRedPackageCover;", "Lcom/tencent/mm/plugin/appbrand/jsapi/f;", "Lcom/tencent/mm/plugin/appbrand/jsapi/l;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public class JsApiGenRedPackageCover extends f {
    private static final int CTRL_INDEX = 1466;
    private static final String NAME = "genRedPackageCover";

    /* renamed from: g */
    public static final d f75746g = new d(-1, "fail:reject");

    /* renamed from: h */
    public static final d f75747h = new d(-2, "fail:file not exist");

    /* renamed from: i */
    public static final d f75748i = new d(-3, "ok");

    /* renamed from: m */
    public static final d f75749m = new d(-4, "fail:undefined username");

    /* renamed from: n */
    public static final d f75750n = new d(-5, "fail:undefined jumptype");

    /* renamed from: o */
    public static final d f75751o = new d(-6, "fail:fetch album fail");

    public static final String D(JsApiGenRedPackageCover jsApiGenRedPackageCover, l lVar, String str) {
        String str2;
        jsApiGenRedPackageCover.getClass();
        if (!a3.m() || i0.w(str, "wxfile://", false)) {
            return str;
        }
        e0 e0Var = new e0();
        t1 fileSystem = lVar.getFileSystem();
        o.d(fileSystem);
        i1 i1VarCreateTempFileFrom = fileSystem.createTempFileFrom(new r6(z7.a(str)), "", false, e0Var);
        o.f(i1VarCreateTempFileFrom, "createTempFileFrom(...)");
        if (i1VarCreateTempFileFrom != i1.OK || TextUtils.isEmpty((CharSequence) e0Var.f443487a)) {
            m2.e("MicroMsg.JsApiGenRedPackageCover", "[-] fail to generate path with wxfile scheme. '%s','%s'", str, i1VarCreateTempFileFrom);
            str2 = null;
        } else {
            str2 = (String) e0Var.f443487a;
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void E(com.tencent.mm.plugin.appbrand.jsapi.chatbot.JsApiGenRedPackageCover r7, com.tencent.mm.plugin.appbrand.jsapi.l r8, int r9, java.util.Map r10) {
        /*
            r7.getClass()
            kotlin.jvm.internal.l0 r0 = new kotlin.jvm.internal.l0
            r1 = 2
            r0.<init>(r1)
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            oh5.l r3 = new oh5.l
            java.lang.String r4 = "errCode"
            r3.<init>(r4, r2)
            r0.a(r3)
            if (r10 == 0) goto L52
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r10.size()
            r3.<init>(r4)
            java.util.Set r10 = r10.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L2b:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L48
            java.lang.Object r4 = r10.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            oh5.l r6 = new oh5.l
            r6.<init>(r5, r4)
            r3.add(r6)
            goto L2b
        L48:
            oh5.l[] r10 = new oh5.l[r1]
            java.lang.Object[] r10 = r3.toArray(r10)
            oh5.l[] r10 = (oh5.l[]) r10
            if (r10 != 0) goto L54
        L52:
            oh5.l[] r10 = new oh5.l[r1]
        L54:
            r0.b(r10)
            int r10 = r0.c()
            oh5.l[] r10 = new oh5.l[r10]
            java.lang.Object[] r10 = r0.d(r10)
            oh5.l[] r10 = (oh5.l[]) r10
            java.util.Map r10 = ph5.c1.j(r10)
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r0 = r10 instanceof java.util.HashMap
            if (r0 == 0) goto L6e
            goto L74
        L6e:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r10)
            r10 = r0
        L74:
            java.lang.String r0 = "errno"
            r10.put(r0, r2)
            java.lang.String r0 = "ok"
            java.lang.String r7 = r7.t(r0, r10)
            r8.a(r9, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.chatbot.JsApiGenRedPackageCover.E(com.tencent.mm.plugin.appbrand.jsapi.chatbot.JsApiGenRedPackageCover, com.tencent.mm.plugin.appbrand.jsapi.l, int, java.util.Map):void");
    }

    public static /* synthetic */ void H(JsApiGenRedPackageCover jsApiGenRedPackageCover, l lVar, int i16, d dVar, String str, int i17, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: responseError");
        }
        if ((i17 & 8) != 0) {
            str = null;
        }
        jsApiGenRedPackageCover.G(lVar, i16, dVar, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0040  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r12, org.json.JSONObject r13, int r14) throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.String r0 = "[-] fail to get field value."
            java.lang.String r1 = "MicroMsg.JsApiGenRedPackageCover"
            java.lang.String r2 = "[+] JsApiGenRedPackageCover invoked."
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            if (r12 != 0) goto L12
            java.lang.String r12 = "[-] env is null."
            com.tencent.mm.sdk.platformtools.m2.e(r1, r12, r3)
            return
        L12:
            f51.d r2 = f51.f.f225952g
            if (r13 != 0) goto L21
            java.lang.String r13 = "[-] data is null."
            com.tencent.mm.sdk.platformtools.m2.e(r1, r13, r3)
            java.lang.String r13 = "data is null."
            r11.G(r12, r14, r2, r13)
            return
        L21:
            r4 = 0
            java.lang.String r5 = "jumpType"
            int r5 = r13.getInt(r5)     // Catch: org.json.JSONException -> Lbf
            java.lang.String r6 = "username"
            java.lang.String r13 = r13.getString(r6)     // Catch: org.json.JSONException -> Lb3
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.o.f(r13, r6)     // Catch: org.json.JSONException -> Lb3
            java.lang.String r6 = "weixinintell_yb"
            boolean r6 = kotlin.jvm.internal.o.b(r13, r6)     // Catch: org.json.JSONException -> Lb3
            java.lang.String r7 = "wxid_wi_1d142z0zdj03"
            if (r6 == 0) goto L42
        L40:
            r13 = r7
            goto L4c
        L42:
            java.lang.String r6 = "wxid_ai_31zbeyiafl2"
            boolean r0 = kotlin.jvm.internal.o.b(r13, r6)     // Catch: org.json.JSONException -> Lb3
            if (r0 == 0) goto L4c
            goto L40
        L4c:
            r0 = 1
            if (r5 != r0) goto L6a
            r11.F(r12, r13, r14)     // Catch: java.lang.Throwable -> L53
            goto Lb2
        L53:
            r13 = move-exception
            java.lang.String r0 = "[-] Fail to open chatting ui."
            java.lang.Object[] r2 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r13, r0, r2)
            f51.d r0 = f51.f.f225949d
            java.lang.String r13 = r13.getMessage()
            if (r13 != 0) goto L66
            java.lang.String r13 = "unexpected error"
        L66:
            r11.G(r12, r14, r0, r13)
            goto Lb2
        L6a:
            r13 = 2
            if (r5 != r13) goto L95
            java.lang.Class<qr.a1> r13 = qr.a1.class
            bv4.m r13 = bv4.n0.c(r13)
            qr.a1 r13 = (qr.a1) r13
            android.content.Context r1 = r12.getF139119d()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            u41.e r2 = new u41.e
            r2.<init>(r11, r12, r14)
            com.tencent.mm.pluginsdk.ui.chat.c8 r13 = (com.tencent.mm.pluginsdk.ui.chat.c8) r13
            r13.getClass()
            rd5.u0 r12 = rd5.t0.f344539d
            com.tencent.mm.pluginsdk.ui.chat.b8 r14 = new com.tencent.mm.pluginsdk.ui.chat.b8
            r14.<init>(r2, r13, r1, r0)
            rd5.t0 r12 = (rd5.t0) r12
            r12.p(r14)
            goto Lb2
        L95:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "[-] invalid value of 'jumpType': "
            r13.<init>(r0)
            r13.append(r5)
            java.lang.String r13 = r13.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r13, r3)
            f51.d r7 = com.tencent.mm.plugin.appbrand.jsapi.chatbot.JsApiGenRedPackageCover.f75750n
            r8 = 0
            r9 = 8
            r10 = 0
            r4 = r11
            r5 = r12
            r6 = r14
            H(r4, r5, r6, r7, r8, r9, r10)
        Lb2:
            return
        Lb3:
            r13 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r13, r0, r3)
            java.lang.String r13 = "can not get value of field 'username'"
            r11.G(r12, r14, r2, r13)
            return
        Lbf:
            r13 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r13, r0, r3)
            java.lang.String r13 = "can not get value of field 'jumpType'"
            r11.G(r12, r14, r2, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.chatbot.JsApiGenRedPackageCover.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }

    public final void F(l lVar, String str, int i16) {
        Context contextN;
        m1 m1Var = (m1) n0.c(m1.class);
        h0 h0Var = new h0();
        Context contextS = lVar.s();
        h0Var.f292782d = contextS;
        if (!(contextS instanceof Activity) && (contextN = x.INSTANCE.n()) != null) {
            h0Var.f292782d = contextN;
        }
        String strA = n2.a(str);
        ((d0) m1Var).Fa((Context) h0Var.f292782d, str, 1, strA, new g(this, lVar, i16, strA, m1Var, h0Var, str));
    }

    public final void G(l lVar, int i16, d dVar, String str) throws JSONException {
        if (o.b(dVar, f51.f.f225946a)) {
            throw new IllegalArgumentException("Please use responseOK() to notify successful.");
        }
        if (str != null && !o.b(str, "cancel") && !i0.w(str, "fail", false)) {
            str = "fail:".concat(str);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", dVar.f225937a);
        lVar.a(i16, q(str, dVar, jSONObject));
    }
}
