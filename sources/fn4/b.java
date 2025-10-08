package fn4;

import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import ym4.j;

/* loaded from: classes7.dex */
public class b extends j {

    /* renamed from: e */
    public final int f232239e;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "bizData", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, DownloadInfo.PRIORITY, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "gameShareId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "gameShareData", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isVideo", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "duration", "", 1, false, null)});
        this.f232239e = iAppendAttrs;
        super.set__serialName("gamesharecardmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, null, null});
    }

    public String k() {
        return super.getString(this.f232239e + 0);
    }

    public String m() {
        return super.getString(this.f232239e + 5);
    }

    public String o() {
        return super.getString(this.f232239e + 3);
    }

    public String p() {
        return super.getString(this.f232239e + 2);
    }

    public String r() {
        return super.getString(this.f232239e + 1);
    }

    public String s() {
        return super.getString(this.f232239e + 4);
    }

    public void t(String str) {
        super.set(this.f232239e + 0, str);
    }

    public void u(String str) {
        super.set(this.f232239e + 5, str);
    }

    public void w(String str) {
        super.set(this.f232239e + 3, str);
    }

    public void x(String str) {
        super.set(this.f232239e + 2, str);
    }

    public void y(String str) {
        super.set(this.f232239e + 1, str);
    }

    public void z(String str) {
        super.set(this.f232239e + 4, str);
    }
}
