package com.tencent.mm.vfs;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.Map;

/* loaded from: classes10.dex */
public final class h0 implements v5 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0 f199650a = new h0();

    @Override // com.tencent.mm.vfs.v5
    public final void a(String id6, FileSystem fileSystem, int i16, Map p16) {
        String str;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(fileSystem, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g(p16, "p");
        Object obj = p16.get("op");
        String strValueOf = (String) j0.f199695b.get(obj);
        if (strValueOf == null) {
            strValueOf = String.valueOf(obj);
        }
        Object obj2 = p16.get("result");
        String strValueOf2 = (String) j0.f199696c.get(obj2);
        if (strValueOf2 == null) {
            strValueOf2 = String.valueOf(obj2);
        }
        Object obj3 = p16.get(ConstantsKinda.INTENT_LITEAPP_PATH);
        Object obj4 = p16.get("targetFS");
        Object obj5 = p16.get("targetPath");
        if (obj4 == null) {
            str = "[" + id6 + "] (" + strValueOf + ") " + obj3 + " : " + strValueOf2;
        } else {
            str = "[" + id6 + "] (" + strValueOf + ") " + obj3 + " -> " + obj5 + '(' + obj4 + ") : " + strValueOf2;
        }
        if (!kotlin.jvm.internal.o.b(p16.get("result"), 2)) {
            com.tencent.mm.sdk.platformtools.m2.j("VFS.AccessLog", str, null);
            return;
        }
        AssertionError assertionError = new AssertionError("Operation rejected: " + str);
        if (!i0.f199675a) {
            if (vs4.c.a()) {
                throw assertionError;
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (e8.i("vfs_db_protect_assert") > 0) {
            throw assertionError;
        }
        com.tencent.mm.sdk.platformtools.m2.n("VFS.AccessLog", assertionError, "", new Object[0]);
    }
}
