package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI;
import java.util.Map;
import nt0.n8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class v5 extends xs4.f {
    public v5(CleanNewUI cleanNewUI, int i16, Map map, String str) {
        super(i16, map, str);
    }

    @Override // xs4.f
    public void a() {
        try {
            new JSONObject(this.f427513c);
            n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_CLEANUI_QQMGRINFO_STRING, this.f427513c);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CleanNewUI", e16, "", new Object[0]);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(714L, 6L, 1L, false);
        }
    }
}
