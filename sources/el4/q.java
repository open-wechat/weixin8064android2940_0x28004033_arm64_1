package el4;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.welab.ui.WelabMainUI;
import com.tencent.mm.sdk.platformtools.a3;
import fl4.x;
import java.util.ArrayList;
import java.util.Collections;

@cv4.b
/* loaded from: classes9.dex */
public class q extends w implements x {
    public boolean aa() {
        ll4.h.f298711c.getClass();
        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
        return ke0.a.g().b(266267, 266241) && !da();
    }

    public boolean da() {
        ll4.h.f298711c.getClass();
        if (a3.d().getBoolean("key_has_enter_welab", false)) {
            return false;
        }
        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
        return ke0.a.g().b(266267, 266241);
    }

    public void fa(Context context, Intent intent) {
        intent.setClass(context, WelabMainUI.class);
        intent.putExtra("para_from_with_red_point", (aa() || da()) ? 1 : 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/welab/api/LabUIExporter", "startWelabUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/welab/api/LabUIExporter", "startWelabUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
