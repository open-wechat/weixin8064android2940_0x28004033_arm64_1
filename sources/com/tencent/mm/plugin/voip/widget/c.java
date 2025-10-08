package com.tencent.mm.plugin.voip.widget;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.model.e0;
import com.tencent.mm.plugin.voip.model.y;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import nt0.b2;
import rg0.j1;
import vr.v1;

/* loaded from: classes.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ InviteRemindDialog f167092d;

    public c(InviteRemindDialog inviteRemindDialog) {
        this.f167092d = inviteRemindDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/widget/InviteRemindDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        InviteRemindDialog inviteRemindDialog = this.f167092d;
        String string = null;
        if (inviteRemindDialog.f167050f != null) {
            try {
                Map mapB = e0.b((String) j1.u().d().l(77829, null));
                if (mapB != null) {
                    if (mapB.size() > 0) {
                        if (mapB.containsKey(inviteRemindDialog.f167050f)) {
                            e0 e0Var = (e0) mapB.get(inviteRemindDialog.f167050f);
                            e0Var.f166384b++;
                            mapB.put(inviteRemindDialog.f167050f, e0Var);
                        } else {
                            e0 e0Var2 = new e0();
                            e0Var2.f166384b++;
                            mapB.put(inviteRemindDialog.f167050f, e0Var2);
                        }
                    }
                    j1.u().d().w(77829, e0.a(mapB));
                    Iterator it = mapB.entrySet().iterator();
                    while (it.hasNext()) {
                        int i16 = ((e0) ((Map.Entry) it.next()).getValue()).f166383a;
                    }
                } else {
                    HashMap map = new HashMap();
                    e0 e0Var3 = new e0();
                    e0Var3.f166384b++;
                    map.put(inviteRemindDialog.f167050f, e0Var3);
                    j1.u().d().w(77829, e0.a(map));
                    Iterator it5 = map.entrySet().iterator();
                    while (it5.hasNext()) {
                        int i17 = ((e0) ((Map.Entry) it5.next()).getValue()).f166383a;
                    }
                }
            } catch (Exception e16) {
                m2.n("MMInviteRemindDialog", e16, "", new Object[0]);
            }
        }
        int i18 = inviteRemindDialog.f167051g;
        if (i18 == 0) {
            string = inviteRemindDialog.getString(R.string.kc0);
        } else if (i18 == 1) {
            string = inviteRemindDialog.getString(R.string.kdj);
        }
        String str = inviteRemindDialog.f167050f;
        j1.d().g(new y(str, string, b2.A(str), 0));
        Intent intent = new Intent();
        intent.addFlags(536870912);
        intent.addFlags(67108864);
        intent.putExtra("Chat_User", inviteRemindDialog.f167050f);
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.h(intent, inviteRemindDialog);
        inviteRemindDialog.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/voip/widget/InviteRemindDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
