package w31;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.plugin.address.model.RcptItem;
import com.tencent.mm.plugin.address.ui.m1;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$SelectRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;
import o01.f0;
import ph5.n0;
import rd5.t0;

@cv4.b
/* loaded from: classes.dex */
public final class l extends bv4.w implements f {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f388763d = oh5.h.a(g.f388748d);

    public final f0 aa() {
        return (f0) ((oh5.n) this.f388763d).getValue();
    }

    public void da(Context context, AddressSelectorContract$SelectRequest request, di5.l onSelect, di5.a onCancel) {
        String strE0;
        boolean z16;
        ArrayList arrayList;
        Object obj;
        String str;
        boolean zB;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(onSelect, "onSelect");
        kotlin.jvm.internal.o.g(onCancel, "onCancel");
        if (!kotlin.jvm.internal.o.b(Looper.getMainLooper(), Looper.myLooper())) {
            ((t0) t0.f344539d).B(new i(this, context, request, onSelect, onCancel));
            return;
        }
        c0 c0Var = new c0();
        h0 h0Var = new h0();
        ArrayList arrayList2 = request.f74297e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            strE0 = "\u5317\u4eac\u5e02";
        } else {
            c cVar = request.f74296d;
            ArrayList arrayList3 = new ArrayList(cVar.f388747d);
            ArrayList arrayList4 = request.f74297e;
            kotlin.jvm.internal.o.d(arrayList4);
            int i16 = cVar.f388747d;
            int i17 = 0;
            RcptItem rcptItemC = null;
            while (i17 < i16) {
                String str2 = (String) n0.Y(arrayList4, i17);
                f0 f0VarAa = aa();
                String str3 = rcptItemC != null ? rcptItemC.f70007e : null;
                if (str3 == null) {
                    str3 = "";
                }
                List listE = f0VarAa.e(str3);
                if (str2 == null || str2.length() == 0) {
                    break;
                }
                int i18 = 0;
                while (true) {
                    if (i18 >= str2.length()) {
                        z16 = true;
                        break;
                    } else {
                        if (!Character.isDigit(str2.charAt(i18))) {
                            z16 = false;
                            break;
                        }
                        i18++;
                    }
                }
                if (z16) {
                    Iterator it = ((ArrayList) listE).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            arrayList = arrayList4;
                            obj = null;
                            break;
                        }
                        Object next = it.next();
                        RcptItem rcptItem = (RcptItem) next;
                        kotlin.jvm.internal.o.d(rcptItem);
                        String str4 = rcptItem.f70007e;
                        Iterator it5 = it;
                        if (str4.length() < str2.length()) {
                            arrayList = arrayList4;
                            zB = false;
                        } else {
                            if (str4.length() > str2.length()) {
                                arrayList = arrayList4;
                                int i19 = 0;
                                str = str2;
                                for (int length = str4.length() - str2.length(); i19 < length; length = length) {
                                    str = str + '0';
                                    i19++;
                                }
                            } else {
                                arrayList = arrayList4;
                                str = str2;
                            }
                            zB = kotlin.jvm.internal.o.b(str4, str);
                        }
                        if (zB) {
                            obj = next;
                            break;
                        } else {
                            it = it5;
                            arrayList4 = arrayList;
                        }
                    }
                    RcptItem rcptItem2 = (RcptItem) obj;
                    if (rcptItem2 == null) {
                        break;
                    }
                    rcptItemC = rcptItem2;
                    i17++;
                    arrayList4 = arrayList;
                } else {
                    arrayList = arrayList4;
                    RcptItem rcptItemB = aa().b(listE, str2);
                    if (rcptItemB == null) {
                        break;
                    }
                    rcptItemC = rcptItemB;
                    i17++;
                    arrayList4 = arrayList;
                }
            }
            if (rcptItemC == null) {
                strE0 = "\u5317\u4eac\u5e02 \u5317\u4eac\u5e02 \u4e1c\u57ce\u533a";
            } else {
                do {
                    arrayList3.add(0, rcptItemC);
                    rcptItemC = aa().c(rcptItemC.f70010h);
                } while (rcptItemC != null);
                while (arrayList3.size() < Math.max(cVar.f388747d, 3)) {
                    RcptItem rcptItem3 = (RcptItem) n0.X(aa().e(((RcptItem) n0.g0(arrayList3)).f70007e));
                    if (rcptItem3 == null) {
                        break;
                    } else {
                        arrayList3.add(arrayList3.size(), rcptItem3);
                    }
                }
                strE0 = n0.e0(arrayList3, " ", null, null, 0, null, h.f388749d, 30, null);
            }
        }
        m1 m1Var = new m1(context, strE0, new j(c0Var, onSelect, this, request, h0Var), request.f74296d.f388747d, aa(), request.f74298f, null);
        h0Var.f292782d = m1Var;
        m1Var.f341338o = new k(c0Var, onCancel, h0Var);
        m1Var.show();
    }
}
