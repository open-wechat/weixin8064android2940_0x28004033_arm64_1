package com.tencent.mm.plugin.appbrand.appcache;

import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class n6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f71289d;

    /* renamed from: e */
    public final /* synthetic */ boolean f71290e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f71290e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n6(this.f71290e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.vfs.r6[] r6VarArr;
        int i16;
        kotlinx.coroutines.q2 q2Var;
        com.tencent.mm.vfs.r6[] r6VarArr2;
        String strA;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f71289d;
        try {
            if (i17 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f71290e) {
                    l3.f71249a.run();
                }
                String strD = m8.d();
                z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                LinkedList linkedList3 = new LinkedList();
                com.tencent.mm.vfs.r6[] r6VarArrB = m8.b();
                com.tencent.mm.vfs.r6[] r6VarArrE = new com.tencent.mm.vfs.r6(strD).E();
                if (r6VarArrB != null) {
                    if (r6VarArrE == null) {
                        r6VarArrE = new com.tencent.mm.vfs.r6[0];
                    }
                    r6VarArr = (com.tencent.mm.vfs.r6[]) ph5.v.y(r6VarArrB, r6VarArrE);
                } else {
                    r6VarArr = null;
                }
                if (r6VarArr == null) {
                    r6VarArr = new com.tencent.mm.vfs.r6[0];
                }
                int length = r6VarArr.length;
                int i18 = 0;
                while (i18 < length) {
                    String strO = r6VarArr[i18].o();
                    kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                    w8 w8VarO = z9VarGa.o(strO);
                    o6 o6Var = o6.f71308a;
                    if (w8VarO != null) {
                        linkedList2.add(o6.a(o6Var, new String[]{w8VarO.field_appId, String.valueOf(w8VarO.field_debugType), String.valueOf(w8VarO.field_version), strO, String.valueOf(com.tencent.mm.vfs.w6.l(strO))}));
                    }
                    WxaCommonLibRecord wxaCommonLibRecordI = h7.f71173a.i(strO);
                    if (wxaCommonLibRecordI != null) {
                        String[] strArr = new String[6];
                        strArr[0] = "@LibraryAppId";
                        strArr[1] = String.valueOf(wxaCommonLibRecordI.f71018e);
                        strArr[2] = String.valueOf(wxaCommonLibRecordI.f71017d);
                        strArr[3] = strO;
                        strArr[4] = String.valueOf(com.tencent.mm.vfs.w6.l(strO));
                        List list = wxaCommonLibRecordI.f71026p;
                        if (list != null) {
                            r6VarArr2 = r6VarArr;
                            strA = com.tencent.mm.sdk.platformtools.f2.a(list, ",");
                        } else {
                            r6VarArr2 = r6VarArr;
                            strA = "";
                        }
                        strArr[5] = strA;
                        linkedList.add(o6.a(o6Var, strArr));
                    } else {
                        r6VarArr2 = r6VarArr;
                    }
                    if (w8VarO == null && wxaCommonLibRecordI == null) {
                        linkedList3.add(o6.a(o6Var, new String[]{strO, String.valueOf(com.tencent.mm.vfs.w6.l(strO))}));
                    }
                    i18++;
                    r6VarArr = r6VarArr2;
                }
                int[] iArrO = h7.f71173a.o(true);
                if (iArrO == null) {
                    i16 = 0;
                    iArrO = new int[0];
                } else {
                    i16 = 0;
                }
                z9.f71694g = i16;
                int[] iArrD = z9VarGa.D("@LibraryAppId", i16);
                if (iArrD == null) {
                    iArrD = new int[i16];
                }
                z9.f71694g = true;
                StringBuilder sb6 = new StringBuilder();
                sb6.append("###PKGTRACKED");
                sb6.append('(');
                sb6.append(String.valueOf(linkedList2.size()));
                sb6.append(')');
                sb6.append('\n');
                sb6.append("| appId | versionType | appVersion | path | size |");
                sb6.append('\n');
                sb6.append("| ----- | ----------- | ---------- | ---- | ---- |");
                sb6.append('\n');
                Iterator it = linkedList2.iterator();
                while (it.hasNext()) {
                    sb6.append((String) it.next());
                    sb6.append('\n');
                }
                sb6.append('\n');
                sb6.append("###COMMONLIBTRACKED");
                sb6.append('(');
                sb6.append(String.valueOf(linkedList2.size()));
                sb6.append(')');
                sb6.append('\n');
                sb6.append("| appId | versionType | appVersion | path | size | uinList |");
                sb6.append('\n');
                sb6.append("| ----- | ----------- | ---------- | ---- | ---- | ------- |");
                sb6.append('\n');
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    sb6.append((String) it5.next());
                    sb6.append('\n');
                }
                sb6.append('\n');
                sb6.append("###UNTRACKED");
                sb6.append('(');
                sb6.append(String.valueOf(linkedList3.size()));
                sb6.append(')');
                sb6.append('\n');
                sb6.append("| path | size |");
                sb6.append('\n');
                sb6.append("| ---- | ---- |");
                sb6.append('\n');
                Iterator it6 = linkedList3.iterator();
                while (it6.hasNext()) {
                    sb6.append((String) it6.next());
                    sb6.append('\n');
                }
                sb6.append('\n');
                sb6.append("###KVCommonLibRecordVersionList");
                String string = Arrays.toString(iArrO);
                kotlin.jvm.internal.o.f(string, "toString(...)");
                sb6.append(string);
                sb6.append('\n');
                sb6.append("###DBCommonLibRecordVersionList");
                String string2 = Arrays.toString(iArrD);
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                sb6.append(string2);
                sb6.append('\n');
                File externalCacheDir = com.tencent.mm.sdk.platformtools.a3.f181960a.getExternalCacheDir();
                kotlin.jvm.internal.o.d(externalCacheDir);
                String strA2 = wm5.c.a(externalCacheDir.getAbsolutePath(), "dump_wxapkgs.md");
                String string3 = sb6.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                Charset UTF_8 = StandardCharsets.UTF_8;
                kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
                byte[] bytes = string3.getBytes(UTF_8);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                com.tencent.mm.vfs.w6.T(strA2, bytes, 0, bytes.length);
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                q2Var = null;
                m6 m6Var = new m6(null);
                this.f71289d = 1;
                if (kotlinx.coroutines.l.g(f3Var, m6Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i17 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                q2Var = null;
            }
            o6.f71309b = q2Var;
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            o6.f71309b = null;
            throw th6;
        }
    }
}
