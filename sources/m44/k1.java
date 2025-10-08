package m44;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.teenmode.ui.SettingsTeenModeIntro;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import nt0.ac;
import wq4.b4;

/* loaded from: classes6.dex */
public final class k1 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 addMsgInfo) {
        String strK;
        Activity activity;
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        if (rg0.j1.a()) {
            b4 b4Var = addMsgInfo.f66635a;
            if (b4Var != null && b4Var.f395286g == 10002) {
                String strG = yy0.j1.g(b4Var.f395287h);
                zn4.e eVar = new zn4.e();
                kotlin.jvm.internal.o.d(strG);
                eVar.fromXml(strG);
                zn4.d dVarK = eVar.k();
                if (dVarK != null) {
                    if ((vc5.h.f380943a.a(dVarK.o(), vn.w0.k(), "MicroMsg.ShowTeenageModeStaticSysCmdMsgNewXmlListener", false) || kotlin.jvm.internal.o.b(dVarK.o(), "uuidtest")) && (strK = dVarK.k()) != null) {
                        String strM = dVarK.m();
                        boolean zEquals = strM != null ? strM.equals("1") : false;
                        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
                        if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
                            WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
                            activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
                        }
                        if (activity != null) {
                            Intent intent = new Intent(a3.f181960a, (Class<?>) SettingsTeenModeIntro.class);
                            intent.putExtra("IntentKey_DeadlineWord", strK);
                            intent.putExtra("IntentKey_Title", activity.getString(R.string.o7m));
                            intent.putExtra("IntentKey_BackIconRes", R.raw.close_cross);
                            intent.putExtra("IntentKey_ForceDisplay", zEquals);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(intent);
                            Collections.reverse(arrayList);
                            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/model/ShowTeenageModeStaticSysCmdMsgNewXmlListener", "onRecieveMsg", "(Lcom/tencent/mm/modelbase/IMessageExtension$AddMsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            activity.startActivity((Intent) arrayList.get(0));
                            ie0.a.f(activity, "com/tencent/mm/plugin/teenmode/model/ShowTeenageModeStaticSysCmdMsgNewXmlListener", "onRecieveMsg", "(Lcom/tencent/mm/modelbase/IMessageExtension$AddMsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        }
                    }
                }
            }
        }
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
    }
}
