package nh;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f311240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f311241e;

    public f(g gVar, int i16, String str) {
        this.f311240d = i16;
        this.f311241e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f311241e;
        if (nl.o.c()) {
            String strG = yh.i.g();
            int iD = yh.i.d();
            int iF = yh.i.f();
            String strA = yh.t.a();
            m2.j("Matrix.battery.BatteryReporter", "#statJiffiesParseErrorR2", null);
            yh.s.b(0, 5, strG, str, iD, iF, "statError2", 0L, "mode", this.f311240d, "", 0L, strA, "", 0L, 0L, 0L, "");
        }
    }
}
