package vi2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;

/* loaded from: classes2.dex */
public final class k4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382297d;

    public k4(PostMainUIC postMainUIC) {
        this.f382297d = postMainUIC;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        String flowId;
        this.f382297d.V3(false, 2);
        hk2.b bVar = hk2.b.f262407a;
        fk2.k2 k2Var = fk2.k2.f230402a;
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject == null || (flowId = finderFeedReportObject.getFlowId()) == null) {
            flowId = "";
        }
        hk2.d dVar = hk2.c.f262408a;
        bVar.b(flowId, hk2.c.f262415h);
    }
}
