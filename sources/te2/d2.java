package te2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f363893d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(o2 o2Var) {
        super(2);
        this.f363893d = o2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException, Resources.NotFoundException, NumberFormatException {
        int i16;
        g gVar;
        b bVar = (b) obj;
        int iIntValue = ((Number) obj2).intValue();
        o2 o2Var = this.f363893d;
        if (bVar != null) {
            f fVar = o2Var.f363997f;
            if (fVar != null) {
                x0 x0Var = (x0) fVar;
                e eVar = x0Var.f364124y;
                eVar.getClass();
                LinkedList linkedList = eVar.f363908i;
                Iterator it = linkedList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    i16 = bVar.f363867c;
                    boolean z16 = false;
                    if (!zHasNext) {
                        break;
                    }
                    b bVar2 = (b) it.next();
                    if (bVar2.f363867c == i16) {
                        z16 = true;
                    }
                    bVar2.f363869e = z16;
                }
                eVar.f363912m = i16;
                LinkedList linkedList2 = eVar.f363910k;
                linkedList2.clear();
                linkedList2.addAll(linkedList);
                linkedList2.addAll(eVar.f363909j);
                int i17 = bVar.f363867c;
                if (i17 != 3) {
                    x0Var.f364112m = "";
                }
                if (i17 != 6) {
                    x0Var.f364116q = null;
                }
                x0Var.f364110h = i17;
                x0Var.f364111i = bVar.f363865a;
                x0Var.f(i17, false);
                if (x0Var.f364108f && x0Var.f364110h == 4 && (gVar = x0Var.f364109g) != null) {
                    ((o2) gVar).o(0, 0, com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.doq), null);
                }
            }
            o2Var.l(bVar);
            int i18 = bVar.f363867c;
            if (i18 == 1) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433882g, "");
            } else if (i18 == 2) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433884i, "");
            } else if (i18 == 3) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433883h, "");
            } else if (i18 == 5) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433892t, "");
            }
        }
        o3 o3Var = o2Var.K;
        if (o3Var != null) {
            o3Var.z();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateViewCallback", "chooserLotteryType " + bVar + ", pos:" + iIntValue, null);
        return oh5.f0.f319900a;
    }
}
