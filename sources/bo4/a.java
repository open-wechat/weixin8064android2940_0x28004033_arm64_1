package bo4;

import gp3.j;

/* loaded from: classes7.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f17253d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "voiceformat", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "length", "", 2, false, null), com.tencent.mm.protobuf.j.a(0, "endflag", "", 2, false, null), com.tencent.mm.protobuf.j.a(0, "cancelflag", "", 2, false, null), com.tencent.mm.protobuf.j.a(0, "voicelength", "", 3, false, null), com.tencent.mm.protobuf.j.a(0, "fromusername", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "isPlayed", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "extcommoninfo", "", 8, false, wn4.b.class, null)});
        this.f17253d = iAppendAttrs;
        super.set__serialName("voicemsg");
        super.set__xmlPrefixTag("msg");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, 0, 0, 0, 0L, "", 0, null});
    }

    public String getFromUsername() {
        return super.getString(this.f17253d + 5);
    }

    public wn4.b k() {
        return (wn4.b) super.getCustom(this.f17253d + 7);
    }

    public long m() {
        return super.getLong(this.f17253d + 4);
    }

    public int o() {
        return super.getInteger(this.f17253d + 6);
    }

    public void p(int i16) {
        super.set(this.f17253d + 3, Integer.valueOf(i16));
    }

    public void r(int i16) {
        super.set(this.f17253d + 2, Integer.valueOf(i16));
    }

    public void s(wn4.b bVar) {
        super.set(this.f17253d + 7, bVar);
    }

    public void t(String str) {
        super.set(this.f17253d + 5, str);
    }

    public void u(int i16) {
        super.set(this.f17253d + 1, Integer.valueOf(i16));
    }

    public void w(int i16) {
        super.set(this.f17253d + 6, Integer.valueOf(i16));
    }

    public void x(String str) {
        super.set(this.f17253d + 0, str);
    }

    public void y(long j16) {
        super.set(this.f17253d + 4, Long.valueOf(j16));
    }
}
