package v62;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import md2.k4;
import r62.q;
import wq4.dq3;
import wq4.g21;
import wq4.hy3;
import wq4.th1;
import xd2.z;

/* loaded from: classes3.dex */
public final class a extends q {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f379297a;

    public a(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f379297a = liveContext;
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        FinderContact finderContact4;
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        g21 g21Var = respWrapper.f342815a;
        hy3 hy3Var = g21Var != null ? (hy3) g21Var.getCustom(30) : null;
        if (hy3Var != null) {
            StringBuilder sb6 = new StringBuilder("handleMicIntercomHeartInfo heartList: ");
            StringBuilder sb7 = new StringBuilder();
            LinkedList<dq3> list = hy3Var.getList(0);
            kotlin.jvm.internal.o.f(list, "getHeart_broken_contacts(...)");
            for (dq3 dq3Var : list) {
                StringBuilder sb8 = new StringBuilder("heartUser: ");
                sb8.append(dq3Var.getString(1));
                sb8.append(" session: ");
                sb8.append(dq3Var.getString(2));
                sb8.append(" nickname: ");
                th1 th1Var = (th1) dq3Var.getCustom(0);
                sb8.append((th1Var == null || (finderContact4 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact4.getNickname());
                sb8.append('\n');
                sb7.append(sb8.toString());
            }
            String string = sb7.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            sb6.append(string);
            m2.j("MicIntercomLiveMsgInter", sb6.toString(), null);
            if (k4.f304092a.A1()) {
                LinkedList<dq3> list2 = hy3Var.getList(0);
                kotlin.jvm.internal.o.f(list2, "getHeart_broken_contacts(...)");
                for (dq3 dq3Var2 : list2) {
                    LiveMutableData liveMutableData = ((zd2.k4) this.f379297a.a(zd2.k4.class)).f443883q;
                    String string2 = dq3Var2.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str = string2;
                    th1 th1Var2 = (th1) dq3Var2.getCustom(0);
                    String headUrl = (th1Var2 == null || (finderContact3 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact3.getHeadUrl();
                    th1 th1Var3 = (th1) dq3Var2.getCustom(0);
                    String username = (th1Var3 == null || (finderContact2 = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact2.getUsername();
                    th1 th1Var4 = (th1) dq3Var2.getCustom(0);
                    liveMutableData.postValue(new z(str, headUrl, username, (th1Var4 == null || (finderContact = (FinderContact) th1Var4.getCustom(0)) == null) ? null : finderContact.getNickname(), dq3Var2.getString(2), false));
                }
            }
        }
        return true;
    }
}
