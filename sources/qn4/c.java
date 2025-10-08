package qn4;

import com.tencent.mm.protobuf.j;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class c extends a {

    /* renamed from: d, reason: collision with root package name */
    public final int f338299d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "appmsg", "", 8, false, bn4.b.class, null), j.e(0, "ShakePageResult", "", 1, false, null), j.e(0, "fromusername", "", 1, false, null), j.e(0, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", 2, false, null), j.d(0, "appinfo", "", 8, false, b.class, null), j.e(0, "commenturl", "", 1, false, null), j.d(0, "liteappmsg", "", 8, false, fn4.d.class, null), j.d(0, "gamesharecardmsg", "", 8, false, fn4.b.class, null)});
        this.f338299d = iAppendAttrs;
        super.set__serialName("msg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, "", null, 0, null, null, null, null});
    }

    public String getFromUsername() {
        return super.getString(this.f338299d + 2);
    }

    public b k() {
        return (b) super.getCustom(this.f338299d + 4);
    }

    public bn4.b m() {
        return (bn4.b) super.getCustom(this.f338299d + 0);
    }

    public fn4.b o() {
        return (fn4.b) super.getCustom(this.f338299d + 7);
    }

    public fn4.d p() {
        return (fn4.d) super.getCustom(this.f338299d + 6);
    }

    public void r(bn4.b bVar) {
        super.set(this.f338299d + 0, bVar);
    }

    public void s(fn4.b bVar) {
        super.set(this.f338299d + 7, bVar);
    }

    public void t(fn4.d dVar) {
        super.set(this.f338299d + 6, dVar);
    }
}
