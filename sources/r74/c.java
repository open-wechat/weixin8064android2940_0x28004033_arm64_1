package r74;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.pluginsdk.model.app.t4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class c implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f342975a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f342976b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t4 f342977c;

    public c(Context context, Intent intent, t4 t4Var) {
        this.f342975a = context;
        this.f342976b = intent;
        this.f342977c = t4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        t4 t4Var = this.f342977c;
        try {
            Context context = this.f342975a;
            Intent intent = this.f342976b;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/ting/helper/Ting3rdJumperHelper$launchQQMusic$1", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/ting/helper/Ting3rdJumperHelper$launchQQMusic$1", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (t4Var != null) {
                t4Var.a(true, false);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Ting3rdJumperHelper", e16, "launchQQMusic exception", new Object[0]);
            if (t4Var != null) {
                t4Var.a(false, false);
            }
        }
    }
}
