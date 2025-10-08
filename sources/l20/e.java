package l20;

import android.content.Context;
import bv4.w;
import com.tencent.mm.model.gdpr.g;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import ma5.h;

@cv4.b
/* loaded from: classes6.dex */
public class e extends w implements m20.e {
    public void aa(Context context, com.tencent.mm.model.gdpr.a aVar, String str, com.tencent.mm.model.gdpr.b bVar) {
        if (context == null) {
            context = a3.f181960a;
        }
        if (!g.a()) {
            bVar.a(0);
        } else if (x8.K0(str)) {
            bVar.a(1);
        } else {
            h.a().i(new com.tencent.mm.model.gdpr.e(aVar, str, bVar)).K(new com.tencent.mm.model.gdpr.c(bVar, context, aVar, str));
        }
    }
}
