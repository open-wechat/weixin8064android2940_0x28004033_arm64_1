package ca1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class e2 {

    /* renamed from: a */
    public String f21134a;

    /* renamed from: b */
    public String f21135b;

    /* renamed from: c */
    public int f21136c;

    /* renamed from: d */
    public long f21137d;

    /* renamed from: e */
    public int f21138e;

    /* renamed from: f */
    public String f21139f;

    /* renamed from: g */
    public vt0.p0 f21140g;

    public e2(d2 d2Var) {
    }

    public void a() {
        if (x8.K0(this.f21134a) || x8.K0(this.f21135b)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaUpdateableMsgService", "appId or shareKey is null, return", null);
            return;
        }
        j2 j2Var = j2.INSTANCE;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) j2Var.f21171d;
        concurrentHashMap.size();
        concurrentHashMap.put(Integer.valueOf(this.f21135b.hashCode()), this);
        j2Var.h();
    }

    public boolean b() {
        int i16 = this.f21136c;
        if (i16 < 0) {
            return false;
        }
        return i16 == 0 ? System.currentTimeMillis() - this.f21137d > 10000 : System.currentTimeMillis() - this.f21137d > ((long) this.f21136c) * 1000;
    }
}
