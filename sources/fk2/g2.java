package fk2;

import android.content.res.Resources;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import java.util.Map;
import js0.m7;
import wq4.l34;

/* loaded from: classes13.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedReportObject f230336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f230337e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(FinderFeedReportObject finderFeedReportObject, boolean z16) {
        super(0);
        this.f230336d = finderFeedReportObject;
        this.f230337e = z16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String string;
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        if (m7Var.Ca()) {
            k2 k2Var = k2.f230402a;
            FinderFeedReportObject finderFeedReportObject = this.f230336d;
            Map mapJ = k2Var.j(finderFeedReportObject);
            mapJ.put("FeedID", "0");
            boolean z16 = this.f230337e;
            mapJ.put("PostState", z16 ? "4" : "3");
            String mjPublisherSessionID = finderFeedReportObject.getMjPublisherSessionID();
            String str = "";
            if (mjPublisherSessionID == null) {
                mjPublisherSessionID = "";
            }
            l34 mjPublisherInfo = finderFeedReportObject.getMjPublisherInfo();
            if (mjPublisherInfo != null && (string = mjPublisherInfo.getString(0)) != null) {
                str = string;
            }
            m7Var.cb(mjPublisherSessionID, str, mapJ);
            Map mapK = k2Var.k(finderFeedReportObject);
            mapK.put("feed_id", "0");
            String str2 = z16 ? "post_save_exit" : "post_exit";
            mapK.put("view_id", str2);
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.Qb(str2, null, mapK, 6, false);
            mapK.put("view_id", "post_out");
            mapK.put("post_state", z16 ? "4" : "3");
            aVar.Qb("post_out", null, mapK, 6, false);
        }
        return oh5.f0.f319900a;
    }
}
