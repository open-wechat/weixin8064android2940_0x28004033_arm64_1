package cn4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class h extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f25513d;

    public h() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "appid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "app_username", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, ConstantsKinda.INTENT_LITEAPP_PATH, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "scene_note", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "version_type", "", 2, false, null)});
        this.f25513d = iAppendAttrs;
        super.set__serialName("mini_app_info");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", 0, "", 0});
    }

    public String getAppId() {
        return super.getString(this.f25513d + 0);
    }

    public String getPath() {
        return super.getString(this.f25513d + 2);
    }

    public int getScene() {
        return super.getInteger(this.f25513d + 3);
    }

    public String k() {
        return super.getString(this.f25513d + 1);
    }

    public String m() {
        return super.getString(this.f25513d + 4);
    }

    public int o() {
        return super.getInteger(this.f25513d + 5);
    }
}
