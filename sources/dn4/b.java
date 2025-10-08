package dn4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes6.dex */
public class b extends gp3.j {
    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", 2, false, null)});
        super.set__serialName("finderGuarantee");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0});
    }
}
