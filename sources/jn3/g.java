package jn3;

import com.tencent.mm.plugin.scanner.model.b1;
import com.tencent.mm.plugin.scanner.model.h1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class g {

    /* renamed from: j */
    public static final g f281459j = new g();

    /* renamed from: a */
    public final Object f281460a = new Object();

    /* renamed from: b */
    public final Object f281461b = new Object();

    /* renamed from: c */
    public long f281462c;

    /* renamed from: d */
    public boolean f281463d;

    /* renamed from: e */
    public boolean f281464e;

    /* renamed from: f */
    public final Map f281465f;

    /* renamed from: g */
    public d f281466g;

    /* renamed from: h */
    public int f281467h;

    /* renamed from: i */
    public int f281468i;

    public g() {
        b1 b1Var = b1.f149490d;
        this.f281465f = new HashMap();
        this.f281467h = 0;
        this.f281468i = 0;
    }

    public static void a(g gVar) {
        if (!((HashMap) gVar.f281465f).isEmpty()) {
            long j16 = gVar.f281462c;
            if (j16 != 0) {
                m2.j("MicroMsg.AiScanImageDecodeQueueNew", "%d decode hit cache", Long.valueOf(j16));
                h1.m(new e(gVar, gVar.f281462c));
                return;
            }
        }
        d dVar = gVar.f281466g;
        if (dVar != null) {
            dVar.a(gVar.f281462c, 0L);
        }
    }
}
