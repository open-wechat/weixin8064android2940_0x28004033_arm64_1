package k31;

import android.view.View;
import cb1.i;
import cb1.v;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandCapsuleHomeButton;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f285976d;

    public b(k6 k6Var) {
        this.f285976d = k6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/game/litegame/LiteGameCapsuleWidget$setWidgetClickEvent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.LiteGameCapsuleWidget", "this is home button click", null);
        v vVar = this.f285976d.f70493y;
        if (vVar != null) {
            i iVar = vVar.f21685c;
            if (iVar == null) {
                o.o("capsuleBarView");
                throw null;
            }
            AppBrandCapsuleHomeButton capsuleHomeButton = iVar.getCapsuleHomeButton();
            o.f(capsuleHomeButton, "getCapsuleHomeButton(...)");
            capsuleHomeButton.performClick();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/game/litegame/LiteGameCapsuleWidget$setWidgetClickEvent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
