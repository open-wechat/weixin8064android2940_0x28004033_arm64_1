package gw0;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import rd5.t0;
import rg0.j1;

/* loaded from: classes7.dex */
public final class f0 {

    /* renamed from: a */
    public final z f256487a;

    /* renamed from: b */
    public final LifecycleScope f256488b;

    /* renamed from: c */
    public final b f256489c;

    /* renamed from: d */
    public int f256490d;

    /* renamed from: e */
    public final int f256491e;

    /* renamed from: f */
    public final int f256492f;

    /* renamed from: g */
    public final String f256493g;

    /* renamed from: h */
    public int f256494h;

    /* renamed from: i */
    public int f256495i;

    /* renamed from: j */
    public String f256496j;

    /* renamed from: k */
    public int f256497k;

    /* renamed from: l */
    public boolean f256498l;

    /* renamed from: m */
    public boolean f256499m;

    /* renamed from: n */
    public String f256500n;

    /* renamed from: o */
    public boolean f256501o;

    /* renamed from: p */
    public boolean f256502p;

    /* renamed from: q */
    public final HashMap f256503q;

    /* renamed from: r */
    public long f256504r;

    /* renamed from: s */
    public boolean f256505s;

    /* renamed from: t */
    public String f256506t;

    /* renamed from: u */
    public boolean f256507u;

    /* renamed from: v */
    public String f256508v;

    /* renamed from: w */
    public String f256509w;

    /* renamed from: x */
    public int f256510x;

    /* renamed from: y */
    public int f256511y;

    /* renamed from: z */
    public boolean f256512z;

    public f0(androidx.lifecycle.y yVar, b bVar, String fileName, z sentenceContainer, int i16, int i17) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        kotlin.jvm.internal.o.g(sentenceContainer, "sentenceContainer");
        this.f256490d = 5;
        this.f256491e = i16;
        this.f256492f = i17;
        this.f256493g = fileName;
        this.f256494h = 3960;
        this.f256495i = 120;
        this.f256496j = "";
        this.f256500n = "0";
        this.f256502p = true;
        this.f256503q = new HashMap();
        this.f256487a = sentenceContainer;
        this.f256488b = new LifecycleScope("MicroMsg.VoiceInputController", yVar, 1);
        this.f256489c = bVar;
    }

    public final void a(int i16) {
        eo.k.c();
        if (!(i16 >= 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        z zVar = this.f256487a;
        if (zVar != null) {
            zVar.c(i16);
        }
    }

    public final void b() {
        m2.j("MicroMsg.VoiceInputController", "doLastScene", null);
        if (this.f256512z) {
            return;
        }
        this.f256512z = true;
        m2.j("MicroMsg.VoiceInputController", eo.k.c(), null);
        ((t0) t0.f344539d).A("upload_voice");
        this.f256501o = true;
        LifecycleScope lifecycleScope = this.f256488b;
        if (lifecycleScope != null) {
            lifecycleScope.onDestroy();
        }
        z zVar = this.f256487a;
        y yVarH = zVar != null ? zVar.h(this.f256510x) : null;
        if (yVarH != null) {
            this.f256511y = 0;
            LifecycleScope lifecycleScope2 = j1.b().f345549g.f345451e;
            if (lifecycleScope2 != null) {
                us4.i.d(lifecycleScope2, null, new a0(yVarH, this, null), 1, null);
            }
        }
    }

    public final boolean c() {
        z zVar = this.f256487a;
        return (zVar != null ? zVar.g() : false) || this.f256497k != 0;
    }

    public final boolean d() {
        ((t0) t0.f344539d).A("upload_voice");
        if ((c() && this.f256498l) || this.f256501o) {
            m2.j("MicroMsg.VoiceInputController", "preDoScene return", null);
            return false;
        }
        z zVar = this.f256487a;
        y yVarH = zVar != null ? zVar.h(this.f256510x) : null;
        if (yVarH == null) {
            e(this.f256495i * 2);
            return true;
        }
        long jMin = (long) Math.min(w6.l(this.f256493g), yVarH.f256604d);
        if (jMin <= 0) {
            m2.e("MicroMsg.VoiceInputController", "preDoScene nowMarkLen <= 0 read failed :%s", this.f256493g);
            eo.k.a();
            this.f256511y = 0;
            b();
            h(3, -1, "ReadFileLengthError", 0);
            return false;
        }
        int i16 = (int) (jMin - this.f256510x);
        this.f256511y = i16;
        if (i16 < 0) {
            m2.j("MicroMsg.VoiceInputController", "preDoScene canReadLen < 0 length:%s ", Integer.valueOf(i16));
            eo.k.a();
            e(this.f256495i * 2);
            return false;
        }
        if (this.f256511y >= 500 || yVarH.f256605e <= 5) {
            e(this.f256495i);
        } else {
            e(this.f256495i * 2);
        }
        return true;
    }

    public final void e(long j16) {
        m2.j("MicroMsg.VoiceInputController", "pushVoiceInput", null);
        ah0.v.P("upload_voice", false, new b0(this), j16, 2, null);
    }

    public final void f() {
        LifecycleScope lifecycleScope = this.f256488b;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new c0(this, null), 1, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 900
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gw0.f0.g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void h(int i16, int i17, String str, int i18) {
        m2.j("MicroMsg.VoiceInputController", "updateVoiceInputResult errorType = %s, errorCode = %s, errMsg = %s, ret = %s, isBackendEndFlag():%s, endFlag:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(i18), Boolean.valueOf(c()), Integer.valueOf(this.f256497k));
        zs4.b.g(new e0(i16, i17, this, str, i18));
    }
}
