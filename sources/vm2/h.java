package vm2;

import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import fk2.k2;

/* loaded from: classes.dex */
public final class h implements i80.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f384651a;

    public h(m mVar) {
        this.f384651a = mVar;
    }

    @Override // i80.p
    public final void a(String str) {
        FinderFeedReportObject finderFeedReportObject;
        m mVar = this.f384651a;
        mVar.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        if (!kotlin.jvm.internal.o.b(str, mVar.f384656h) && (finderFeedReportObject = k2.f230403b) != null) {
            finderFeedReportObject.setIs_change_product_title(1);
        }
        FinderJumpInfo finderJumpInfo = mVar.f384641f;
        if (finderJumpInfo != null) {
            finderJumpInfo.setWording(str);
        }
        i80.v vVar = mVar.f384657i;
        mVar.f384658m = vVar != null ? vVar.f268236f : -1;
        mVar.f384659n = vVar != null ? vVar.f268237g : -1;
        FinderJumperView.c(mVar.f384640e, str, false, 2, null);
        mVar.n(str);
    }
}
