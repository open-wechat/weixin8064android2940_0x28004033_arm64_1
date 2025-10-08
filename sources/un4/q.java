package un4;

/* loaded from: classes7.dex */
public class q extends gp3.j {

    /* renamed from: d */
    public final int f374438d;

    public q() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "uuid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sfn", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fold-reduce", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "show-h5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sec-ctrl-flag", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "clip-len", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "share-tip-url", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "media-to-emoji", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "block-range", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "bubble-type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "preview-type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "url-click-type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "risk-file-flag", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "risk-file-md5-list", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "risk-warning-url", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "unread-media-expired", "", 2, false, null)});
        this.f374438d = iAppendAttrs;
        super.set__serialName("sec_msg_node");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, null, null, null, 0});
    }

    public String A() {
        return super.getString(this.f374438d + 3);
    }

    public int B() {
        return super.getInteger(this.f374438d + 15);
    }

    public int C() {
        return super.getInteger(this.f374438d + 11);
    }

    public String D() {
        return super.getString(this.f374438d + 0);
    }

    public void E(int i16) {
        super.set(this.f374438d + 8, Integer.valueOf(i16));
    }

    public void G(int i16) {
        super.set(this.f374438d + 9, Integer.valueOf(i16));
    }

    public void H(int i16) {
        super.set(this.f374438d + 5, Integer.valueOf(i16));
    }

    public void J(int i16) {
        super.set(this.f374438d + 2, Integer.valueOf(i16));
    }

    public void K(int i16) {
        super.set(this.f374438d + 7, Integer.valueOf(i16));
    }

    public void L(int i16) {
        super.set(this.f374438d + 10, Integer.valueOf(i16));
    }

    public void M(Integer num) {
        super.set(this.f374438d + 12, num);
    }

    public void O(String str) {
        super.set(this.f374438d + 13, str);
    }

    public void P(String str) {
        super.set(this.f374438d + 14, str);
    }

    public void Q(int i16) {
        super.set(this.f374438d + 4, Integer.valueOf(i16));
    }

    public void R(int i16) {
        super.set(this.f374438d + 1, Integer.valueOf(i16));
    }

    public void S(String str) {
        super.set(this.f374438d + 6, str);
    }

    public void U(String str) {
        super.set(this.f374438d + 3, str);
    }

    public void W(int i16) {
        super.set(this.f374438d + 15, Integer.valueOf(i16));
    }

    public void X(int i16) {
        super.set(this.f374438d + 11, Integer.valueOf(i16));
    }

    public void Y(String str) {
        super.set(this.f374438d + 0, str);
    }

    public int k() {
        return super.getInteger(this.f374438d + 8);
    }

    public int m() {
        return super.getInteger(this.f374438d + 9);
    }

    public int o() {
        return super.getInteger(this.f374438d + 5);
    }

    public int p() {
        return super.getInteger(this.f374438d + 2);
    }

    public int r() {
        return super.getInteger(this.f374438d + 7);
    }

    public int s() {
        return super.getInteger(this.f374438d + 10);
    }

    public Integer t() {
        return super.getIntegerWrapper(this.f374438d + 12);
    }

    public String u() {
        return super.getString(this.f374438d + 13);
    }

    public String w() {
        return super.getString(this.f374438d + 14);
    }

    public int x() {
        return super.getInteger(this.f374438d + 4);
    }

    public int y() {
        return super.getInteger(this.f374438d + 1);
    }

    public String z() {
        return super.getString(this.f374438d + 6);
    }
}
