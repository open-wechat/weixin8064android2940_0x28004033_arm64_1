package rt2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.s2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes10.dex */
public class n0 extends c {

    /* renamed from: f */
    public final st2.r f349492f;

    /* renamed from: g */
    public s2 f349493g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349492f = new st2.r();
        this.f349493g = s2.NORMAL;
    }

    public static /* synthetic */ void N3(n0 n0Var, c cVar, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        n0Var.M3(cVar, i16);
    }

    public final void L3(s2 newMode) {
        kotlin.jvm.internal.o.g(newMode, "newMode");
        Objects.toString(this.f349493g);
        newMode.toString();
        List listD0 = ph5.n0.D0(((LinkedHashMap) this.f349492f.f358925a).entrySet(), new st2.q());
        ArrayList arrayList = new ArrayList(ph5.d0.q(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getKey());
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ((c) it5.next()).K3(this.f349493g, newMode);
        }
        this.f349493g = newMode;
    }

    public final void M3(c uic, int i16) {
        kotlin.jvm.internal.o.g(uic, "uic");
        this.f349492f.f358925a.put(uic, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        st2.r rVar = this.f349492f;
        if (!rVar.f358925a.isEmpty()) {
            ((LinkedHashMap) rVar.f358925a).clear();
        }
        this.f349493g = s2.NORMAL;
    }
}
