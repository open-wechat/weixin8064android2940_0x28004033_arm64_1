package jq3;

import android.bluetooth.BluetoothAdapter;
import android.os.Build;
import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.q0;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.util.Collection;
import nt0.n8;

/* loaded from: classes9.dex */
public class r extends eq3.z implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public i f282277e;

    /* renamed from: f, reason: collision with root package name */
    public Collection f282278f;

    /* renamed from: g, reason: collision with root package name */
    public ru0.e f282279g;

    /* renamed from: h, reason: collision with root package name */
    public float f282280h;

    /* renamed from: i, reason: collision with root package name */
    public float f282281i;

    /* renamed from: m, reason: collision with root package name */
    public int f282282m;

    /* renamed from: n, reason: collision with root package name */
    public final int f282283n;

    /* renamed from: o, reason: collision with root package name */
    public final int f282284o;

    /* renamed from: p, reason: collision with root package name */
    public final int f282285p;

    /* renamed from: q, reason: collision with root package name */
    public final ru0.c f282286q;

    public r(eq3.x xVar) {
        super(xVar);
        this.f282278f = null;
        this.f282280h = -85.0f;
        this.f282281i = -1000.0f;
        this.f282282m = -1000;
        this.f282283n = 10001;
        this.f282284o = 10002;
        this.f282285p = CodecError.CONFIG_SURFACE_NULL;
        this.f282286q = new n(this);
    }

    public static void g(eq3.r rVar) {
        String str;
        if (rVar == null || rVar.field_sex != 3) {
            return;
        }
        n8.b().q().x(y2.USERINFO_IBEACON_PUSH_IS_OPEN_BOOLEAN, Boolean.TRUE);
        n8.b().q().x(y2.USERINFO_IBEACON_PUSH_OPEN_TIEMSTAMP_LONG, Long.valueOf(x8.i1()));
        try {
            str = new String(rVar.field_lvbuffer, ProtocolPackage.ServerEncoding);
        } catch (UnsupportedEncodingException e16) {
            m2.n("MicroMsg.ShakeIbeaconService", e16, "%s", "Unsupported");
            str = null;
        }
        if (str != null) {
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length == 4) {
                n8.b().q().x(y2.USERINFO_IBEACON_PUSH_SHOP_ID_LONG, Long.valueOf(strArrSplit[0]));
            }
        }
    }

    @Override // eq3.z
    public void a() {
        h();
        this.f223185d = null;
        n8.e().s(q0.CTRL_INDEX, this);
    }

    @Override // eq3.z
    public void b() {
        n8.e().a(q0.CTRL_INDEX, this);
        f();
    }

    @Override // eq3.z
    public void c() {
        ru0.e eVar = this.f282279g;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.f282286q);
        }
    }

    @Override // eq3.z
    public void d() {
        ru0.e eVar = this.f282279g;
        if (eVar != null) {
            ((ru0.p) eVar).i(this.f282286q, true);
            c1.e(22, 10);
        }
    }

    @Override // eq3.z
    public void e() {
        m2.j("MicroMsg.ShakeIbeaconService", "[oneliang][ShakeIbeaconService][shakezb]:start", null);
        b();
        h();
        if (this.f282279g == null) {
            f();
        }
        ((ru0.p) this.f282279g).h(this.f282286q, true);
        c1.e(22, 10);
        String str = Build.VERSION.RELEASE;
        if (!str.equals("6.0") && !str.equals("6.0.0") && !l2.a()) {
            new q3().postDelayed(new o(this), 1000L);
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null && defaultAdapter.getState() != 12) {
            new q3().postDelayed(new p(this), 1000L);
            return;
        }
        if (defaultAdapter == null) {
            new q3().postDelayed(new q(this), 1000L);
            return;
        }
        Object[] objArr = new Object[1];
        Collection collection = this.f282278f;
        objArr[0] = Integer.valueOf(collection != null ? collection.size() : 0);
        m2.j("MicroMsg.ShakeIbeaconService", "[oneliang][ShakeIbeaconService][shakezb]:beaconCollection.size:%d", objArr);
        this.f282277e = new i(null, this.f282278f, 1, this.f282280h, this.f282281i, this.f282282m);
        n8.e().g(this.f282277e);
    }

    public final void f() {
        ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
        ru0.p pVarD = ru0.p.d();
        this.f282279g = pVarD;
        pVarD.i(this.f282286q, true);
        c1.e(22, 10);
    }

    public void h() {
        if (this.f282277e != null) {
            n8.e().d(this.f282277e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x024c  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r24, int r25, java.lang.String r26, com.tencent.mm.modelbase.n1 r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jq3.r.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
