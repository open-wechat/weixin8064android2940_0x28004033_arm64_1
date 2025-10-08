package com.tencent.mm.plugin.choosemsgfile.ui;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChooseMsgFileUI f90253d;

    public t(ChooseMsgFileUI chooseMsgFileUI) {
        this.f90253d = chooseMsgFileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/choosemsgfile/ui/ChooseMsgFileUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChooseMsgFileUI chooseMsgFileUI = this.f90253d;
        go1.b bVar = chooseMsgFileUI.f90218n;
        bVar.f254802c = !bVar.f254802c;
        Map map = bVar.f254801b;
        if (map == null || ((ConcurrentHashMap) map).size() == 0) {
            m2.e("MicroMsg.ChooseMsgFileHelper", "msgIdToFilePath is null, return", null);
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            Iterator it = ((ConcurrentHashMap) bVar.f254801b).values().iterator();
            while (it.hasNext()) {
                arrayList.add((go1.a) it.next());
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            go1.a aVar = (go1.a) it5.next();
            fo1.a aVar2 = aVar.f254798b;
            h3 h3VarO0 = chooseMsgFileUI.f90221q.o0(aVar.f254799c);
            com.tencent.mm.plugin.choosemsgfile.logic.ui.v vVar = ((com.tencent.mm.plugin.choosemsgfile.logic.ui.a) aVar2.f232273a).f90145g;
            if (vVar != null) {
                vVar.a(true, aVar2, h3VarO0);
            }
        }
        if (bVar.f254802c) {
            chooseMsgFileUI.f90224t.setImageResource(R.raw.radio_on);
        } else {
            chooseMsgFileUI.f90224t.setImageResource(R.raw.radio_off);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/choosemsgfile/ui/ChooseMsgFileUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
