package vi2;

import android.content.DialogInterface;
import android.widget.Button;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import pp2.p8;

/* loaded from: classes2.dex */
public final class j3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382287d;

    public j3(PostMainUIC postMainUIC) {
        this.f382287d = postMainUIC;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        String flowId;
        PostMainUIC postMainUIC = this.f382287d;
        postMainUIC.getClass();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = dialogInterface instanceof com.tencent.mm.ui.widget.dialog.g0 ? (com.tencent.mm.ui.widget.dialog.g0) dialogInterface : null;
        Button buttonG = g0Var != null ? g0Var.g(i16) : null;
        hp2.e eVar = postMainUIC.f115616p;
        if (eVar != null) {
            eVar.i();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostCallbackMgr", "doCallback state:2 errMsg:", null);
        p8 p8Var = s.f382373a;
        String str = "";
        if (p8Var != null) {
            p8Var.a(2, "");
        }
        s.f382373a = null;
        fk2.k2 k2Var = fk2.k2.f230402a;
        k2Var.B(4, postMainUIC.N3().F);
        postMainUIC.V3(false, 2);
        hk2.b bVar = hk2.b.f262407a;
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject != null && (flowId = finderFeedReportObject.getFlowId()) != null) {
            str = flowId;
        }
        bVar.b(str, hk2.c.f262415h);
        postMainUIC.j4(buttonG, "post_exit");
        k2Var.F("andr_Post_Page_Cancel", null);
    }
}
