package jd4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: m */
    public static final b f279367m = new b(null);

    /* renamed from: a */
    public a f279368a;

    /* renamed from: b */
    public final HashMap f279369b = new HashMap();

    /* renamed from: c */
    public final HashMap f279370c = new HashMap();

    /* renamed from: d */
    public boolean f279371d;

    /* renamed from: e */
    public String f279372e;

    /* renamed from: f */
    public String f279373f;

    /* renamed from: g */
    public String f279374g;

    /* renamed from: h */
    public String f279375h;

    /* renamed from: i */
    public long f279376i;

    /* renamed from: j */
    public long f279377j;

    /* renamed from: k */
    public long f279378k;

    /* renamed from: l */
    public long f279379l;

    public final void a() {
        kd4.b bVar;
        HashMap map = this.f279369b;
        kd4.b bVar2 = (kd4.b) map.get("InitCamera");
        if (bVar2 != null) {
            bVar2.a();
        }
        if (this.f279376i != 0 || (bVar = (kd4.b) map.get("InitCamera")) == null) {
            return;
        }
        this.f279376i = bVar.f288545i;
        m2.j("MicroMsg.VoIPCameraParamsReport", "onCameraInitFinish cost " + this.f279376i, null);
    }
}
