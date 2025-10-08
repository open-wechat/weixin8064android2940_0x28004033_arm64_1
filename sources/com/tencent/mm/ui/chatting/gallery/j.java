package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import com.tencent.mm.platformtools.ExportFileUtil;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public static final j f189042d = new j();

    public j() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        String filename = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(filename, "filename");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.C2COriginVideoDownloaderCache", "downloader[" + jLongValue + "] download end, filename=" + filename + ",result=" + zBooleanValue, null);
        if (zBooleanValue && k.f189055a.b(jLongValue)) {
            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            h hVar = new h(filename, jLongValue);
            i iVar = i.f189011a;
            ((m70.g) b0Var).getClass();
            ExportFileUtil.e(context, hVar, iVar);
        }
        k kVar = k.f189055a;
        k.f189057c.remove(Long.valueOf(jLongValue));
        return oh5.f0.f319900a;
    }
}
