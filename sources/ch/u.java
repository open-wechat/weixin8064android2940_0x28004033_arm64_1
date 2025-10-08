package ch;

import com.tencent.matrix.batterycanary.stats.BatteryRecord;
import dh.t0;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class u implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23761a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f23762b;

    public u(y yVar, int i16) {
        this.f23762b = yVar;
        this.f23761a = i16;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        y yVar = this.f23762b;
        String str = yVar.f23770e;
        ((com.tencent.matrix.batterycanary.stats.k) obj).getClass();
        List listEmptyList = Collections.emptyList();
        x xVar = yVar.f23771f;
        if (xVar != null) {
            listEmptyList = xVar.a(listEmptyList);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, this.f23761a);
        String str2 = ((DateFormat) bh.c.f15810b.b()).format(calendar.getTime());
        ArrayList arrayList = new ArrayList(listEmptyList.size() + 1);
        if (listEmptyList.isEmpty()) {
            g gVar = new g();
            gVar.f23728d = "NO DATA";
            arrayList.add(0, gVar);
        } else {
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                arrayList.add(0, yVar.c((BatteryRecord) it.next()));
            }
        }
        f fVar = new f();
        fVar.f23727d = str2;
        arrayList.add(0, fVar);
        int iAbs = Math.abs(yVar.f23769d);
        int i16 = yVar.f23767b;
        if (iAbs >= i16) {
            f fVar2 = new f();
            fVar2.f23727d = "END";
            arrayList.add(fVar2);
            g gVar2 = new g();
            gVar2.f23728d = "Only keep last " + i16 + " days' data";
            arrayList.add(gVar2);
        }
        yVar.f23768c.post(new v(yVar, arrayList));
    }
}
