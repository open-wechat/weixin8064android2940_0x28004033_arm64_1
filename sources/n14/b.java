package n14;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sport.ui.SportBlackListUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.contact.h5;
import java.util.ArrayList;
import m14.g;
import nt0.b2;
import nt0.n8;
import oq4.l;
import xp4.c2;
import xp4.t1;
import zw.f;

/* loaded from: classes7.dex */
public class b implements c2 {

    /* renamed from: a */
    public final /* synthetic */ SportBlackListUI f308218a;

    public b(SportBlackListUI sportBlackListUI) {
        this.f308218a = sportBlackListUI;
    }

    @Override // xp4.c2
    public void a(ViewGroup viewGroup, View view, int i16) {
        SportBlackListUI sportBlackListUI = this.f308218a;
        String strC = zw.a.c(sportBlackListUI.f161942e, i16);
        if (x8.K0(strC)) {
            return;
        }
        ((ArrayList) sportBlackListUI.f161943f).remove(strC);
        sportBlackListUI.f161942e.X(sportBlackListUI.f161943f);
        f fVar = sportBlackListUI.f161942e.L;
        if (fVar != null) {
            ((t1) fVar).f426119f.h();
        }
        b2.B0(((o3) n8.b().r()).n(strC, true));
        g.a(40);
    }

    @Override // xp4.c2
    public void b(ViewGroup viewGroup, View view, int i16) {
    }

    @Override // xp4.c2
    public void c(ViewGroup viewGroup, View view, int i16) {
        SportBlackListUI sportBlackListUI = this.f308218a;
        String strC1 = x8.c1(sportBlackListUI.f161943f, ",");
        Intent intent = new Intent();
        intent.putExtra("titile", sportBlackListUI.getString(R.string.fx));
        intent.putExtra("list_type", 1);
        h5.e();
        intent.putExtra("list_attr", h5.g(h5.f193827c, 1024));
        intent.putExtra("always_select_contact", strC1);
        l.v(sportBlackListUI, ".ui.contact.SelectContactUI", intent, 0);
    }

    @Override // xp4.c2
    public void d(ViewGroup viewGroup, View view, int i16) {
        this.f308218a.f161942e.V();
    }

    @Override // xp4.c2
    public void e(ViewGroup viewGroup, View view, int i16) {
        SportBlackListUI sportBlackListUI = this.f308218a;
        String strC = zw.a.c(sportBlackListUI.f161942e, i16);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", strC);
        l.j(sportBlackListUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }
}
