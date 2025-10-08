package h24;

import java.util.List;
import wq4.x16;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a */
    public final String f258551a;

    /* renamed from: b */
    public final List f258552b;

    public h(String label, List storyInfos) {
        kotlin.jvm.internal.o.g(label, "label");
        kotlin.jvm.internal.o.g(storyInfos, "storyInfos");
        this.f258551a = label;
        this.f258552b = storyInfos;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        for (e24.h hVar : this.f258552b) {
            String str = null;
            x16 x16Var = hVar.f218047p.G0().f403696h.f406187e.size() > 0 ? (x16) hVar.f218047p.G0().f403696h.f406187e.get(0) : null;
            StringBuilder sb7 = new StringBuilder("\t[date=");
            sb7.append(hVar.field_date);
            sb7.append(" localId=");
            sb7.append((int) hVar.f218047p.systemRowid);
            sb7.append(", storyId=");
            sb7.append(hVar.f218047p.field_storyID);
            sb7.append(", thumb=");
            sb7.append(x16Var != null ? x16Var.f413921h : null);
            sb7.append(", video=");
            if (x16Var != null) {
                str = x16Var.f413919f;
            }
            sb7.append(str);
            sb7.append("]\n");
            sb6.append(sb7.toString());
        }
        return "[" + this.f258551a + "] \n " + ((Object) sb6);
    }
}
