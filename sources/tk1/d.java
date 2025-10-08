package tk1;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import rj1.z0;
import wq4.w8;

/* loaded from: classes4.dex */
public class d implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f365174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f365175e;

    public d(LinkedList linkedList, List list) {
        this.f365174d = linkedList;
        this.f365175e = list;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        m2.j("MicroMsg.Preload.BizAppMsgReportMgr", "callback, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        w8 w8Var = (w8) oVar.f66621b.f66604a;
        LinkedList linkedList = this.f365174d;
        if (i16 != 0 || i17 != 0 || w8Var == null) {
            m2.e("MicroMsg.Preload.BizAppMsgReportMgr", "[report batch]reportList:%d fail", Integer.valueOf(linkedList.size()));
            tj4.a.a(55);
            return 0;
        }
        m2.j("MicroMsg.Preload.BizAppMsgReportMgr", "[report batch]reportList:%d", Integer.valueOf(linkedList.size()));
        tj4.a.a(54);
        z0.aa().G0(this.f365175e);
        return 0;
    }
}
