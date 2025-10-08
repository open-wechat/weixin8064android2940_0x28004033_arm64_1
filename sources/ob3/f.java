package ob3;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.g0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class f implements g0 {

    /* renamed from: a */
    public final /* synthetic */ j f317666a;

    public f(j jVar) {
        this.f317666a = jVar;
    }

    @Override // com.tencent.mm.ui.base.preference.g0
    public void a(View view, Preference preference) {
        if (view != null && preference != null) {
            j jVar = this.f317666a;
            jVar.f317679o.put(view, new WeakReference(preference));
            Set setEntrySet = jVar.f317679o.entrySet();
            o.f(setEntrySet, "<get-entries>(...)");
            Iterator it = setEntrySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                Preference preference2 = (Preference) ((WeakReference) entry.getValue()).get();
                if (o.b(preference2 != null ? preference2.f186190q : null, preference.f186190q)) {
                    if (!o.b(entry.getKey(), view)) {
                        jVar.f317679o.remove(entry.getKey());
                    }
                }
            }
        }
        if (m2.k()) {
            Objects.toString(view);
        }
    }
}
