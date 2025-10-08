package oo2;

import bv4.n0;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.storage.v1;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import pp2.e5;
import q90.n4;
import q90.t4;
import r90.i4;
import r90.l4;
import r90.p4;

/* loaded from: classes4.dex */
public final class t implements e5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsFinderImageBackView f321221a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ iw3.h f321222b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f321223c;

    public t(SnsFinderImageBackView snsFinderImageBackView, iw3.h hVar, boolean z16) {
        this.f321221a = snsFinderImageBackView;
        this.f321222b = hVar;
        this.f321223c = z16;
    }

    @Override // pp2.e5
    public final void a(Object obj, int i16, int i17) {
        SnsFinderImageBackView snsFinderImageBackView = this.f321221a;
        m2.j(snsFinderImageBackView.TAG, "updateFinderObject errType" + i16 + " errCode:" + i17, null);
        boolean z16 = obj instanceof FinderObject;
        iw3.h hVar = this.f321222b;
        if (!z16) {
            if (!(((n4) ((i4) n0.c(i4.class))).aa() && i16 == 4) && ((n4) ((i4) n0.c(i4.class))).aa()) {
                return;
            }
            m2.j(snsFinderImageBackView.TAG, "updateFinderObject to block", null);
            l4 l4VarMa = ((t4) ((p4) n0.c(p4.class))).ma();
            String userName = ((s1) hVar).getUserName();
            kotlin.jvm.internal.o.f(userName, "getUserName(...)");
            ((v1) l4VarMa).x0(userName);
            return;
        }
        l4 l4VarMa2 = ((t4) ((p4) n0.c(p4.class))).ma();
        String userName2 = ((s1) hVar).getUserName();
        kotlin.jvm.internal.o.f(userName2, "getUserName(...)");
        Long lD0 = ((s1) hVar).D0();
        kotlin.jvm.internal.o.f(lD0, "getSnsObjId(...)");
        FinderObject finderObject = (FinderObject) obj;
        ((v1) l4VarMa2).g1(userName2, lD0.longValue(), finderObject);
        if (this.f321223c) {
            snsFinderImageBackView.initDetailAndPlay(finderObject);
        }
    }
}
