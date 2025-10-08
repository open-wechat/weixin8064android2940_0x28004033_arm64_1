package da3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.pluginsdk.model.app.t4;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class b2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f209431a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f209432b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t4 f209433c;

    public b2(Context context, Intent intent, t4 t4Var) {
        this.f209431a = context;
        this.f209432b = intent;
        this.f209433c = t4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        t4 t4Var = this.f209433c;
        try {
            Context context = this.f209431a;
            Intent intent = this.f209432b;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/music/model/MusicUIUtil$doJumpToQQMusicPayment$4", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/music/model/MusicUIUtil$doJumpToQQMusicPayment$4", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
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
