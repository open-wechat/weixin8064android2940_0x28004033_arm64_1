package o94;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.HashMap;
import java.util.Map;
import nt0.w1;
import rg0.j1;

@cv4.b
/* loaded from: classes.dex */
public class z extends bv4.w implements h94.a0 {
    public boolean aa() {
        return (cv0.c.f((String) j1.u().d().l(274436, null)) || (((w1.k() & 67108864) > 0L ? 1 : ((w1.k() & 67108864) == 0L ? 0 : -1)) > 0)) ? false : true;
    }

    public void da(Context context, int i16, Bundle bundle, String str, gj4.a aVar) {
        boolean z16;
        boolean z17;
        j1.u().d().x(y2.USERINFO_TOP_STORY_LAST_ENTER_TAB_REC_INT, 110);
        j1.u().d().x(y2.USERINFO_TOP_STORY_HAS_HAOKAN_RESULT_INT, 1);
        Map map = aVar.f247333a;
        boolean z18 = false;
        if (map != null) {
            try {
                z16 = Boolean.parseBoolean(String.valueOf(map.get("isJumpTabFindWhenBack")));
                try {
                    z17 = Boolean.parseBoolean(String.valueOf(map.get("isJumpTabHaoKan")));
                    try {
                        if (map.containsKey("category")) {
                            bundle.putInt("key_forceEnterTabCategory", x8.O(String.valueOf(map.get("category")), -1));
                        }
                        bundle.putBoolean("key_is_jump_tab_find_when_back", z16);
                        bundle.putBoolean("key_is_jump_tab_haokan", z17);
                    } catch (Exception e16) {
                        e = e16;
                        m2.n("MicroMsg.TopStory.TopStoryUIServiceImpl", e, "startTopStoryHomeUI throw Exception", new Object[0]);
                        z18 = z16;
                        m2.j("MicroMsg.TopStory.TopStoryUIServiceImpl", "doHandleHaoKanAction: jumpToWow isJumpTabFindWhenBack:%s isJumpTabHaoKan:%s", Boolean.valueOf(z18), Boolean.valueOf(z17));
                        u.u(context, i16, bundle, str, map);
                    }
                } catch (Exception e17) {
                    e = e17;
                    z17 = false;
                }
            } catch (Exception e18) {
                e = e18;
                z16 = false;
                z17 = false;
            }
            z18 = z16;
        } else {
            map = new HashMap();
            z17 = false;
        }
        m2.j("MicroMsg.TopStory.TopStoryUIServiceImpl", "doHandleHaoKanAction: jumpToWow isJumpTabFindWhenBack:%s isJumpTabHaoKan:%s", Boolean.valueOf(z18), Boolean.valueOf(z17));
        u.u(context, i16, bundle, str, map);
    }
}
