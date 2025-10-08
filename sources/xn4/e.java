package xn4;

import com.google.android.gms.dynamite.ProviderConstants;
import gl.d4;

/* loaded from: classes7.dex */
public class e extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425623d;

    public e() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, d4.COL_USERNAME, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "pkgtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "iconurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "pagepath", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sourcedisplayname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, ProviderConstants.API_COLNAME_FEATURE_VERSION, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "disableforward", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "showRelievedBuyFlag", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "messageextradata", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "subtype", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "nativeappinfo", "", 8, false, zm4.a.class, null)});
        this.f425623d = iAppendAttrs;
        super.set__serialName("RecordAppBrandItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", 0, "", 0, "", "", 0, 0, 0, "", 0, null});
    }

    public void A(String str) {
        super.set(this.f425623d + 6, str);
    }

    public void B(int i16) {
        super.set(this.f425623d + 11, Integer.valueOf(i16));
    }

    public void C(int i16) {
        super.set(this.f425623d + 4, Integer.valueOf(i16));
    }

    public void D(String str) {
        super.set(this.f425623d + 0, str);
    }

    public void E(int i16) {
        super.set(this.f425623d + 7, Integer.valueOf(i16));
    }

    public String getAppId() {
        return super.getString(this.f425623d + 1);
    }

    public String getIconUrl() {
        return super.getString(this.f425623d + 3);
    }

    public int getSubType() {
        return super.getInteger(this.f425623d + 11);
    }

    public int getType() {
        return super.getInteger(this.f425623d + 4);
    }

    public String getUsername() {
        return super.getString(this.f425623d + 0);
    }

    public String k() {
        return super.getString(this.f425623d + 10);
    }

    public String m() {
        return super.getString(this.f425623d + 5);
    }

    public int o() {
        return super.getInteger(this.f425623d + 2);
    }

    public int p() {
        return super.getInteger(this.f425623d + 9);
    }

    public int r() {
        return super.getInteger(this.f425623d + 7);
    }

    public void s(String str) {
        super.set(this.f425623d + 1, str);
    }

    public void t(int i16) {
        super.set(this.f425623d + 8, Integer.valueOf(i16));
    }

    public void u(String str) {
        super.set(this.f425623d + 3, str);
    }

    public void w(String str) {
        super.set(this.f425623d + 10, str);
    }

    public void x(String str) {
        super.set(this.f425623d + 5, str);
    }

    public void y(int i16) {
        super.set(this.f425623d + 2, Integer.valueOf(i16));
    }

    public void z(int i16) {
        super.set(this.f425623d + 9, Integer.valueOf(i16));
    }
}
