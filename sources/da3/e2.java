package da3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.pluginsdk.model.app.t4;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class e2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f209450a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f209451b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t4 f209452c;

    public e2(Context context, Intent intent, t4 t4Var) {
        this.f209450a = context;
        this.f209451b = intent;
        this.f209452c = t4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        t4 t4Var = this.f209452c;
        try {
            Context context = this.f209450a;
            Intent intent = this.f209451b;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/music/model/MusicUIUtil$launchQQMusic$1", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/music/model/MusicUIUtil$launchQQMusic$1", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (t4Var != null) {
                t4Var.a(true, false);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MusicUIUtil", e16, "launchQQMusic exception", new Object[0]);
            if (t4Var != null) {
                t4Var.a(false, false);
            }
        }
    }
}
