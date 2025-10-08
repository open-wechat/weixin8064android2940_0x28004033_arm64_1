package nz3;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import r53.i3;
import rg0.j1;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f315602d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p pVar) {
        super(0);
        this.f315602d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        b65.c cVar;
        String str;
        String strL2;
        String str2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$likeUserList$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$likeUserList$2");
        SnsObject snsObjectH1 = this.f315602d.h1();
        if (snsObjectH1.LikeUserList.size() > 0) {
            ArrayList arrayList = new ArrayList();
            Iterator<mv5> it = snsObjectH1.LikeUserList.iterator();
            while (it.hasNext()) {
                mv5 next = it.next();
                d3 d3VarF0 = ((u1) ((i3) j1.s(i3.class))).fa().f0(next.f405204d);
                str = "";
                if (d3VarF0 != null) {
                    strL2 = d3VarF0.l2();
                    if (strL2 == null) {
                        strL2 = "";
                    }
                    String strV0 = d3VarF0.V0();
                    if (strV0 == null) {
                        strV0 = "";
                    }
                    String strO0 = d3VarF0.O0();
                    str2 = strO0 != null ? strO0 : "";
                    str = strV0;
                } else {
                    String str3 = next.f405204d;
                    strL2 = str3 == null ? "" : str3;
                    str2 = "";
                }
                arrayList.add(h65.j.e(next.f405204d, strL2, str, str2));
            }
            cVar = new b65.c(arrayList, null);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$likeUserList$2");
        } else {
            b65.c cVar2 = new b65.c(new ArrayList(), null);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$likeUserList$2");
            cVar = cVar2;
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$likeUserList$2");
        return cVar;
    }
}
