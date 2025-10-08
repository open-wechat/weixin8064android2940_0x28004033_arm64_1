package kl4;

import android.view.View;
import com.tencent.mm.plugin.welab.ui.WelabAppInfoUI;
import com.tencent.mm.sdk.platformtools.m2;
import dl4.q;
import dl4.y;
import fl4.w;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WelabAppInfoUI f291328d;

    public c(WelabAppInfoUI welabAppInfoUI) {
        this.f291328d = welabAppInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/welab/ui/WelabAppInfoUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("open func ");
        WelabAppInfoUI welabAppInfoUI = this.f291328d;
        sb6.append(welabAppInfoUI.f177887e);
        m2.j("WelabAppInfoUI", sb6.toString(), null);
        q qVar = q.f214902c;
        String str = welabAppInfoUI.f177887e;
        w wVarE = qVar.e(str);
        if (wVarE != null) {
            m2.j("WelabMgr", "use custome opener to open " + str, null);
            wVarE.Cb(welabAppInfoUI, str);
        } else {
            m2.j("WelabMgr", "use default opener open " + str, null);
            if (qVar.b(str).field_Type == 2) {
                w wVar = qVar.f214903a;
                if (wVar != null) {
                    wVar.Cb(welabAppInfoUI, str);
                } else {
                    m2.e("WelabMgr", "defaultWeAppOpener is null!", null);
                }
            } else {
                m2.e("WelabMgr", "can not find opener for " + str, null);
            }
        }
        y.b(welabAppInfoUI.f177887e, 7, welabAppInfoUI.f177890h);
        ie0.a.h(this, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
