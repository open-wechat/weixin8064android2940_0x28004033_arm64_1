package p95;

import android.os.Bundle;
import bv4.n0;
import cm3.i;
import cm3.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import fm3.j;
import fm3.k;
import fm3.x;
import gl.d4;
import kotlin.jvm.internal.o;
import tl3.b0;
import tl3.u;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public boolean f325894b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f325895c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f325896d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f325897e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f325898f;

    /* renamed from: g, reason: collision with root package name */
    public o3 f325899g;

    /* renamed from: i, reason: collision with root package name */
    public de5.c f325901i;

    /* renamed from: j, reason: collision with root package name */
    public final i f325902j;

    /* renamed from: k, reason: collision with root package name */
    public final k f325903k;

    /* renamed from: a, reason: collision with root package name */
    public String f325893a = "";

    /* renamed from: h, reason: collision with root package name */
    public final sa4.b f325900h = new sa4.b();

    public e() {
        cm3.c cVar = new cm3.c(cm3.d.f25265d, 0, true);
        i iVarB = l.E.b();
        r64.a aVar = iVarB.f25276a;
        if (aVar != null) {
            aVar.f342876l = true;
        }
        this.f325902j = iVarB;
        o.d(aVar);
        m2.j("MicroMsg.RingtonePlayer", "create ringtonePlayer, mediaInfo:" + aVar + ", soundInfo:" + cVar + ", isOutCall:false", null);
        this.f325903k = aVar.f342869e ? new j(aVar, cVar, false) : new x(aVar, cVar, false);
    }

    public final void a(String username, boolean z16, boolean z17, long j16, boolean z18) {
        o.g(username, "username");
        this.f325893a = username;
        this.f325894b = z16;
        this.f325895c = z17;
        Bundle bundle = new Bundle();
        bundle.putInt("isVideoCall", !z16 ? 1 : 0);
        bundle.putString(d4.COL_USERNAME, username);
        bundle.putBoolean("isOutCall", z17);
        bundle.putBoolean("isSpeakOn", z18);
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "start");
        long jCurrentTimeMillis = j16 > 0 ? System.currentTimeMillis() - j16 : 0L;
        bundle.putLong("seekStartMs", jCurrentTimeMillis);
        m2.o("MicroMsg.VoIPMPRingtoneController", "startRing() called with: username = " + username + ", videoCall = " + z16 + ", outCall = " + z17 + ", channelElapsedTimeMs = " + jCurrentTimeMillis, new Object[0]);
        this.f325897e = ((u) ((tl3.j) n0.c(tl3.j.class))).ma(tl3.i.ILINK_VOIP, bundle);
    }

    public final void b() {
        m2.j("MicroMsg.VoIPMPRingtoneController", "stopRing", null);
        this.f325896d = false;
        if (this.f325897e && this.f325895c) {
            ul3.a aVarAa = ((u) ((tl3.j) n0.c(tl3.j.class))).aa();
            String str = this.f325893a;
            String str2 = aVarAa.f374038e;
            String str3 = (str2 == null || o.b(str2, "0")) ? aVarAa.f374037d : aVarAa.f374038e;
            o.d(str3);
            b0.g(str, str3);
        }
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "close");
        ((u) ((tl3.j) n0.c(tl3.j.class))).ma(tl3.i.ILINK_VOIP, bundle);
        this.f325897e = false;
    }
}
