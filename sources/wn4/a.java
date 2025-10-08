package wn4;

import gp3.j;

/* loaded from: classes7.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f394022d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "svrid", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "fromusr", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "chatusr", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "displayname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "content", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "msgsource", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "strid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "createtime", "", 3, false, null), com.tencent.mm.protobuf.j.d(0, "partialtext", "", 8, false, e.class, null)});
        this.f394022d = iAppendAttrs;
        super.set__serialName("refermsg");
        super.set__xmlPrefixTag("msg.appmsg");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0L, "", "", "", "", "", "", 0L, null});
    }

    public void A(String str) {
        super.set(this.f394022d + 6, str);
    }

    public void B(e eVar) {
        super.set(this.f394022d + 9, eVar);
    }

    public void C(String str) {
        super.set(this.f394022d + 7, str);
    }

    public void D(long j16) {
        super.set(this.f394022d + 1, Long.valueOf(j16));
    }

    public void E(int i16) {
        super.set(this.f394022d + 0, Integer.valueOf(i16));
    }

    public String getContent() {
        return super.getString(this.f394022d + 5);
    }

    public long getCreateTime() {
        return super.getLong(this.f394022d + 8);
    }

    public int getType() {
        return super.getInteger(this.f394022d + 0);
    }

    public String k() {
        return super.getString(this.f394022d + 3);
    }

    public String m() {
        return super.getString(this.f394022d + 4);
    }

    public String o() {
        return super.getString(this.f394022d + 2);
    }

    public String p() {
        return super.getString(this.f394022d + 6);
    }

    public e r() {
        return (e) super.getCustom(this.f394022d + 9);
    }

    public String s() {
        return super.getString(this.f394022d + 7);
    }

    public long t() {
        return super.getLong(this.f394022d + 1);
    }

    public void u(String str) {
        super.set(this.f394022d + 3, str);
    }

    public void w(String str) {
        super.set(this.f394022d + 5, str);
    }

    public void x(long j16) {
        super.set(this.f394022d + 8, Long.valueOf(j16));
    }

    public void y(String str) {
        super.set(this.f394022d + 4, str);
    }

    public void z(String str) {
        super.set(this.f394022d + 2, str);
    }
}
