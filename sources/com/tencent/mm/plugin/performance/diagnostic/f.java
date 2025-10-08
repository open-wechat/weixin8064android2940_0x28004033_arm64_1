package com.tencent.mm.plugin.performance.diagnostic;

import android.text.TextUtils;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public final r4 f144119a = r4.H("diagnostic_storage");

    /* renamed from: b, reason: collision with root package name */
    public final String f144120b;

    /* renamed from: c, reason: collision with root package name */
    public final String f144121c;

    /* renamed from: d, reason: collision with root package name */
    public final String f144122d;

    /* renamed from: e, reason: collision with root package name */
    public final String f144123e;

    /* renamed from: f, reason: collision with root package name */
    public final String f144124f;

    /* renamed from: g, reason: collision with root package name */
    public final String f144125g;

    /* renamed from: h, reason: collision with root package name */
    public final String f144126h;

    /* renamed from: i, reason: collision with root package name */
    public final String f144127i;

    /* renamed from: j, reason: collision with root package name */
    public final String f144128j;

    /* renamed from: k, reason: collision with root package name */
    public final String f144129k;

    public f(d dVar) {
        this.f144129k = dVar.j();
        this.f144120b = dVar.b() + ".$source";
        this.f144121c = dVar.b() + ".$enable";
        this.f144122d = dVar.b() + ".$duration";
        this.f144123e = dVar.b() + ".begin";
        this.f144124f = dVar.b() + ".$multiprocess";
        this.f144125g = dVar.b() + ".$process";
        this.f144126h = dVar.b() + ".clientversion";
        this.f144127i = dVar.b() + ".crash";
        this.f144128j = dVar.b() + ".$dumpcycle";
    }

    public void a(Map map) {
        m2.j(d.f144111e, "convert and save config", null);
        String str = this.f144121c;
        boolean zEquals = "1".equals(map.get(str));
        r4 r4Var = this.f144119a;
        r4Var.C(str, zEquals);
        String str2 = this.f144122d;
        r4Var.x(str2, x8.O((String) map.get(str2), 0));
        r4Var.y(this.f144123e, System.currentTimeMillis());
        String str3 = this.f144124f;
        r4Var.C(str3, "1".equals(map.get(str3)));
        String str4 = this.f144125g;
        r4Var.A(str4, (String) map.get(str4));
        r4Var.x(this.f144126h, z.f182623h);
    }

    public boolean b() {
        boolean zI = this.f144119a.i(this.f144124f, false);
        String strD = d();
        m2.j(d.f144111e, "[%s] filterProcess: target process is %s, current process is %s", this.f144129k, strD, com.tencent.mm.app.z.f51272c);
        if (strD.contains(FlattProperty.PROC_ALL) || (TextUtils.isEmpty(strD) && zI)) {
            return true;
        }
        if ((strD.contains("mm") || TextUtils.isEmpty(strD)) && a3.q()) {
            return true;
        }
        if (strD.contains("appbrand") && a3.m()) {
            return true;
        }
        return strD.contains("tools") && a3.v();
    }

    public long c() {
        return TimeUnit.MINUTES.toMillis(this.f144119a.p(this.f144128j, 30L));
    }

    public String d() {
        return this.f144119a.t(this.f144125g, "");
    }

    public boolean e() {
        return this.f144119a.i(this.f144121c, false);
    }
}
