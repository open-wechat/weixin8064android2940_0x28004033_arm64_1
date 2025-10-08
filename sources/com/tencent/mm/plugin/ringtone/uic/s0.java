package com.tencent.mm.plugin.ringtone.uic;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.h5;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v0 f149150d;

    public s0(v0 v0Var) {
        this.f149150d = v0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC$refreshAddUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "on click add ui link to add new ringtone", null);
        v0 v0Var = this.f149150d;
        v0Var.getClass();
        Intent intent = new Intent();
        h5.e();
        intent.putExtra("list_attr", h5.f193826b & (-65));
        intent.putExtra("list_type", 1);
        intent.putExtra("titile", v0Var.getString(R.string.iqu));
        intent.putExtra("show_too_many_member", false);
        intent.putExtra("without_openim", true);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 6);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) tl3.i0.g()).iterator();
        while (it.hasNext()) {
            String str = ((cm3.a) it.next()).f25254e;
            if (str != null) {
                arrayList2.add(str);
            }
        }
        arrayList2.add(nt0.w1.s());
        intent.putExtra("block_contact", ph5.n0.e0(arrayList2, ",", null, null, 0, null, n0.f149116d, 30, null));
        oq4.l.v(v0Var.getActivity(), ".ui.contact.SelectContactUI", intent, 8);
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC$refreshAddUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
