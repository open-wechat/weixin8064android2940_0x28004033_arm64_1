package u72;

import android.widget.CompoundButton;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class d implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ e f370723a;

    /* renamed from: b */
    public final /* synthetic */ Object f370724b;

    public d(e eVar, Object obj) {
        this.f370723a = eVar;
        this.f370724b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        o.g(buttonView, "buttonView");
        Object obj = this.f370724b;
        e eVar = this.f370723a;
        if (z16) {
            if (!eVar.f370726e.contains(obj)) {
                eVar.f370726e.add(obj);
            }
        } else if (eVar.f370726e.contains(obj)) {
            eVar.f370726e.remove(obj);
        }
        di5.l lVar = eVar.f370729h;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(!eVar.f370726e.isEmpty()));
        }
    }
}
