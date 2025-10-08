package l03;

import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;
import com.tencent.mm.sdk.platformtools.m2;
import wk.w;

/* loaded from: classes15.dex */
public class e {

    /* renamed from: b */
    public final RecordParam f295011b;

    /* renamed from: c */
    public final int f295012c;

    /* renamed from: d */
    public final int f295013d;

    /* renamed from: f */
    public d f295015f;

    /* renamed from: g */
    public final int f295016g;

    /* renamed from: a */
    public w f295010a = null;

    /* renamed from: e */
    public long f295014e = 0;

    /* renamed from: h */
    public final wk.v f295017h = new c(this);

    public e(RecordParam recordParam) {
        this.f295012c = 0;
        this.f295013d = 0;
        this.f295016g = -1;
        recordParam = recordParam == null ? new RecordParam() : recordParam;
        this.f295012c = recordParam.f80892e;
        this.f295013d = recordParam.f80893f;
        this.f295016g = recordParam.f80897m;
        this.f295011b = recordParam;
    }

    public boolean a() {
        m2.j("MicroMsg.LiteAppRecorder", "LiteApp stopRecord", null);
        w wVar = this.f295010a;
        boolean zL = wVar != null ? wVar.l() : false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f295014e -= jCurrentTimeMillis;
        m2.j("MicroMsg.LiteAppRecorder", "LiteApp stop time ticket:%d, costTimeInMs:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.f295014e));
        return zL;
    }
}
