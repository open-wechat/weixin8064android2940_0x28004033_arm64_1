package te2;

import android.content.res.Resources;
import android.text.Editable;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.x24;
import wq4.xr1;

/* loaded from: classes.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f364077d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(o2 o2Var) {
        super(0);
        this.f364077d = o2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v1, types: [te2.l0] */
    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        w wVar;
        ?? linkedList;
        xr1 xr1Var;
        Editable text;
        o2 o2Var = this.f364077d;
        f fVar = o2Var.f363997f;
        if (fVar != null) {
            EditText editText = o2Var.C;
            x0 x0Var = (x0) fVar;
            x0Var.f364113n = x8.D1((editText == null || (text = editText.getText()) == null) ? null : text.toString(), 0);
            x0Var.f(x0Var.f364110h, true);
        }
        f fVar2 = o2Var.f363997f;
        if (((fVar2 == null || (xr1Var = ((x0) fVar2).f364125z) == null || xr1Var.getInteger(0) != 2) ? false : true) && (wVar = o2Var.W) != null) {
            xr1 xr1Var2 = fVar2 != null ? ((x0) fVar2).f364125z : null;
            LinkedList linkedListN = fVar2 != null ? ((x0) fVar2).n() : null;
            String str = wVar.f364095b;
            if (xr1Var2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "updateWinnerCnt but prizeMethod is null", null);
            } else if (xr1Var2.getInteger(0) != 2) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "updateWinnerCnt but prize_type:" + xr1Var2.getInteger(0) + " is error!", null);
            } else {
                if (linkedListN != null) {
                    linkedList = new ArrayList();
                    for (Object obj : linkedListN) {
                        if (((t2) obj).f364069a) {
                            linkedList.add(obj);
                        }
                    }
                } else {
                    linkedList = new LinkedList();
                }
                o2 o2Var2 = wVar.f364094a;
                f fVar3 = o2Var2.f363997f;
                int i16 = fVar3 != null ? ((x0) fVar3).f364113n : 0;
                ?? r86 = l0.f363972a;
                x24 x24Var = (x24) xr1Var2.getCustom(2);
                int iC = r86.c(x24Var != null ? Integer.valueOf(x24Var.getInteger(0)) : null, i16, linkedList);
                Iterator it = linkedList.iterator();
                int integer = 0;
                while (it.hasNext()) {
                    integer += ((t2) it.next()).f364071c.getInteger(1);
                }
                TextView textView = o2Var2.f364011r1;
                if (textView != null) {
                    textView.setText(String.valueOf(iC));
                }
                x24 x24Var2 = (x24) xr1Var2.getCustom(2);
                if (x24Var2 != null && x24Var2.getInteger(0) == 1) {
                    boolean z16 = integer < i16;
                    String string = o2Var2.f363996e.getResources().getString(R.string.liz);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    o2Var2.r(z16, string);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
