package bn4;

import com.tencent.mm.protobuf.j;
import kotlin.jvm.internal.o;
import ym4.i;

/* loaded from: classes7.dex */
public class a extends i {

    /* renamed from: e, reason: collision with root package name */
    public final int f17154e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "emoticonmd5", "", 1, false, null), j.e(0, "thumbheight", "", 2, false, null), j.e(0, "thumbwidth", "", 2, false, null), j.e(0, "cdnthumburl", "", 1, false, null), j.e(0, "cdnthumbmd5", "", 1, false, null), j.e(0, "cdnthumblength", "", 2, false, null), j.e(0, "cdnthumbheight", "", 2, false, null), j.e(0, "cdnthumbwidth", "", 2, false, null), j.e(0, "cdnthumbaeskey", "", 1, false, null), j.e(0, "encryver", "", 2, false, null), j.e(0, "fileext", "", 1, false, null), j.e(0, "islargefilemsg", "", 2, false, null), j.e(0, "overwrite_newmsgid", "", 3, false, null), j.e(0, "fileuploadtoken", "", 1, false, null), j.e(0, "tpthumburl", "", 1, false, null), j.e(0, "tpthumbaeskey", "", 1, false, null), j.e(0, "tpauthkey", "", 1, false, null), j.e(0, "tpthumbmd5", "", 1, false, null), j.e(0, "tpthumbwidth", "", 2, false, null), j.e(0, "tpthumbheight", "", 2, false, null), j.e(0, "tpthumblength", "", 3, false, null), j.e(0, "tpurl", "", 1, false, null), j.e(0, "uploadstatus", "", 2, false, null)});
        this.f17154e = iAppendAttrs;
        super.set__serialName("CommonAppAttach");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", 0, 0, "", "", 0, 0, 0, "", 0, "", 0, 0L, "", "", "", "", "", 0, 0, 0L, "", 0});
    }

    public String A() {
        return super.getString(this.f17154e + 14);
    }

    public String B() {
        return super.getString(this.f17154e + 21);
    }

    public int C() {
        return super.getInteger(this.f17154e + 22);
    }

    public int D() {
        return super.getInteger(this.f17154e + 11);
    }

    public void E(String str) {
        super.set(this.f17154e + 8, str);
    }

    public void G(int i16) {
        super.set(this.f17154e + 6, Integer.valueOf(i16));
    }

    public void H(int i16) {
        super.set(this.f17154e + 5, Integer.valueOf(i16));
    }

    public void J(String str) {
        super.set(this.f17154e + 4, str);
    }

    public void K(String str) {
        super.set(this.f17154e + 3, str);
    }

    public void L(int i16) {
        super.set(this.f17154e + 7, Integer.valueOf(i16));
    }

    public void M(String str) {
        super.set(this.f17154e + 10, str);
    }

    public void O(String str) {
        super.set(this.f17154e + 13, str);
    }

    public void P(long j16) {
        super.set(this.f17154e + 12, Long.valueOf(j16));
    }

    public void Q(String str) {
        super.set(this.f17154e + 16, str);
    }

    public void R(String str) {
        super.set(this.f17154e + 21, str);
    }

    public void S(int i16) {
        super.set(this.f17154e + 22, Integer.valueOf(i16));
    }

    public String k() {
        return super.getString(this.f17154e + 8);
    }

    public int m() {
        return super.getInteger(this.f17154e + 6);
    }

    public int o() {
        return super.getInteger(this.f17154e + 5);
    }

    public String p() {
        return super.getString(this.f17154e + 4);
    }

    @Override // gp3.k
    public boolean processXmlValueUseCData(Object value, String tagName, String itemTagName, boolean z16) {
        o.g(value, "value");
        o.g(tagName, "tagName");
        o.g(itemTagName, "itemTagName");
        if (o.b(tagName, "fileuploadtoken")) {
            return true;
        }
        return super.processXmlValueUseCData(value, tagName, itemTagName, z16);
    }

    public String r() {
        return super.getString(this.f17154e + 3);
    }

    public int s() {
        return super.getInteger(this.f17154e + 7);
    }

    public String t() {
        return super.getString(this.f17154e + 10);
    }

    public long u() {
        return super.getLong(this.f17154e + 12);
    }

    public String w() {
        return super.getString(this.f17154e + 16);
    }

    public String x() {
        return super.getString(this.f17154e + 15);
    }

    public long y() {
        return super.getLong(this.f17154e + 20);
    }

    public String z() {
        return super.getString(this.f17154e + 17);
    }
}
