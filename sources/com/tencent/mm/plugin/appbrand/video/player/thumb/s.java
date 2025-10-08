package com.tencent.mm.plugin.appbrand.video.player.thumb;

import bv4.n0;
import com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.w6;
import kotlin.Metadata;
import pp2.f5;
import wq4.st2;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class s<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d */
    public static final s f85648d = new s();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        st2 st2Var = ((WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper) obj).f176794d;
        if (st2Var != null) {
            f5 f5Var = (f5) n0.c(f5.class);
            FinderObject finderObject = (FinderObject) st2Var.getCustom(0);
            long id6 = finderObject != null ? finderObject.getId() : -1L;
            String string = st2Var.getString(1);
            String str = string == null ? "" : string;
            String string2 = st2Var.getString(2);
            String str2 = string2 == null ? "" : string2;
            int integer = st2Var.getInteger(4);
            String string3 = st2Var.getString(5);
            ((w6) f5Var).Hg(id6, str, "", str2, integer, string3 == null ? "" : string3, st2Var.getInteger(13), st2Var.getLong(11), st2Var.getLong(12), st2Var.getInteger(14), st2Var.getInteger(15), st2Var.getString(6), st2Var.getString(7), st2Var.getBoolean(21));
        }
    }
}
