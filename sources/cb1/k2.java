package cb1;

import android.graphics.drawable.Drawable;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes8.dex */
public class k2 extends LinkedList {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f21586d;

    public k2(r2 r2Var) {
        this.f21586d = r2Var;
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public boolean remove(Object obj) {
        boolean zRemove = super.remove(obj);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.StackedBlinkingCapsuleBarPart", "resetBlinkState", null);
        r2 r2Var = this.f21586d;
        l2 l2Var = (l2) r2Var.f21662d.peekFirst();
        if (l2Var == null || l2Var.f21603m != 1) {
            CharSequence charSequence = l2Var == null ? null : l2Var.f21598e;
            g gVar = (g) r2Var;
            boolean zP = gVar.p();
            w0 w0Var = gVar.f21541f;
            if (!zP) {
                w0Var.b(charSequence);
            }
            Drawable drawable = l2Var != null ? l2Var.f21597d : null;
            gVar.f21542g = drawable;
            if (!gVar.p()) {
                w0Var.c(drawable);
            }
            int i16 = l2Var == null ? Integer.MIN_VALUE : l2Var.f21602i;
            gVar.f21543h = i16;
            if (!gVar.p()) {
                w0Var.f(i16, false);
            }
        } else {
            g gVar2 = (g) r2Var;
            boolean zP2 = gVar2.p();
            w0 w0Var2 = gVar2.f21541f;
            if (!zP2) {
                w0Var2.j(false);
            }
            if (l2Var.f21601h != null) {
                int i17 = l2Var.f21602i;
                gVar2.f21543h = i17;
                if (!gVar2.p()) {
                    w0Var2.f(i17, true);
                }
                Map map = l2Var.f21601h;
                gVar2.f21544i = ((a) map.get("key_type")).ordinal();
                if (!gVar2.p()) {
                    w0Var2.e(map);
                }
                long jLongValue = ((Long) l2Var.f21601h.get("key_show_duration")).longValue();
                l2$$c l2__c = new l2$$c(l2Var);
                l2Var.f21604n = l2__c;
                x3.i(l2__c, jLongValue);
            }
        }
        return zRemove;
    }
}
