package com.tencent.mm.plugin.sight.base;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.vfs.w6;
import java.util.HashSet;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f152658a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f152659b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public static final u2 f152660c = new u2(30);

    public final b a(String path) {
        o.g(path, "path");
        u2 u2Var = f152660c;
        b bVar = (b) u2Var.get(path);
        if (bVar != null) {
            return bVar;
        }
        if (!w6.k(path)) {
            m2.j("SightUtilCacheWrapper", "read media info error, file not exists:" + path + '.', null);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        b bVarC = e.c(path, true);
        if (bVarC == null) {
            m2.j("SightUtilCacheWrapper", "read media info with ffmpeg error, path:" + path + '.', null);
            return null;
        }
        m2.j("SightUtilCacheWrapper", "read media info with ffmpeg success, path:" + path + " mediaInfo:" + bVarC + " cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", update cache", null);
        u2Var.put(path, bVarC);
        return bVarC;
    }
}
