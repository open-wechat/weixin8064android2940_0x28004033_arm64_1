package qx4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import l73.i;
import nt0.kc;
import ph5.c0;
import ph5.d0;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a */
    public final Context f340879a;

    /* renamed from: b */
    public final List f340880b;

    /* renamed from: c */
    public final d3 f340881c;

    /* renamed from: d */
    public final String f340882d;

    /* renamed from: e */
    public final String f340883e;

    /* renamed from: f */
    public final SimpleDateFormat f340884f;

    /* renamed from: g */
    public final SimpleDateFormat f340885g;

    /* renamed from: h */
    public final long f340886h;

    /* renamed from: i */
    public final ArrayList f340887i;

    /* renamed from: j */
    public String f340888j;

    /* renamed from: k */
    public String f340889k;

    public c(Context context, List selectItems, d3 d3Var) {
        o.g(context, "context");
        o.g(selectItems, "selectItems");
        this.f340879a = context;
        this.f340880b = selectItems;
        this.f340881c = d3Var;
        this.f340882d = "MicroMsg.MsgListExporter";
        this.f340883e = "%s: %s\n";
        this.f340884f = new SimpleDateFormat(k2.j() ? "yyyy\u5e74MM\u6708dd\u65e5 HH:mm" : "yyyy/MM/dd HH:mm");
        this.f340885g = new SimpleDateFormat("yyyyMMddHHmmss");
        this.f340886h = kc.c();
        this.f340887i = new ArrayList();
        this.f340889k = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:285:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x055c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList a() {
        /*
            Method dump skipped, instructions count: 1504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qx4.c.a():java.util.ArrayList");
    }

    public final String b(i8 i8Var) {
        d3 d3Var = this.f340881c;
        String strL = i.l(this.f340879a, null, i8Var, d3.E4(d3Var != null ? d3Var.h1() : null), true);
        o.f(strL, "getSummaryShowText(...)");
        return strL;
    }

    public final String c(i8 i8Var, String str, String str2) {
        return str + '_' + this.f340885g.format(new Date(this.f340886h)) + '_' + i8Var.getMsgId() + str2;
    }

    public final List d() {
        ArrayList arrayList = this.f340887i;
        if (arrayList.isEmpty()) {
            m2.s(this.f340882d, "had not exported, do export first", null);
            a();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = ((b) it.next()).f340877b;
            if (aVar != null) {
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    public final List e() {
        a();
        ArrayList arrayList = this.f340887i;
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            b bVar = (b) obj;
            int size = arrayList.size();
            bVar.getClass();
            yn4.a aVar = new yn4.a();
            aVar.w(bVar.f340876a);
            aVar.u(bVar.f340878c);
            boolean z16 = true;
            aVar.x(i16 == 0);
            if (i16 != size - 1) {
                z16 = false;
            }
            aVar.r(z16);
            arrayList2.add(aVar);
            i16 = i17;
        }
        return arrayList2;
    }
}
