package tk1;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import rj1.z0;
import wq4.u8;
import wq4.w8;

/* loaded from: classes4.dex */
public class c implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f365172d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u8 f365173e;

    public c(int i16, u8 u8Var) {
        this.f365172d = i16;
        this.f365173e = u8Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        m2.j("MicroMsg.Preload.BizAppMsgReportMgr", "callback, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        w8 w8Var = (w8) oVar.f66621b.f66604a;
        int i18 = this.f365172d;
        u8 u8Var = this.f365173e;
        if (i16 == 0 && i17 == 0 && w8Var != null) {
            if (i18 > 0) {
                tj4.a.a(57);
            }
            m2.j("MicroMsg.Preload.BizAppMsgReportMgr", "[report sync]url:%s", u8Var.f411390d);
            tj4.a.a(51);
        } else if (i17 != 50001) {
            if (i18 > 0) {
                tj4.a.a(58);
            }
            tj4.a.a(52);
            if (z0.aa().insert(new a(u8Var))) {
                m2.j("MicroMsg.Preload.BizAppMsgReportMgr", "[report sync]", null);
            } else {
                m2.s("MicroMsg.Preload.BizAppMsgReportMgr", "[report sync], insert fail", null);
            }
        } else if (i18 < 3) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(u8Var);
            c3.d(e.a(linkedList, 0).a(), new c(i18 + 1, u8Var), false);
        } else {
            tj4.a.a(52);
            tj4.a.a(59);
            if (z0.aa().insert(new a(u8Var))) {
                m2.j("MicroMsg.Preload.BizAppMsgReportMgr", "[report sync]", null);
            } else {
                m2.s("MicroMsg.Preload.BizAppMsgReportMgr", "[report sync], insert fail", null);
            }
        }
        return 0;
    }
}
