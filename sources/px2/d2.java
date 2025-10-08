package px2;

import com.tencent.mapsdk.internal.er;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.config.GetOnLineInfoInfoResult;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import gl.d4;
import java.util.List;

@cv4.b(dependencies = {mx2.j.class})
/* loaded from: classes6.dex */
public final class d2 extends bv4.w implements mx2.i {

    /* renamed from: d, reason: collision with root package name */
    public static final d2 f331713d = new d2();

    /* renamed from: e, reason: collision with root package name */
    public static GetOnLineInfoInfoResult f331714e;

    static {
        GetOnLineInfoInfoResult getOnLineInfoInfoResult = new GetOnLineInfoInfoResult();
        qx2.g.f340871a.a(getOnLineInfoInfoResult);
        f331714e = getOnLineInfoInfoResult;
    }

    @Override // mx2.i
    public boolean B1(BallInfo ballInfo, boolean z16) {
        kotlin.jvm.internal.o.g(ballInfo, "ballInfo");
        return false;
    }

    @Override // mx2.i
    public void B9(HandOff handOff) {
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, handOff, i1.class, q1.f331773d);
    }

    @Override // mx2.i
    public void D9(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, handOff, d1.class, u1.f331781d);
    }

    @Override // mx2.i
    public void F5(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, handOff, h1.class, y1.f331789d);
    }

    @Override // mx2.i
    public void Ga(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, handOff, f1.class, w1.f331785d);
    }

    @Override // mx2.i
    public void J6(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
    }

    @Override // mx2.i
    public void O7(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(key), w0.class, s1.f331777d);
    }

    @Override // mx2.i
    public boolean P9(String id6, long j16) {
        kotlin.jvm.internal.o.g(id6, "id");
        return ((IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, qx2.e.a(qx2.e.b(d4.COL_ID, id6), new qx2.f(new qx2.c("uploadedSize", j16))), m1.class)).f64400d;
    }

    @Override // mx2.i
    public void Pd(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
    }

    @Override // mx2.i
    public HandOff Rf(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        return (HandOff) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, new IPCString(key), a1.class);
    }

    @Override // mx2.i
    public void Ue(MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
    }

    @Override // mx2.i
    public void X5() {
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCVoid(), x0.class, t1.f331779d);
    }

    @Override // mx2.i
    public void af(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(id6), u0.class, r1.f331775d);
    }

    @Override // mx2.i
    public void ba(MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
    }

    @Override // mx2.i
    public void be(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, handOff, g1.class, x1.f331787d);
    }

    @Override // mx2.i
    public void cc(List multiTaskInfoList) {
        kotlin.jvm.internal.o.g(multiTaskInfoList, "multiTaskInfoList");
    }

    @Override // mx2.i
    public boolean e8(String id6, com.tencent.mm.pluginsdk.model.app.d info) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(info, "info");
        m2.s("HandOffServiceProxy", "uploadStart should only be called in MM process!", null);
        return false;
    }

    @Override // mx2.i
    public void ea(String message) {
        kotlin.jvm.internal.o.g(message, "message");
    }

    @Override // mx2.i
    public void ed(BallInfo ballInfo) {
        kotlin.jvm.internal.o.g(ballInfo, "ballInfo");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, ballInfo, s0.class, o1.f331768d);
    }

    @Override // mx2.i
    public void gh(String id6, String arg) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(arg, "arg");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, qx2.e.a(qx2.e.b(d4.COL_ID, id6), qx2.e.b("arg", arg)), j1.class, z1.f331791d);
    }

    @Override // mx2.i
    public void hf(String id6, String cdnURL, String aesKey) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(cdnURL, "cdnURL");
        kotlin.jvm.internal.o.g(aesKey, "aesKey");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, qx2.e.a(qx2.e.b(d4.COL_ID, id6), qx2.e.b("cdnURL", cdnURL), qx2.e.b("aesKey", aesKey)), k1.class, a2.f331704d);
    }

    @Override // mx2.i
    public void ih(GetOnLineInfoInfoResult onlineInfo) {
        kotlin.jvm.internal.o.g(onlineInfo, "onlineInfo");
        m2.j("HandOffServiceProxy", "notifyUserStatusChange: " + onlineInfo, null);
        f331714e = onlineInfo;
    }

    @Override // mx2.i
    public HandOff j1() {
        return (HandOff) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, new IPCVoid(), y0.class);
    }

    @Override // mx2.i
    public void j8(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, handOff, e1.class, v1.f331783d);
    }

    @Override // mx2.i
    public HandOff ka(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        return (HandOff) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, new IPCString(id6), z0.class);
    }

    @Override // mx2.i
    public void n6(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
    }

    @Override // mx2.i
    public void o8(List ballInfoList) {
        kotlin.jvm.internal.o.g(ballInfoList, "ballInfoList");
    }

    @Override // mx2.i
    public boolean of() {
        qx2.g.f340871a.a(f331714e);
        return f331714e.f72934h;
    }

    @Override // mx2.i
    public void qb(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, handOff, n1.class, c2.f331709d);
    }

    @Override // mx2.i
    public void s9(String key) {
        kotlin.jvm.internal.o.g(key, "key");
    }

    @Override // mx2.i
    public void x6(String id6, String appId, int i16, String mediaId) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, qx2.e.a(qx2.e.b(d4.COL_ID, id6), qx2.e.b("appId", appId), new qx2.f(new qx2.b(er.f30824e, i16)), qx2.e.b("mediaId", mediaId)), l1.class, b2.f331707d);
    }

    @Override // mx2.i
    public void x7() {
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCVoid(), t0.class, p1.f331772d);
    }
}
