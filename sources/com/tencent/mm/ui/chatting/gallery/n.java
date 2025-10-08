package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import com.tencent.mm.platformtools.ExportFileUtil;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final n f189141d = new n();

    public n() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        String filename = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(filename, "filename");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.C2CThumbVideoDownloader", "downloader[" + jLongValue + "] download end, filename=" + filename + ",result=" + zBooleanValue, null);
        if (zBooleanValue && o.f189202a.a(jLongValue)) {
            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            l lVar = new l(filename);
            m mVar = m.f189108a;
            ((m70.g) b0Var).getClass();
            ExportFileUtil.e(context, lVar, mVar);
        }
        o oVar = o.f189202a;
        o.f189205d.remove(Long.valueOf(jLongValue));
        oVar.c(jLongValue);
        return oh5.f0.f319900a;
    }
}
