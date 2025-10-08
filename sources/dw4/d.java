package dw4;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final List f216885a = new ArrayList();

    public d a(String str) {
        ((ArrayList) this.f216885a).add(str);
        return this;
    }

    public void b(View view) {
        if (view != null) {
            List list = this.f216885a;
            if (((ArrayList) list).size() <= 0) {
                return;
            }
            Iterator it = ((ArrayList) list).iterator();
            String str = "";
            while (it.hasNext()) {
                str = str + ((String) it.next()) + ",";
            }
            view.setContentDescription(str);
        }
    }
}
