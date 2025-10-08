package x60;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.c2;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.pluginsdk.model.l0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes6.dex */
public final class f implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f420915a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f420916b;

    public f(d2 d2Var, g gVar) {
        this.f420915a = d2Var;
        this.f420916b = gVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.l0
    public void a(Context context) {
        f0 f0Var;
        o.g(context, "context");
        c2 c2Var = this.f420915a.f178987j;
        Intent intent = c2Var != null ? c2Var.f178968d : null;
        if (intent != null) {
            Intent intentCreateChooser = Intent.createChooser(intent, context.getString(R.string.f48488o24));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentCreateChooser);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/openway/OpenWayFeatureService$shareChattingToOtherApp$1$2$1$1", "onClick", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/feature/openway/OpenWayFeatureService$shareChattingToOtherApp$1$2$1$1", "onClick", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e(this.f420916b.f420917d, "launch chooser but intent is null", null);
        }
    }
}
