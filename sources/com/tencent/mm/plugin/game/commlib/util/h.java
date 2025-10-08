package com.tencent.mm.plugin.game.commlib.util;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import java.util.HashSet;

@ve0.a
/* loaded from: classes6.dex */
class h implements com.tencent.mm.ipcinvoker.j {
    private h() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("action_id");
        if (i16 == 1) {
            ((HashSet) i.f131006c).add(bundle.getString("action_param"));
        } else {
            if (i16 != 2) {
                return;
            }
            ((HashSet) i.f131006c).remove(bundle.getString("action_param"));
        }
    }
}
