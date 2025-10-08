package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes.dex */
public final class o0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f176278d = new o0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        boolean z16;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get("md5");
        Object[] objArr = null;
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = msg.f247333a.get("opType");
        Object obj3 = msg.f247333a.get("imageDataString");
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = msg.f247333a.get("emojiInfoBuf");
        String str3 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = msg.f247333a.get("operationScene");
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1(obj5 instanceof String ? (String) obj5 : null, 0);
        Object obj6 = msg.f247333a.get("showDesignerEntry");
        Boolean bool = obj6 instanceof Boolean ? (Boolean) obj6 : null;
        Object obj7 = msg.f247333a.get("liteAppId");
        String str4 = obj7 instanceof String ? (String) obj7 : null;
        Object obj8 = msg.f247333a.get("liteAppUuid");
        Long l16 = obj8 instanceof Long ? (Long) obj8 : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiEmoticonAPICollection", "handleMsg: md5:" + str + ", opType:" + obj2 + ", imageDataString:" + str2 + ", emojiInfoBuf:" + str3, null);
        gj4.g gVar = env.f247399d;
        if (str == null || obj2 == null) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail_missing arguments", null);
            return true;
        }
        com.tencent.mm.feature.emoji.api.o6 o6Var = (com.tencent.mm.feature.emoji.api.o6) bv4.n0.c(com.tencent.mm.feature.emoji.api.o6.class);
        if (str2 != null) {
            com.tencent.mm.feature.emoji.r3 r3Var = (com.tencent.mm.feature.emoji.r3) o6Var;
            r3Var.getClass();
            EmojiInfo emojiInfoY = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().y(str);
            if (emojiInfoY == null) {
                emojiInfoY = new EmojiInfo();
                emojiInfoY.field_md5 = str;
            }
            String strX0 = emojiInfoY.X0();
            if (com.tencent.mm.vfs.w6.k(strX0)) {
                z16 = true;
            } else {
                byte[] bArrDecode = Base64.decode(str2, 2);
                String strB = com.tencent.mm.sdk.platformtools.z2.b(bArrDecode);
                if (kotlin.jvm.internal.o.b(str, strB)) {
                    com.tencent.mm.vfs.w6.S(strX0, bArrDecode);
                    z16 = true;
                    objArr = null;
                } else {
                    objArr = null;
                    com.tencent.mm.sdk.platformtools.m2.j(r3Var.f62610d, "saveToFile: md5 mismatch, " + str + ", " + strB, null);
                    z16 = false;
                }
            }
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiEmoticonAPICollection", "handleMsg: saveToFile failed", objArr);
                gVar.c(msg.f247558c, msg.f247564i + ":fail_missing arguments", null);
                return true;
            }
        }
        if (kotlin.jvm.internal.o.b(obj2, "0")) {
            ((com.tencent.mm.feature.emoji.r3) o6Var).Ra(env.f247396a, str, str3, null, false);
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
            return true;
        }
        if (kotlin.jvm.internal.o.b(obj2, "1")) {
            Context context = env.f247396a;
            com.tencent.mm.feature.emoji.r3 r3Var2 = (com.tencent.mm.feature.emoji.r3) o6Var;
            r3Var2.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.sdk.platformtools.m2.j(r3Var2.f62610d, "showBottomSheet: ".concat(str), null);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            i1Var.f198461i = com.tencent.mm.feature.emoji.c3.f62386d;
            i1Var.f198469q = new com.tencent.mm.feature.emoji.d3(r3Var2, str, iD1, context);
            i1Var.u();
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
            return true;
        }
        if (kotlin.jvm.internal.o.b(obj2, "2")) {
            ah0.v.V(new n0(o6Var, env, str, str3, iD1, str4, l16, bool));
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
            return true;
        }
        if (!kotlin.jvm.internal.o.b(obj2, "3")) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail_missing arguments", null);
            return true;
        }
        Object obj9 = msg.f247333a.get("silentAction");
        if (kotlin.jvm.internal.o.b(obj9, "0")) {
            ((com.tencent.mm.feature.emoji.r3) o6Var).Pa(env.f247396a, str, str3);
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
            return true;
        }
        if (!kotlin.jvm.internal.o.b(obj9, "1")) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail_missing arguments", null);
            return true;
        }
        if (((com.tencent.mm.feature.emoji.r3) o6Var).aa(env.f247396a, str, str3, iD1, false)) {
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
            return true;
        }
        gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 470;
    }

    @Override // gj4.q2
    public String c() {
        return "emoticonAPICollection";
    }
}
