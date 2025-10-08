package np3;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;

/* loaded from: classes9.dex */
public class n extends gp3.j {

    /* renamed from: d */
    public final int f313298d;

    public n() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "simplified_chinese", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "traditional_chinese", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "english", "", 1, false, null)});
        this.f313298d = iAppendAttrs;
        super.set__serialName(MimeTypes.BASE_TYPE_TEXT);
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", ""});
    }

    public String k() {
        return super.getString(this.f313298d + 2);
    }

    public String m() {
        return super.getString(this.f313298d + 0);
    }

    public String o() {
        return super.getString(this.f313298d + 1);
    }
}
