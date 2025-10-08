package jm0;

import android.os.SystemClock;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f280995a;

    /* renamed from: b, reason: collision with root package name */
    public yd5.i f280996b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f280998d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f280999e;

    /* renamed from: g, reason: collision with root package name */
    public int f281001g;

    /* renamed from: h, reason: collision with root package name */
    public int f281002h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f281003i;

    /* renamed from: c, reason: collision with root package name */
    public final q3 f280997c = new q3("X264TransEncoder_writeDataThread");

    /* renamed from: f, reason: collision with root package name */
    public final Object f281000f = new Object();

    public r(int i16, int i17, int i18) {
        this.f280995a = i16;
        m2.j("MicroMsg.X264TransEncoder", "create X264TransEncoder, width:" + i17 + ", height:" + i18, null);
    }

    public final void a() {
        this.f280998d = false;
        this.f280999e = false;
        this.f281001g = 0;
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        SightVideoJNI.setRotateForBufId(this.f280995a, 0);
        yd5.j jVar = yd5.g.f435025i;
        yd5.i iVar = new yd5.i(yd5.g.f435027k);
        iVar.f435029b = yd5.g.f435025i;
        q qVar = new q(this);
        yd5.i iVar2 = new yd5.i();
        iVar2.f435029b = iVar.e();
        iVar2.f435031d = iVar;
        iVar.f435032e = iVar2;
        iVar.f435030c = qVar;
        this.f280996b = iVar2;
        this.f281003i = false;
        m2.j("MicroMsg.X264TransEncoder", "start", null);
    }
}
