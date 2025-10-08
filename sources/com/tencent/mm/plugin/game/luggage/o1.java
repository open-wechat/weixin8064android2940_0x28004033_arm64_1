package com.tencent.mm.plugin.game.luggage;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;

@ve0.a
/* loaded from: classes6.dex */
class o1 implements com.tencent.mm.ipcinvoker.j {
    private o1() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("action_id");
        String string = bundle.getString("preload_url");
        if (i16 == 1) {
            Class cls = (Class) bundle.getSerializable("webcore_impl_class");
            if (TextUtils.isEmpty(string) || cls == null) {
                return;
            }
            p1.e(cls, string, new n1(this, rVar));
            return;
        }
        if (i16 == 2) {
            if (x8.K0(string)) {
                p1.b();
                return;
            } else {
                p1.f(string);
                return;
            }
        }
        if (i16 != 3) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("preload_success", p1.d(string));
        bundle2.putBoolean("has_preload", p1.c(string) != null);
        rVar.a(bundle2);
    }
}
