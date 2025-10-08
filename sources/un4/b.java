package un4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class b extends gp3.j {

    /* renamed from: d */
    public final int f374427d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "sec_msg_node", "", 8, false, q.class, null), com.tencent.mm.protobuf.j.e(0, "silence", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "membercount", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "NotAutoDownloadRange", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "signature", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizflag", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "alnode", "", 8, false, c.class, null), com.tencent.mm.protobuf.j.d(0, "share_msg", "", 8, false, r.class, null), com.tencent.mm.protobuf.j.e(0, "atuserlist", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "mediaeditcontent", "", 8, false, m.class, null), com.tencent.mm.protobuf.j.d(0, "passthrough", "", 8, false, n.class, null), com.tencent.mm.protobuf.j.d(0, "tmp_node", "", 8, false, t.class, null), com.tencent.mm.protobuf.j.d(0, "imgmsg_pd", "", 8, false, i.class, null), com.tencent.mm.protobuf.j.d(0, "videomsg_pd", "", 8, false, u.class, null), com.tencent.mm.protobuf.j.d(0, "appmsg_pd", "", 8, false, h.class, null), com.tencent.mm.protobuf.j.d(0, "bizmsg", "", 8, false, d.class, null), com.tencent.mm.protobuf.j.d(0, "kf", "", 8, false, l.class, null), com.tencent.mm.protobuf.j.d(0, "enterprise_info", "", 8, false, g.class, null), com.tencent.mm.protobuf.j.d(0, "strangerantispamticket", "", 8, false, s.class, null), com.tencent.mm.protobuf.j.e(0, "DownloadLimitKbps", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "videopreloadlen", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "PreDownload", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "PreDownloadNetType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "NoPreDownloadRange", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "msg_cluster_type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "service_type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "wxaInfo", "", 8, false, v.class, null), com.tencent.mm.protobuf.j.d(0, "ImgSourceInfo", "", 8, false, j.class, null), com.tencent.mm.protobuf.j.d(0, "mpInfo", "", 8, false, e.class, null), com.tencent.mm.protobuf.j.e(0, "realcreatetime", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "code_info", "", 8, false, p.class, null), com.tencent.mm.protobuf.j.e(0, "byp_sessionId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "eggIncluded", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "eggBlocked", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "eggSeed", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "weappsourceUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "live", "", 1, false, null)});
        this.f374427d = iAppendAttrs;
        super.set__serialName("msgsource");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, 0, 0, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null});
    }

    public void A(p pVar) {
        super.set(this.f374427d + 31, pVar);
    }

    public void B(Integer num) {
        super.set(this.f374427d + 33, num);
    }

    public void C(Long l16) {
        super.set(this.f374427d + 35, l16);
    }

    public void D(j jVar) {
        super.set(this.f374427d + 28, jVar);
    }

    public void E(m mVar) {
        super.set(this.f374427d + 9, mVar);
    }

    public void G(n nVar) {
        super.set(this.f374427d + 10, nVar);
    }

    public void H(String str) {
        super.set(this.f374427d + 30, str);
    }

    public void J(q qVar) {
        super.set(this.f374427d + 0, qVar);
    }

    public void K(t tVar) {
        super.set(this.f374427d + 11, tVar);
    }

    public void L(String str) {
        super.set(this.f374427d + 36, str);
    }

    public void M(v vVar) {
        super.set(this.f374427d + 27, vVar);
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        kotlin.jvm.internal.o.g(fieldSerializeName, "fieldSerializeName");
        if (kotlin.jvm.internal.o.b(fieldSerializeName, "live")) {
            return false;
        }
        return super.checkValueSkip(fieldSerializeName, obj, z16);
    }

    public c k() {
        return (c) super.getCustom(this.f374427d + 6);
    }

    public p m() {
        return (p) super.getCustom(this.f374427d + 31);
    }

    public Integer o() {
        return super.getIntegerWrapper(this.f374427d + 33);
    }

    public Long p() {
        return super.getLongWrapper(this.f374427d + 35);
    }

    public j r() {
        return (j) super.getCustom(this.f374427d + 28);
    }

    public m s() {
        return (m) super.getCustom(this.f374427d + 9);
    }

    public n t() {
        return (n) super.getCustom(this.f374427d + 10);
    }

    public q u() {
        return (q) super.getCustom(this.f374427d + 0);
    }

    public t w() {
        return (t) super.getCustom(this.f374427d + 11);
    }

    public String x() {
        return super.getString(this.f374427d + 36);
    }

    public v y() {
        return (v) super.getCustom(this.f374427d + 27);
    }

    public void z(c cVar) {
        super.set(this.f374427d + 6, cVar);
    }
}
