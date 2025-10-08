package np3;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;

/* loaded from: classes9.dex */
public class p extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f313300d;

    public p() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, DownloadInfo.PRIORITY, "", 2, false, null), com.tencent.mm.protobuf.j.d(0, MimeTypes.BASE_TYPE_TEXT, "", 8, false, n.class, null), com.tencent.mm.protobuf.j.d(0, "enableTips", "", 8, false, b.class, null), com.tencent.mm.protobuf.j.d(0, "check_type", "", 8, false, a.class, null), com.tencent.mm.protobuf.j.e(0, "swiperId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isInstalled", "", 7, false, null)});
        this.f313300d = iAppendAttrs;
        super.set__serialName("TipsItemData");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, new n(), new b(), new a(), "", Boolean.FALSE});
    }

    public int getPriority() {
        return super.getInteger(this.f313300d + 0);
    }

    public a k() {
        return (a) super.getCustom(this.f313300d + 3);
    }

    public b m() {
        return (b) super.getCustom(this.f313300d + 2);
    }

    public String o() {
        return super.getString(this.f313300d + 4);
    }

    public n p() {
        return (n) super.getCustom(this.f313300d + 1);
    }

    public boolean r() {
        return super.getBoolean(this.f313300d + 5);
    }

    public void s(boolean z16) {
        super.set(this.f313300d + 5, Boolean.valueOf(z16));
    }
}
