package nd2;

import cc2.p8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.x60;
import wq4.y55;
import wq4.z55;

/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: e, reason: collision with root package name */
    public static boolean f310224e;

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f310225a;

    /* renamed from: b, reason: collision with root package name */
    public final tb2.e f310226b;

    /* renamed from: c, reason: collision with root package name */
    public final p8 f310227c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f310228d;

    public s0(MMActivity activity, tb2.e liveData, p8 helper) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f310225a = activity;
        this.f310226b = liveData;
        this.f310227c = helper;
        new LinkedList();
        this.f310228d = new ArrayList();
    }

    public final void a(x60 x60Var, String str, int i16, long j16, long j17) {
        x60Var.set(6, Boolean.TRUE);
        x60Var.set(11, str);
        LinkedList list = x60Var.getList(4);
        y55 y55Var = new y55();
        y55Var.set(0, Integer.valueOf(i16));
        y55Var.set(1, Long.valueOf(j16));
        y55Var.set(2, Long.valueOf(j17));
        y55Var.set(3, "MMFinderLiveGift100001");
        y55 y55Var2 = new y55();
        y55Var2.set(0, Integer.valueOf(i16));
        y55Var2.set(1, Long.valueOf(j16 + 5));
        y55Var2.set(2, Long.valueOf(j17));
        y55Var2.set(3, "findercoin_5_14171197588311115892");
        list.addAll(ph5.c0.i(y55Var, y55Var2));
        LinkedList list2 = x60Var.getList(5);
        z55 z55Var = new z55();
        z55Var.set(0, 150);
        list2.add(z55Var);
    }

    public final void b(int i16) {
        String str = "" + System.currentTimeMillis();
        ArrayList arrayList = this.f310228d;
        x60 x60Var = new x60();
        a(x60Var, str, i16, 10L, 0L);
        x60Var.set(8, 1);
        x60Var.set(9, 2);
        x60 x60Var2 = new x60();
        a(x60Var2, str, i16, 10L, 0L);
        x60Var2.set(8, 2);
        x60Var2.set(9, 30);
        arrayList.addAll(ph5.c0.i(x60Var, x60Var2));
        for (int i17 = 1; i17 < 12; i17++) {
            x60 x60Var3 = new x60();
            a(x60Var3, str, i16, 10L, i17 * 2);
            x60Var3.set(8, 2);
            x60Var3.set(9, Integer.valueOf(60 - (i17 * 5)));
            arrayList.add(x60Var3);
        }
        x60 x60Var4 = new x60();
        a(x60Var4, str, i16, 10L, 10L);
        x60Var4.set(8, 3);
        x60Var4.set(9, 10);
        x60 x60Var5 = new x60();
        a(x60Var5, str, i16, 10L, 10L);
        x60Var5.set(8, 4);
        x60Var5.set(9, 10);
        x60Var5.set(7, Boolean.TRUE);
        x60 x60Var6 = new x60();
        a(x60Var6, str, i16, 10L, 10L);
        int i18 = 6;
        x60Var6.set(8, 6);
        x60Var6.set(9, 30);
        arrayList.addAll(ph5.c0.i(x60Var4, x60Var5, x60Var6));
        int i19 = 1;
        while (i19 < i18) {
            x60 x60Var7 = new x60();
            int i26 = i18;
            a(x60Var7, str, i16, 10L, 10L);
            x60Var7.set(8, Integer.valueOf(i26));
            x60Var7.set(9, Integer.valueOf((30 - (i19 * 5)) * 1));
            arrayList.add(x60Var7);
            i19++;
            i18 = i26;
        }
        x60 x60Var8 = new x60();
        a(x60Var8, str, i16, 10L, 10L);
        x60Var8.set(8, 7);
        x60Var8.set(9, 10);
        x60 x60Var9 = new x60();
        a(x60Var9, str, i16, 10L, 10L);
        x60Var9.set(8, 8);
        x60Var9.set(9, 10);
        arrayList.addAll(ph5.c0.i(x60Var8, x60Var9));
    }
}
