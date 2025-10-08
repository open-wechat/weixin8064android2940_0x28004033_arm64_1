package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import com.tencent.mm.repairer.config.yuanbao.RepairerConfigYuanBaoSupportFileExt;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes6.dex */
public final class u3 {

    /* renamed from: a, reason: collision with root package name */
    public static final u3 f179165a = new u3();

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f179166b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public static final Set f179167c = ph5.z.y0(new String[]{"xls", "xlsx", "csv", "doc", "docx", "ppt", "pptx", "pdf", "bat", "c", "cpp", "cs", "css", "go", "h", "hpp", "ini", "java", "js", "json", "log", "lua", "md", "php", "pl", "py", "rb", "sh", "sql", "swift", "tex", "toml", "vue", "yaml", "yml", "xml", "html", "jpg", "png"});

    public final boolean a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.YuanBaoHelper", e16, "YuanBaoHelper install detect fail ", new Object[0]);
        }
        return context.getPackageManager().getPackageInfo("com.tencent.hunyuan.app.chat", 0) != null;
    }

    public final boolean b(String str) {
        HashSet hashSet = f179166b;
        if (hashSet.isEmpty()) {
            String strDb = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Db(new RepairerConfigYuanBaoSupportFileExt());
            if (strDb != null) {
                Iterator it = wk5.n0.b0(strDb, new String[]{"/"}, false, 0, 6, null).iterator();
                while (it.hasNext()) {
                    String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                    hashSet.add(lowerCase);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.YuanBaoHelper", "SupportExtSet: ".concat(ph5.n0.e0(hashSet, ",", null, null, 0, null, null, 62, null)), null);
            if (hashSet.isEmpty()) {
                hashSet.addAll(f179167c);
            }
        }
        if (str == null) {
            return false;
        }
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase2, "toLowerCase(...)");
        return hashSet.contains(lowerCase2);
    }
}
