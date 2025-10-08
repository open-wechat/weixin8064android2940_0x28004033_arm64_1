package qp1;

import com.tencent.mm.plugin.announcement.r;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gl.x1;
import ht4.i0;
import java.util.ArrayList;
import lt4.d0;
import wq4.zk0;

/* loaded from: classes13.dex */
public abstract class d extends a {

    /* renamed from: l */
    public String f338709l = "";

    /* renamed from: m */
    public zk0 f338710m;

    /* renamed from: n */
    public zk0 f338711n;

    /* renamed from: o */
    public long f338712o;

    /* renamed from: p */
    public int f338713p;

    /* renamed from: q */
    public boolean f338714q;

    /* renamed from: r */
    public String f338715r;

    @Override // qp1.a
    public void c() {
        if (this.f338710m == null && this.f338711n == null) {
            return;
        }
        i0 i0VarL2 = r.f70369e.L2();
        String str = this.f338697a;
        d0 d0VarI = x1.f253458i.i();
        d0VarI.f300465d = x1.f253460n.j(str);
        d0VarI.f300464c = "MicroMsg.SDK.BaseChatroomNoticeAttachIndex";
        if (((ArrayList) d0VarI.a().k(i0VarL2, x1.class)).size() < 1) {
            zk0 zk0Var = this.f338710m;
            if (zk0Var == null) {
                zk0Var = this.f338711n;
            }
            String strC = pp1.b.c(zk0Var);
            String strE = pp1.b.e(zk0Var);
            w6.h(strC);
            w6.h(strE);
            m2.j("MicroMsg.Editor.EditorDataItem", "del attach. type:%d, dataPath:%s thumbPath:%s", Integer.valueOf(zk0Var.I), strC, strE);
        }
    }
}
