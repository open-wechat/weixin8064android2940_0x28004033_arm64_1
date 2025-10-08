package com.tencent.mm.plugin.magicbrush;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import java.util.Locale;
import org.json.JSONArray;

@cv4.b
/* loaded from: classes8.dex */
public final class l6 extends bv4.w implements i4 {
    public LinkedList aa(String bizName, String module) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(module, "module");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPermissionConfig", "getPerMissionBlackList biz:%s,module:%s", bizName, module);
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.o.f(locale, "getDefault(...)");
        String lowerCase = bizName.toLowerCase(locale);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        bv4.m mVarC = bv4.n0.c(j4.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        com.tencent.mm.plugin.appbrand.appstorage.t1 t1VarB = j4.R8((j4) mVarC, "MagicPermissionConfig", null, 2, null).b();
        String str = "/" + module + '/' + lowerCase + "/blacklist.json";
        LinkedList linkedList = new LinkedList();
        zc1.e0 e0Var = new zc1.e0();
        com.tencent.mm.plugin.appbrand.appstorage.i1 file = t1VarB.readFile("/" + module + "/blacklist.json", e0Var);
        kotlin.jvm.internal.o.f(file, "readFile(...)");
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var = com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
        if (file == i1Var) {
            byte[] bArrA = zc1.h.a((ByteBuffer) e0Var.f443487a);
            kotlin.jvm.internal.o.f(bArrA, "arrayOfByteBuffer(...)");
            Charset UTF_8 = StandardCharsets.UTF_8;
            kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
            JSONArray jSONArray = new JSONArray(new String(bArrA, UTF_8));
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                String string = jSONArray.getString(i16);
                linkedList.add(string);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPermissionConfig", "global black bizName %s jsapi:%s", bizName, string);
            }
        }
        com.tencent.mm.plugin.appbrand.appstorage.i1 file2 = t1VarB.readFile(str, e0Var);
        kotlin.jvm.internal.o.f(file2, "readFile(...)");
        if (file2 == i1Var) {
            byte[] bArrA2 = zc1.h.a((ByteBuffer) e0Var.f443487a);
            kotlin.jvm.internal.o.f(bArrA2, "arrayOfByteBuffer(...)");
            Charset UTF_82 = StandardCharsets.UTF_8;
            kotlin.jvm.internal.o.f(UTF_82, "UTF_8");
            JSONArray jSONArray2 = new JSONArray(new String(bArrA2, UTF_82));
            int length2 = jSONArray2.length();
            for (int i17 = 0; i17 < length2; i17++) {
                String string2 = jSONArray2.getString(i17);
                if (!linkedList.contains(string2)) {
                    linkedList.add(string2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPermissionConfig", "biz black bizName %s jsapi:%s", bizName, string2);
                }
            }
        }
        return linkedList;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        ((t6) ((j4) bv4.n0.c(j4.class))).Ia("MagicPermissionConfig", k6.f139314a);
    }
}
