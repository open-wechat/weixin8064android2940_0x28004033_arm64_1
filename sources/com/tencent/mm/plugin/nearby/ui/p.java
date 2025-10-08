package com.tencent.mm.plugin.nearby.ui;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import nt0.na;

/* loaded from: classes9.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f143368d;

    public p(q qVar) {
        this.f143368d = qVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rg0.j1.u().d().w(4103, Boolean.TRUE);
        rg0.j1.u().d().w(4104, Boolean.FALSE);
        na naVarB = na.b();
        q qVar = this.f143368d;
        if (naVarB == null) {
            NearbyFriendsIntroUI nearbyFriendsIntroUI = qVar.f143371d;
            Intent intent = new Intent(qVar.f143371d, (Class<?>) NearbyPersonalInfoUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(nearbyFriendsIntroUI, arrayList.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsIntroUI$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            nearbyFriendsIntroUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(nearbyFriendsIntroUI, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsIntroUI$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            String strD = naVarB.d();
            if (strD == null) {
                strD = "";
            }
            naVarB.c();
            boolean z16 = x8.f182599a;
            int iJ1 = x8.j1(Integer.valueOf(naVarB.f314349b), 0);
            if (strD.equals("") || iJ1 == 0) {
                NearbyFriendsIntroUI nearbyFriendsIntroUI2 = qVar.f143371d;
                Intent intent2 = new Intent(qVar.f143371d, (Class<?>) NearbyPersonalInfoUI.class);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(nearbyFriendsIntroUI2, arrayList2.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsIntroUI$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                nearbyFriendsIntroUI2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(nearbyFriendsIntroUI2, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsIntroUI$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                NearbyFriendsIntroUI nearbyFriendsIntroUI3 = qVar.f143371d;
                Intent intent3 = new Intent(qVar.f143371d, (Class<?>) NearbyFriendsUI.class);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intent3);
                Collections.reverse(arrayList3);
                ie0.a.d(nearbyFriendsIntroUI3, arrayList3.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsIntroUI$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                nearbyFriendsIntroUI3.startActivity((Intent) arrayList3.get(0));
                ie0.a.f(nearbyFriendsIntroUI3, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsIntroUI$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).ma(14L);
        qVar.f143371d.finish();
    }
}
