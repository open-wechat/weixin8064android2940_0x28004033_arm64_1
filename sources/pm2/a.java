package pm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import im2.e0;

/* loaded from: classes2.dex */
public final class a extends lm2.d {

    /* renamed from: e, reason: collision with root package name */
    public final FinderItem f328803e;

    /* renamed from: f, reason: collision with root package name */
    public final int f328804f;

    /* renamed from: g, reason: collision with root package name */
    public final int f328805g;

    /* renamed from: h, reason: collision with root package name */
    public final String f328806h;

    /* renamed from: i, reason: collision with root package name */
    public final String f328807i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FinderItem finderObj, int i16, int i17, String errMsg) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f328803e = finderObj;
        this.f328804f = i16;
        this.f328805g = i17;
        this.f328806h = errMsg;
        this.f328807i = "LogPost.FinderFailedStage";
    }

    @Override // lm2.g
    public int a() {
        return 100;
    }

    @Override // lm2.a
    public void c() {
        FinderFeedReportObject finderFeedReportObject;
        FinderFeedReportObject finderFeedReportObject2;
        int i16 = this.f328804f;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = this.f328805g;
        m2.s(this.f328807i, "post failed, errType %d, errCode %d, errMsg %s", numValueOf, Integer.valueOf(i17), this.f328806h);
        FinderItem finderItem = this.f328803e;
        finderItem.setPostFailed();
        if (Integer.MIN_VALUE != i16 && (finderFeedReportObject2 = finderItem.field_reportObject) != null) {
            finderFeedReportObject2.setCgiErrorType(i16);
        }
        if (Integer.MIN_VALUE != i17 && (finderFeedReportObject = finderItem.field_reportObject) != null) {
            finderFeedReportObject.setCgiErrorCode(i17);
        }
        dl2.t.f214868a.l(finderItem);
        boolean zIsLongVideo = finderItem.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 18L, 1L);
        if (zIsLongVideo) {
            g0Var.B(1523L, 18L, 1L);
        }
        e0 e0Var = e0.f270956a;
        ah0.v.V(new im2.v(finderItem.getLocalId(), false));
        ah0.v.V(new im2.w(finderItem.getLocalId()));
        boolean zIsLongVideo2 = finderItem.isLongVideo();
        g0 g0Var2 = g0.INSTANCE;
        g0Var2.B(1253L, 16L, 1L);
        if (zIsLongVideo2) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var2.B(1253 == 1253 ? 1523L : 0L, 16L, 1L);
            }
        }
    }
}
