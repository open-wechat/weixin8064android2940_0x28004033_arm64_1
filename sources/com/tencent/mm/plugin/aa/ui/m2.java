package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class m2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f68526d;

    public m2(o2 o2Var) {
        this.f68526d = o2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI = this.f68526d.f68545d;
        int i17 = LaunchAAByPersonAmountSelectUI.D;
        launchAAByPersonAmountSelectUI.getClass();
        try {
            launchAAByPersonAmountSelectUI.a7();
            launchAAByPersonAmountSelectUI.f68306q = false;
            launchAAByPersonAmountSelectUI.f68310u = 0.0d;
            launchAAByPersonAmountSelectUI.f68303n.setText(launchAAByPersonAmountSelectUI.getString(R.string.g_k, Double.valueOf(0.0d)));
            ((HashMap) launchAAByPersonAmountSelectUI.f68307r).clear();
            launchAAByPersonAmountSelectUI.d7();
            launchAAByPersonAmountSelectUI.c7();
            v2 v2Var = launchAAByPersonAmountSelectUI.f68309t;
            if (v2Var != null) {
                Iterator it = ((ArrayList) v2Var.f68630d).iterator();
                while (it.hasNext()) {
                    ((w2) it.next()).f68647b = "";
                }
                v2Var.notifyDataSetChanged();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchAAByPersonAmountSelectUI", "clearAmount error: %s", e16.getMessage());
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 3, 9);
    }
}
