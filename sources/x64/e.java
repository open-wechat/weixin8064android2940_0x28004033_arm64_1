package x64;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public b f421143a;

    /* renamed from: b, reason: collision with root package name */
    public long f421144b;

    /* renamed from: c, reason: collision with root package name */
    public long f421145c;

    /* renamed from: d, reason: collision with root package name */
    public long f421146d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f421147e = new HashMap();

    public final void a(int i16, a info) {
        o.g(info, "info");
        HashMap map = this.f421147e;
        if (map.isEmpty() || this.f421146d <= 0) {
            this.f421146d = info.f421125b;
        }
        b bVar = this.f421143a;
        if (bVar != null) {
            info.f421130g = (int) ((bVar.f421136b * 1.0f) / bVar.f421135a);
            info.f421131h = bVar.f421137c;
            info.f421132i = bVar.f421138d;
            bVar.f421135a = 0;
            bVar.f421136b = 0L;
            bVar.f421137c = 0;
            bVar.f421138d = 0;
        }
        map.put(Integer.valueOf(i16), info);
        m2.j("MicroMsg.MV.MvReportInfo", i16 + ", " + info, null);
    }

    public String toString() {
        Set setEntrySet = this.f421147e.entrySet();
        o.f(setEntrySet, "<get-entries>(...)");
        return n0.e0(setEntrySet, null, null, null, 0, null, d.f421142d, 31, null);
    }
}
