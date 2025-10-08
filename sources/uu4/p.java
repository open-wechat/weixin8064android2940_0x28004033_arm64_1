package uu4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class p extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f376144e = {l0.getCreateSQLs(o.f376143p, "EmojiSuggestDescInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f376145d;

    public p(i0 i0Var) {
        super(i0Var, o.f376143p, "EmojiSuggestDescInfo", null);
        this.f376145d = i0Var;
    }

    public boolean x0(ArrayList arrayList) {
        long jB;
        xu4.a0 a0Var;
        if (arrayList == null || arrayList.isEmpty()) {
            m2.j("MicroMsg.emoji.EmojiDescMapStorage", "group list is null.", null);
            return false;
        }
        i0 i0Var = this.f376145d;
        if (i0Var instanceof xu4.a0) {
            a0Var = (xu4.a0) i0Var;
            jB = a0Var.b(Thread.currentThread().getId());
        } else {
            jB = -1;
            a0Var = null;
        }
        i0Var.delete("EmojiSuggestDescInfo", "", null);
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            ArrayList arrayList2 = (ArrayList) it.next();
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    String str = (String) it5.next();
                    if (!x8.K0(str)) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(i16);
                        sb6.append("");
                        insert(new o(i16 + "", str));
                    }
                }
                i16++;
            }
        }
        if (a0Var != null) {
            a0Var.h(jB);
        }
        return false;
    }
}
