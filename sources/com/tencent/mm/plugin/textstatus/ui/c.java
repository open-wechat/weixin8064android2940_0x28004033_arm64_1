package com.tencent.mm.plugin.textstatus.ui;

import android.text.TextUtils;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public abstract class c {
    public static final boolean a(String username, s44.o0 o0Var, b64.f fVar) {
        kotlin.jvm.internal.o.g(username, "username");
        if (com.tencent.mm.vfs.w6.k(p64.n.f325388a.g("thumb", fVar != null ? fVar.field_StatusID : null, fVar != null ? fVar.field_MediaThumbUrl : null))) {
            return true;
        }
        return !c(fVar, o0Var);
    }

    public static final boolean b(e64.o0 o0Var, e64.o0 o0Var2) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        if (o0Var2 == null || !kotlin.jvm.internal.o.b(n54.a.d(o0Var), n54.a.d(o0Var2))) {
            return false;
        }
        LinkedList linkedList = o0Var2.f219266g;
        if (linkedList != null && n54.f.b(linkedList, o0Var.f219266g)) {
            return n54.f.b(n54.a.b(o0Var2), n54.a.b(o0Var));
        }
        return false;
    }

    public static final boolean c(b64.f fVar, s44.o0 o0Var) {
        if (o0Var != null && o0Var.j()) {
            return false;
        }
        return fVar != null && TextUtils.isEmpty(fVar.field_MediaThumbUrl);
    }

    public static final boolean d(b64.f fVar, s44.o0 o0Var) {
        String str = fVar != null ? fVar.field_UserName : null;
        if (str == null) {
            str = "";
        }
        return !a(str, o0Var, fVar);
    }
}
