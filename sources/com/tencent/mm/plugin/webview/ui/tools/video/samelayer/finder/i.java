package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import android.util.Base64;
import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.a8;
import dz0.w6;
import fk2.f3;
import kotlin.Metadata;
import pp2.f5;
import pp2.i9;
import wq4.st2;
import wq4.we2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/i;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCLong;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
final class i implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        FinderObject finderObject;
        IPCString iPCString = (IPCString) obj;
        long id6 = 0;
        st2 st2Var = null;
        if (iPCString != null) {
            String str = iPCString.f64406d;
            if (!(str == null || str.length() == 0)) {
                f5 f5Var = (f5) n0.c(f5.class);
                String str2 = iPCString.f64406d;
                if (str2 == null) {
                    str2 = "";
                }
                w6 w6Var = (w6) f5Var;
                w6Var.getClass();
                m2.j("Finder.FinderCommonFeatureService", "tryGetFinderObjectFromMp", null);
                try {
                    we2 we2Var = new we2();
                    we2Var.parseFrom(Base64.decode(str2, 0));
                    String string = we2Var.getString(1);
                    String string2 = we2Var.getString(0);
                    FinderObject finderObjectOg = w6Var.og(0L, string, 184, string2 == null ? "" : string2);
                    st2 st2Var2 = new st2();
                    st2Var2.set(0, finderObjectOg);
                    if (finderObjectOg != null) {
                        bv4.m mVarC = n0.c(f3.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        ((f3) mVarC).se(finderObjectOg, 184, null);
                    }
                    ((a8) ((i9) n0.c(i9.class))).Sa(st2Var2);
                    st2Var = st2Var2;
                } catch (Throwable th6) {
                    m2.s("Finder.FinderCommonFeatureService", "tryGetFinderObjectFromMp e:" + th6, null);
                }
                if (rVar != null) {
                    if (st2Var != null && (finderObject = (FinderObject) st2Var.getCustom(0)) != null) {
                        id6 = finderObject.getId();
                    }
                    rVar.a(new IPCLong(id6));
                    return;
                }
                return;
            }
        }
        m2.e("MicroMsg.WebViewVideoFinderActionHandler", "getFinderPlayInfo data invalid", null);
        if (rVar != null) {
            rVar.a(new IPCLong(0L));
        }
    }
}
