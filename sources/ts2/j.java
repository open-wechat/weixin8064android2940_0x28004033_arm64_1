package ts2;

import com.tencent.mm.autogen.mmdata.rpt.KFContactSessionSearchLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import rj.v;

/* loaded from: classes9.dex */
public final class j {

    /* renamed from: a */
    public static final j f366822a = new j();

    /* renamed from: b */
    public static long f366823b = 0;

    /* renamed from: c */
    public static String f366824c = "";

    /* renamed from: d */
    public static String f366825d = "";

    /* renamed from: e */
    public static long f366826e;

    public final void a(long j16) {
        f366823b = j16;
        f366824c = v.a(j1.b().h()) + '_' + System.currentTimeMillis();
        f366825d = "";
        f366826e = 0L;
        KFContactSessionSearchLogStruct kFContactSessionSearchLogStruct = new KFContactSessionSearchLogStruct();
        kFContactSessionSearchLogStruct.q(f366824c);
        kFContactSessionSearchLogStruct.f55709d = 1L;
        kFContactSessionSearchLogStruct.f55710e = j16;
        kFContactSessionSearchLogStruct.k();
        m2.j("MicroMsg.FTSKefuBoxReporter", "report 29105 " + kFContactSessionSearchLogStruct.m(), null);
    }
}
