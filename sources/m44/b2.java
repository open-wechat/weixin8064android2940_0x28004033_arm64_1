package m44;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.teenmode.ui.BindGuardianUI;
import com.tencent.mm.plugin.teenmode.ui.SettingsTeenModeMain;
import com.tencent.mm.plugin.teenmode.ui.TeenModePrivatePwdUI;
import com.tencent.mm.plugin.teenmode.ui.TeenModeVerifyPwdUI;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import wq4.rz;

/* loaded from: classes7.dex */
public class b2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f302468a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f302469b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t1 f302470c;

    public b2(t1 t1Var, r3 r3Var, Context context) {
        this.f302470c = t1Var;
        this.f302468a = r3Var;
        this.f302469b = context;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f302468a.dismiss();
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            return null;
        }
        rz rzVar = (rz) fVar.f66523d;
        boolean z16 = rzVar.f409400d;
        Context context = this.f302469b;
        if (z16) {
            Intent intent = new Intent(context, (Class<?>) TeenModePrivatePwdUI.class);
            intent.putExtra("intent_process", 1);
            MMWizardActivity.P6(context, intent, (nt0.b2.X() && this.f302470c.Hd() == null) ? new Intent(context, (Class<?>) BindGuardianUI.class) : new Intent(context, (Class<?>) SettingsTeenModeMain.class));
            return null;
        }
        if (!rzVar.f409401e) {
            MMWizardActivity.P6(context, new Intent(context, (Class<?>) TeenModeVerifyPwdUI.class), new Intent(context, (Class<?>) SettingsTeenModeMain.class));
            return null;
        }
        Intent intent2 = new Intent(context, (Class<?>) TeenModePrivatePwdUI.class);
        intent2.putExtra("intent_process", 3);
        Context context2 = this.f302469b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService$4", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/teenmode/model/TeenModeService$4", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return null;
    }
}
