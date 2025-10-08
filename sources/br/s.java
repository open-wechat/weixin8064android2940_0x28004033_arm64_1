package br;

import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import vj.m9;
import vj.v7;

@cv4.b
/* loaded from: classes4.dex */
public final class s extends bv4.w implements v7 {
    public String aa(m9 parseSource, String tag) {
        kotlin.jvm.internal.o.g(parseSource, "parseSource");
        kotlin.jvm.internal.o.g(tag, "tag");
        r7 r7Var = q7.f199827a;
        r6 r6VarI0 = vj0.b.i0("LivePhoto");
        int iOrdinal = parseSource.ordinal();
        String str = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? "" : "sns_mj_template_" : "sns_publish_ui_" : "gallery_";
        StringBuilder sb6 = new StringBuilder();
        sb6.append(r6VarI0.o());
        sb6.append('/');
        sb6.append(str);
        byte[] bytes = (tag + System.currentTimeMillis()).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        return sb6.toString();
    }
}
