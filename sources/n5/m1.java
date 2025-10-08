package n5;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class m1 {

    /* renamed from: b, reason: collision with root package name */
    public View f308818b;

    /* renamed from: a, reason: collision with root package name */
    public final Map f308817a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f308819c = new ArrayList();

    public boolean equals(Object obj) {
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return this.f308818b == m1Var.f308818b && this.f308817a.equals(m1Var.f308817a);
    }

    public int hashCode() {
        return (this.f308818b.hashCode() * 31) + this.f308817a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f308818b + "\n") + "    values:";
        Map map = this.f308817a;
        for (String str2 : ((HashMap) map).keySet()) {
            str = str + "    " + str2 + ": " + ((HashMap) map).get(str2) + "\n";
        }
        return str;
    }
}
