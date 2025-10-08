package f63;

import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.newlife.FinderCmdItem;
import com.tencent.wechat.aff.newlife.FinderCommonReddotSyncResponse;
import dz0.w6;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import pp2.f5;
import wq4.kr2;
import wq4.lk2;
import z20.f;

/* loaded from: classes9.dex */
public abstract class a implements f {
    @Override // z20.f
    public void a(String path) {
        o.g(path, "path");
        ((w6) ((f5) n0.c(f5.class))).ke().Q(path);
    }

    @Override // z20.f
    public /* bridge */ /* synthetic */ byte[] c(int i16) {
        return null;
    }

    @Override // z20.f
    public byte[] d(String path) {
        lk2 lk2Var;
        o.g(path, "path");
        ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0(path);
        if (raVarI0 == null || (lk2Var = raVarI0.field_ctrInfo) == null) {
            return null;
        }
        return lk2Var.toByteArray();
    }

    @Override // z20.f
    public /* bridge */ /* synthetic */ byte[] e(int i16) {
        return null;
    }

    @Override // z20.f
    public void h(int i16, int i17, byte[] bArr) {
        m2.j("MMEcRedDotHandler", "businessType=" + i16 + " scene=" + i17, null);
        if (bArr == null || bArr.length == 0) {
            m2.s("MMEcRedDotHandler", "handleSyncResponse finderCommonReddotSyncResponse is null", null);
            return;
        }
        try {
            FinderCommonReddotSyncResponse finderCommonReddotSyncResponseNewBuilder = FinderCommonReddotSyncResponse.newBuilder();
            finderCommonReddotSyncResponseNewBuilder.mergeFrom(bArr);
            LinkedList<FinderCmdItem> cmdList = finderCommonReddotSyncResponseNewBuilder.build().getCmdList();
            Object[] objArr = new Object[1];
            objArr[0] = cmdList != null ? Integer.valueOf(cmdList.size()) : null;
            m2.j("MMEcRedDotHandler", "handleSyncResponse cmdListSize: %s", objArr);
            if (cmdList != null) {
                for (FinderCmdItem finderCmdItem : cmdList) {
                    o.d(finderCmdItem);
                    l(finderCmdItem, i17);
                }
            }
        } catch (Exception e16) {
            m2.n("MMEcRedDotHandler", e16, "handleSyncResponse exception", new Object[0]);
        }
    }

    @Override // z20.f
    public String j(String path) {
        o.g(path, "path");
        return null;
    }

    @Override // z20.f
    public byte[] k(String path) {
        o.g(path, "path");
        kr2 kr2VarG0 = ((w6) ((f5) n0.c(f5.class))).ke().G0(path);
        if (kr2VarG0 != null) {
            return kr2VarG0.toByteArray();
        }
        return null;
    }

    public abstract void l(FinderCmdItem finderCmdItem, int i16);
}
