package oo3;

import android.database.Cursor;
import android.util.Pair;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.search.ui.FTSInfoUI;
import java.util.ArrayList;
import java.util.List;
import jp1.t;
import nt0.x1;
import p53.u0;
import we3.n;
import we3.x;

/* loaded from: classes7.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSInfoUI f321236d;

    public d(FTSInfoUI fTSInfoUI) {
        this.f321236d = fTSInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        List<Pair> listH;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/search/ui/FTSInfoUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (iIntValue == 1) {
            t tVar = (t) n0.c(t.class);
            FTSInfoUI.K6();
            ((x) tVar).getClass();
            new kf3.c().run();
            n nVar = (n) n0.c(n.class);
            nVar.requireAccountInitialized();
            df3.c cVar = nVar.f391483t;
            cVar.getClass();
            Cursor cursorH = cVar.f210932a.h(String.format("SELECT chat, openrmf, staytimedev, sendmsgrmf, consumemsgrmf, totallsp, rank FROM %s ORDER BY totallsp DESC;", "C2CChatUsageResult"), null);
            ArrayList arrayList2 = new ArrayList();
            while (cursorH.moveToNext()) {
                try {
                    arrayList2.add(new Pair(cursorH.getString(0), String.format("open %.2f stay: %.2f send: %.2f consume: %.2f\ntotal: %.2f rank: %d", Double.valueOf(cursorH.getDouble(1)), Double.valueOf(cursorH.getDouble(2)), Double.valueOf(cursorH.getDouble(3)), Double.valueOf(cursorH.getDouble(4)), Double.valueOf(cursorH.getDouble(5)), Integer.valueOf(cursorH.getInt(6)))));
                } catch (Throwable th6) {
                    if (cursorH != null) {
                        cursorH.close();
                    }
                    throw th6;
                }
            }
            cursorH.close();
            listH = arrayList2;
        } else if (iIntValue == 2) {
            t tVar2 = (t) n0.c(t.class);
            long jK6 = FTSInfoUI.K6();
            ((x) tVar2).getClass();
            n nVar2 = (n) n0.c(n.class);
            nVar2.requireAccountInitialized();
            listH = nVar2.f391480q.h(jK6);
        } else {
            if (iIntValue != 3) {
                ie0.a.h(this, "com/tencent/mm/plugin/search/ui/FTSInfoUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            t tVar3 = (t) n0.c(t.class);
            long jK62 = FTSInfoUI.K6();
            ((x) tVar3).getClass();
            n nVar3 = (n) n0.c(n.class);
            nVar3.requireAccountInitialized();
            listH = nVar3.f391481r.h(jK62);
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Pair pair : listH) {
            stringBuffer.append("[");
            u0 u0Var = (u0) n0.c(u0.class);
            String str = (String) pair.first;
            ((o53.a) u0Var).getClass();
            stringBuffer.append(x1.c(str));
            stringBuffer.append("]\n");
            stringBuffer.append((String) pair.second);
            stringBuffer.append("\n");
        }
        this.f321236d.f150675i.setText(stringBuffer.toString());
        ie0.a.h(this, "com/tencent/mm/plugin/search/ui/FTSInfoUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
