package kl4;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.welab.ui.WelabAppInfoUI;
import com.tencent.mm.plugin.welab.ui.WelabMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes9.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WelabMainUI f291336d;

    public l(WelabMainUI welabMainUI) {
        this.f291336d = welabMainUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/welab/ui/WelabMainUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        if (tag instanceof jl4.a) {
            jl4.a aVar = (jl4.a) tag;
            Intent intent = new Intent();
            intent.putExtra("para_appid", aVar.field_LabsAppId);
            ll4.h hVar = ll4.h.f298711c;
            intent.putExtra("para_from_with_red_point", hVar.a(aVar) ? 1 : 0);
            intent.setClass(this.f291336d, WelabAppInfoUI.class);
            WelabMainUI welabMainUI = this.f291336d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(welabMainUI, arrayList2.toArray(), "com/tencent/mm/plugin/welab/ui/WelabMainUI$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            welabMainUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(welabMainUI, "com/tencent/mm/plugin/welab/ui/WelabMainUI$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            String str = aVar.field_LabsAppId;
            ((HashMap) hVar.f298712a).put(str, 1);
            hVar.f298713b += "&" + str + "=1";
            j1.u().d().x(y2.USERINFO_WELAB_REDPOINT_STRING, hVar.f298713b);
            hVar.d();
            String str2 = (String) ((HashMap) WelabMainUI.f177904r).get(aVar.field_LabsAppId);
            if (!TextUtils.isEmpty(str2)) {
                jc3.i.ga().a(com.tencent.mm.plugin.newtips.model.i.c(str2));
            }
            m2.j("MicroMsg.WelabMainUI", "click " + aVar, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/welab/ui/WelabMainUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
