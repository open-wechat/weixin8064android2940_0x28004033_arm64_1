package tz0;

import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import nt0.b2;
import r53.i3;
import rg0.j1;
import rz0.y1;
import tw4.e1;
import vw4.m;

/* loaded from: classes7.dex */
public class a implements gr.e {

    /* renamed from: d */
    public final /* synthetic */ c f368253d;

    public a(c cVar) {
        this.f368253d = cVar;
    }

    @Override // gr.e
    public void a(boolean z16, boolean z17, String str, String str2) {
        m2.j("MicroMsg.RecoverFriendSortView", "canAddContact %s,%s", str, Boolean.valueOf(z16));
        c cVar = this.f368253d;
        if (!z16) {
            if (z17) {
                y1.c(cVar.f368255d.f368264g.f351052a.field_encryptUsername, 1);
                m mVar = cVar.f368256e.f368257a.f186276g;
                mVar.c(mVar.f387044d);
                return;
            }
            return;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(cVar.f368255d.f368264g.f351052a.field_encryptUsername, true);
        int i16 = (int) d3VarN.f61774x2;
        e eVar = cVar.f368255d;
        if (i16 == 0) {
            if (x8.K0(str)) {
                d3VarN.c2(eVar.f368264g.f351052a.field_encryptUsername);
            } else {
                d3VarN.c2(str);
            }
            ((u1) ((i3) j1.s(i3.class))).fa().h0(d3VarN);
            d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(d3VarN.h1(), true);
        }
        if (((int) d3VarN.f61774x2) <= 0) {
            m2.e("MicroMsg.RecoverFriendSortView", "addContact : insert contact failed", null);
            return;
        }
        b2.k0(d3VarN);
        d dVar = cVar.f368256e;
        e1.S(dVar.f368257a.getContext(), dVar.f368257a.getContext().getString(R.string.i8));
        y1.c(eVar.f368264g.f351052a.field_encryptUsername, 0);
        m mVar2 = dVar.f368257a.f186276g;
        mVar2.c(mVar2.f387044d);
    }
}
