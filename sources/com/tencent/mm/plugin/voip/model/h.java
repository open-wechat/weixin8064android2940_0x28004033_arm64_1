package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class h {

    /* renamed from: a */
    public short f166490a;

    /* renamed from: b */
    public byte f166491b;

    /* renamed from: c */
    public byte f166492c;

    /* renamed from: d */
    public byte f166493d;

    /* renamed from: e */
    public byte f166494e;

    /* renamed from: f */
    public byte f166495f;

    /* renamed from: g */
    public byte f166496g;

    /* renamed from: h */
    public byte f166497h;

    /* renamed from: i */
    public byte f166498i;

    /* renamed from: j */
    public byte f166499j;

    /* renamed from: k */
    public byte f166500k;

    /* renamed from: l */
    public byte f166501l;

    /* renamed from: m */
    public byte f166502m;

    /* renamed from: n */
    public short f166503n;

    /* renamed from: o */
    public short f166504o;

    /* renamed from: p */
    public final byte[] f166505p = new byte[18];

    public h(i iVar) {
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "raw S2P:" + this.f166505p, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "-S2P- iKbps:" + ((int) this.f166490a) + ", fps:" + ((int) this.f166491b) + ", IP:" + (this.f166492c & 255) + ", RS:" + ((int) this.f166493d) + ", QPMin:" + ((int) this.f166494e) + ", QPMax:" + ((int) this.f166495f) + ", HPP:" + ((int) this.f166496g) + ", SWitch:" + ((int) this.f166497h) + ", Reso:" + ((int) this.f166498i) + ", Rsvd1:" + ((int) this.f166499j) + ", Rsvd2:" + ((int) this.f166500k) + ", Skip:" + ((int) this.f166501l) + ", IReq:" + ((int) this.f166502m) + ", iEncW:" + ((int) this.f166503n) + ", iEncH:" + ((int) this.f166504o), null);
    }
}
