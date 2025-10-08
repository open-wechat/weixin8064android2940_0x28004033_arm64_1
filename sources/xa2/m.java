package xa2;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.o;
import ya2.y;

/* loaded from: classes3.dex */
public class m extends j {

    /* renamed from: y */
    public final y f421866y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, y parentPanel, tb2.e liveData, View root, n92.c pluginAbility, n92.e micUserInterface, n92.d dVar) {
        super(context, liveData, root, pluginAbility, micUserInterface, dVar);
        o.g(context, "context");
        o.g(parentPanel, "parentPanel");
        o.g(liveData, "liveData");
        o.g(root, "root");
        o.g(pluginAbility, "pluginAbility");
        o.g(micUserInterface, "micUserInterface");
        this.f421866y = parentPanel;
    }

    @Override // xa2.j, xa2.e
    public x92.h j() {
        return new x92.h(this.f421840d, this.f421843g, new l(this));
    }

    @Override // xa2.e
    public void m() {
        this.f421866y.a();
    }
}
