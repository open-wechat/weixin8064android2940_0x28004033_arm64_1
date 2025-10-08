package rs;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gp3.j;
import xn4.w;

/* loaded from: classes7.dex */
public class f extends j {

    /* renamed from: d, reason: collision with root package name */
    public g73.d f348877d;

    /* renamed from: e, reason: collision with root package name */
    public w f348878e;

    /* renamed from: f, reason: collision with root package name */
    public final int f348879f;

    public f() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "msgId", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "msgSvrId", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "msgTalker", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "msgSender", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "recordInfoXml", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appBrandChatType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fromScene", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "favLocalId", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "showShare", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "embeddedNum", "", 2, false, null)});
        this.f348879f = iAppendAttrs;
        super.set__serialName("RecordDetailUIParams");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0L, null, "", "", "", "", 0, 0, null, Boolean.TRUE, 1});
    }

    public void A(String str) {
        super.set(this.f348879f + 3, str);
    }

    public void B(Long l16) {
        super.set(this.f348879f + 1, l16);
    }

    public void C(String str) {
        super.set(this.f348879f + 2, str);
    }

    public void D(String str) {
        super.set(this.f348879f + 4, str);
    }

    public void E(boolean z16) {
        super.set(this.f348879f + 9, Boolean.valueOf(z16));
    }

    public void G(String str) {
        super.set(this.f348879f + 5, str);
    }

    public String getTitle() {
        return super.getString(this.f348879f + 5);
    }

    public int k() {
        return super.getInteger(this.f348879f + 10);
    }

    public Integer m() {
        return super.getIntegerWrapper(this.f348879f + 8);
    }

    public int o() {
        return super.getInteger(this.f348879f + 7);
    }

    public long p() {
        return super.getLong(this.f348879f + 0);
    }

    public String r() {
        return super.getString(this.f348879f + 3);
    }

    public Long s() {
        return super.getLongWrapper(this.f348879f + 1);
    }

    public String t() {
        return super.getString(this.f348879f + 2);
    }

    public String u() {
        return super.getString(this.f348879f + 4);
    }

    public boolean w() {
        return super.getBoolean(this.f348879f + 9);
    }

    public void x(int i16) {
        super.set(this.f348879f + 10, Integer.valueOf(i16));
    }

    public void y(int i16) {
        super.set(this.f348879f + 7, Integer.valueOf(i16));
    }

    public void z(long j16) {
        super.set(this.f348879f + 0, Long.valueOf(j16));
    }
}
