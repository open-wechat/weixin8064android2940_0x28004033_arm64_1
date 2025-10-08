package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.fp2;
import wq4.hp2;
import wq4.ip2;
import wq4.jp2;
import wq4.kp2;
import wq4.n47;

/* loaded from: classes2.dex */
public final class r60 {

    /* renamed from: a */
    public final long f127624a;

    /* renamed from: b */
    public com.tencent.mm.protobuf.g f127625b;

    /* renamed from: c */
    public boolean f127626c;

    /* renamed from: e */
    public int f127628e;

    /* renamed from: h */
    public ip2 f127631h;

    /* renamed from: m */
    public final /* synthetic */ s60 f127636m;

    /* renamed from: d */
    public long f127627d = 5000;

    /* renamed from: f */
    public final List f127629f = new ArrayList();

    /* renamed from: g */
    public final List f127630g = new ArrayList();

    /* renamed from: i */
    public final List f127632i = new ArrayList();

    /* renamed from: j */
    public int f127633j = -1;

    /* renamed from: k */
    public List f127634k = new ArrayList();

    /* renamed from: l */
    public List f127635l = new ArrayList();

    public r60(s60 s60Var, long j16) {
        this.f127636m = s60Var;
        this.f127624a = j16;
    }

    public final void a(List list, int i16, n47 n47Var) {
        int size = list.size();
        while (i16 < size) {
            kp2 kp2Var = (kp2) list.get(i16);
            ip2 ip2Var = new ip2();
            ip2Var.set(0, Long.valueOf(kp2Var.getLong(0)));
            ip2Var.set(1, Long.valueOf(kp2Var.getLong(1)));
            jp2 jp2Var = new jp2();
            jp2Var.set(0, Integer.valueOf(n47Var.f405387d));
            jp2Var.set(1, kp2Var.getString(2));
            ip2Var.getList(2).add(jp2Var);
            ((ArrayList) this.f127632i).add(ip2Var);
            i16++;
        }
    }

    public final void b(long j16, boolean z16) {
        Iterator it = ((ArrayList) this.f127629f).iterator();
        while (it.hasNext()) {
            fp2 fp2Var = (fp2) it.next();
            if (j16 >= fp2Var.getLong(2) && j16 < fp2Var.getLong(3)) {
                long j17 = fp2Var.getLong(3);
                long j18 = this.f127627d;
                if (j16 < j17 - j18 || z16) {
                    return;
                }
                b(j16 + j18, z16);
                return;
            }
        }
        this.f127626c = true;
        Activity context = this.f127636m.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        new g32.i(jzVar != null ? jzVar.J3() : null, j16, this.f127624a, this.f127628e, this.f127625b).j().i(new q60(this));
    }

    public final int c(long j16) {
        int i16 = -1;
        int i17 = 0;
        for (Object obj : this.f127632i) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            ip2 ip2Var = (ip2) obj;
            if (j16 >= ip2Var.getLong(0) && j16 < ip2Var.getLong(1)) {
                i16 = i17;
            }
            i17 = i18;
        }
        return i16;
    }

    public final int d(long j16, int i16, int i17) {
        if (i16 > i17) {
            return i16;
        }
        int i18 = (i16 + i17) / 2;
        ip2 ip2Var = (ip2) ((ArrayList) this.f127630g).get(i18);
        return (ip2Var.getLong(0) > j16 || j16 >= ip2Var.getLong(1)) ? j16 < ip2Var.getLong(0) ? d(j16, i16, i18 - 1) : d(j16, i18 + 1, i17) : i18;
    }

    public final void e(ip2 ip2Var) {
        n47 n47VarA;
        Object next;
        String string;
        s60 s60Var = this.f127636m;
        if (ip2Var == null || this.f127634k.size() == 0) {
            View view = s60Var.f127736f;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleUIC$SubtitleInfo", "showSubtitle", "(Lcom/tencent/mm/protocal/protobuf/FinderSubtitleSentence;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleUIC$SubtitleInfo", "showSubtitle", "(Lcom/tencent/mm/protocal/protobuf/FinderSubtitleSentence;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        hp2 hp2Var = (hp2) ph5.n0.X(this.f127634k);
        if (hp2Var == null || (n47VarA = n47.a(hp2Var.getInteger(0))) == null) {
            return;
        }
        hp2 hp2Var2 = (hp2) ph5.n0.Y(this.f127634k, 1);
        Object obj = null;
        n47 n47VarA2 = hp2Var2 != null ? n47.a(hp2Var2.getInteger(0)) : null;
        LinkedList list = ip2Var.getList(2);
        kotlin.jvm.internal.o.f(list, "getSentence_by_language(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (n47.a(((jp2) next).getInteger(0)) == n47VarA) {
                    break;
                }
            }
        }
        jp2 jp2Var = (jp2) next;
        if (jp2Var != null) {
            TextView textView = s60Var.f127737g;
            if (textView != null) {
                textView.setText(jp2Var.getString(1));
            }
            string = jp2Var.getString(1);
            TextView textView2 = s60Var.f127737g;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        } else {
            string = null;
        }
        TextView textView3 = s60Var.f127738h;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        if (n47VarA2 != null) {
            LinkedList list2 = ip2Var.getList(2);
            kotlin.jvm.internal.o.f(list2, "getSentence_by_language(...)");
            Iterator it5 = list2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                if (n47.a(((jp2) next2).getInteger(0)) == n47VarA2) {
                    obj = next2;
                    break;
                }
            }
            jp2 jp2Var2 = (jp2) obj;
            if (jp2Var2 != null && !kotlin.jvm.internal.o.b(string, jp2Var2.getString(1))) {
                TextView textView4 = s60Var.f127738h;
                if (textView4 != null) {
                    textView4.setText(jp2Var2.getString(1));
                }
                TextView textView5 = s60Var.f127738h;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
            }
        }
        TextView textView6 = s60Var.f127737g;
        if (!(textView6 != null && textView6.getVisibility() == 0)) {
            TextView textView7 = s60Var.f127738h;
            if (!(textView7 != null && textView7.getVisibility() == 0)) {
                View view2 = s60Var.f127736f;
                if (view2 == null) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleUIC$SubtitleInfo", "showSubtitle", "(Lcom/tencent/mm/protocal/protobuf/FinderSubtitleSentence;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleUIC$SubtitleInfo", "showSubtitle", "(Lcom/tencent/mm/protocal/protobuf/FinderSubtitleSentence;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
        }
        View view3 = s60Var.f127736f;
        if (view3 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleUIC$SubtitleInfo", "showSubtitle", "(Lcom/tencent/mm/protocal/protobuf/FinderSubtitleSentence;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleUIC$SubtitleInfo", "showSubtitle", "(Lcom/tencent/mm/protocal/protobuf/FinderSubtitleSentence;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List f(wq4.jp2 r25, android.graphics.Paint r26) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.r60.f(wq4.jp2, android.graphics.Paint):java.util.List");
    }

    public final void g(fp2 subtitle) {
        kotlin.jvm.internal.o.g(subtitle, "subtitle");
        ((ArrayList) this.f127629f).add(subtitle);
        Iterator it = subtitle.getList(4).iterator();
        while (it.hasNext()) {
            ip2 ip2Var = (ip2) it.next();
            kotlin.jvm.internal.o.d(ip2Var);
            long j16 = ip2Var.getLong(0);
            List list = this.f127630g;
            int iD = d(j16, 0, ((ArrayList) list).size() - 1);
            ip2 ip2Var2 = (ip2) ph5.n0.Y(list, iD);
            if (ip2Var2 == null || ip2Var.getLong(0) != ip2Var2.getLong(0)) {
                ((ArrayList) list).add(iD, ip2Var);
            } else {
                ((ArrayList) list).set(iD, ip2Var);
            }
        }
    }

    public final List h(String str, List list) {
        if ((str == null || str.length() == 0) || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            int i17 = i16 + 1;
            String string = ((kp2) it.next()).getString(2);
            if (string != null) {
                int iIntValue = i16 > 0 ? ((Number) arrayList.get(i16 - 1)).intValue() : 0;
                String strSubstring = str.substring(iIntValue);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                int I = wk5.n0.I(strSubstring, string, 0, false, 6, null);
                int i18 = I != -1 ? iIntValue + I : -1;
                if (i18 != -1) {
                    arrayList.add(Integer.valueOf(i18 + string.length()));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderSubtitleUIC", "find position err, objectid : " + this.f127624a + ", text : " + str + ", str : " + string, null);
                }
            }
            i16 = i17;
        }
        return arrayList;
    }
}
