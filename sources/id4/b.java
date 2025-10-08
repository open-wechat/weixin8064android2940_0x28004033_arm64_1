package id4;

import android.util.Size;
import androidx.lifecycle.j0;
import com.tencent.mm.plugin.voip.model.d0;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import vd4.p1;
import vn.v1;
import wk5.n0;
import yc4.v;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: c */
    public int f269423c;

    /* renamed from: d */
    public long f269424d;

    /* renamed from: i */
    public Boolean f269429i;

    /* renamed from: j */
    public boolean f269430j;

    /* renamed from: k */
    public boolean f269431k;

    /* renamed from: m */
    public String f269433m;

    /* renamed from: n */
    public boolean f269434n;

    /* renamed from: o */
    public Size f269435o;

    /* renamed from: p */
    public Size f269436p;

    /* renamed from: q */
    public long f269437q;

    /* renamed from: r */
    public long f269438r;

    /* renamed from: s */
    public int f269439s;

    /* renamed from: t */
    public long f269440t;

    /* renamed from: a */
    public int f269421a;

    /* renamed from: b */
    public final j0 f269422b = new j0(Integer.valueOf(this.f269421a));

    /* renamed from: e */
    public String f269425e = "";

    /* renamed from: f */
    public boolean f269426f;

    /* renamed from: g */
    public final j0 f269427g = new j0(Boolean.valueOf(this.f269426f));

    /* renamed from: h */
    public int f269428h = 1;

    /* renamed from: l */
    public final ConcurrentHashMap f269432l = new ConcurrentHashMap();

    public final void a(String type, hd4.c thread) {
        o.g(type, "type");
        o.g(thread, "thread");
        this.f269432l.put(type, thread);
    }

    public final boolean b() {
        return (v1.f384934b.f384772e == 1 && this.f269438r == 0) || o.b(this.f269429i, Boolean.TRUE) || this.f269430j;
    }

    public final boolean c() {
        long j16 = this.f269424d;
        if (671097600 <= j16 && j16 < 805306368) {
            return true;
        }
        String str = this.f269425e;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        o.f(lowerCase, "toLowerCase(...)");
        if (n0.y(lowerCase, "iphone", false)) {
            return true;
        }
        String lowerCase2 = this.f269425e.toLowerCase(locale);
        o.f(lowerCase2, "toLowerCase(...)");
        return n0.y(lowerCase2, "ipad", false);
    }

    public final void d() {
        p1 p1Var;
        p1 p1Var2;
        this.f269423c = 0;
        this.f269435o = null;
        this.f269436p = null;
        this.f269437q = 0L;
        this.f269438r = 0L;
        this.f269421a = 0;
        boolean zE = x3.e();
        j0 j0Var = this.f269422b;
        if (zE) {
            j0Var.setValue(0);
        } else {
            j0Var.postValue(0);
        }
        this.f269430j = false;
        this.f269424d = 0L;
        yc4.a aVar = v.fa().f166575b;
        if (aVar != null && (p1Var2 = ((d0) aVar).f166323f) != null) {
            p1Var2.o(v.aa().f269421a);
        }
        this.f269425e = "";
        yc4.a aVar2 = v.fa().f166575b;
        if (aVar2 == null || (p1Var = ((d0) aVar2).f166323f) == null) {
            return;
        }
        p1Var.o(v.aa().f269421a);
    }
}
