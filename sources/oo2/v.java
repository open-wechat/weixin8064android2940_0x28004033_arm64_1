package oo2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.storage.v1;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import pp2.e5;
import q90.n4;
import q90.t4;
import r90.i4;
import r90.l4;
import r90.p4;

/* loaded from: classes4.dex */
public final class v implements e5 {

    /* renamed from: a, reason: collision with root package name */
    public final iw3.g f321225a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f321226b;

    /* renamed from: c, reason: collision with root package name */
    public final String f321227c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f321228d;

    public v(SnsFinderVideoBackPreview ui6, iw3.g coverInfo, boolean z16) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(coverInfo, "coverInfo");
        this.f321225a = coverInfo;
        this.f321226b = z16;
        this.f321227c = "Finder.SnsFinderVideoBackPreviewGetFinderObjectCallback";
        this.f321228d = new WeakReference(ui6);
    }

    @Override // pp2.e5
    public void a(Object obj, int i16, int i17) {
        SnsFinderVideoBackPreview snsFinderVideoBackPreview = (SnsFinderVideoBackPreview) this.f321228d.get();
        if (snsFinderVideoBackPreview == null) {
            m2.j(this.f321227c, "ui null!", null);
            return;
        }
        m2.j(snsFinderVideoBackPreview.TAG, "updateFinderObject errType" + i16 + " errCode:" + i17, null);
        boolean z16 = obj instanceof FinderObject;
        iw3.g gVar = this.f321225a;
        if (!z16) {
            if (!(((n4) ((i4) n0.c(i4.class))).aa() && i16 == 4) && ((n4) ((i4) n0.c(i4.class))).aa()) {
                return;
            }
            m2.j(snsFinderVideoBackPreview.TAG, "updateFinderObject to block", null);
            l4 l4VarMa = ((t4) ((p4) n0.c(p4.class))).ma();
            String userName = ((s1) gVar).getUserName();
            kotlin.jvm.internal.o.f(userName, "getUserName(...)");
            ((v1) l4VarMa).x0(userName);
            return;
        }
        l4 l4VarMa2 = ((t4) ((p4) n0.c(p4.class))).ma();
        String userName2 = ((s1) gVar).getUserName();
        kotlin.jvm.internal.o.f(userName2, "getUserName(...)");
        Long lD0 = ((s1) gVar).D0();
        kotlin.jvm.internal.o.f(lD0, "getSnsObjId(...)");
        FinderObject finderObject = (FinderObject) obj;
        ((v1) l4VarMa2).g1(userName2, lD0.longValue(), finderObject);
        if (this.f321226b) {
            Context context = snsFinderVideoBackPreview.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            snsFinderVideoBackPreview.loadDetailAndPlayVideo(context, finderObject);
        }
    }
}
