package go0;

import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.sdk.platformtools.m2;
import wk.v;
import wk.w;

/* loaded from: classes15.dex */
public class o {

    /* renamed from: b */
    public final k f254788b;

    /* renamed from: c */
    public final int f254789c;

    /* renamed from: d */
    public final int f254790d;

    /* renamed from: e */
    public final int f254791e;

    /* renamed from: f */
    public final int f254792f;

    /* renamed from: h */
    public n f254794h;

    /* renamed from: i */
    public a f254795i;

    /* renamed from: a */
    public w f254787a = null;

    /* renamed from: g */
    public long f254793g = 0;

    /* renamed from: j */
    public final v f254796j = new m(this);

    public o(k kVar) {
        kVar = kVar == null ? new k() : kVar;
        this.f254789c = kVar.f254777b;
        this.f254790d = kVar.f254778c;
        this.f254791e = kVar.f254782g;
        this.f254792f = kVar.f254784i;
        this.f254788b = kVar;
    }

    public boolean a() {
        m2.j("MicroMsg.Record.MJAudioRecorder", j3.NAME, null);
        w wVar = this.f254787a;
        boolean zL = wVar != null ? wVar.l() : false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f254793g -= jCurrentTimeMillis;
        m2.j("MicroMsg.Record.MJAudioRecorder", "stop time ticket:%d, costTimeInMs:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.f254793g));
        return zL;
    }
}
