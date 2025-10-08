package l52;

import android.content.Context;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.l30;
import gf5.sl;
import oe2.p4;
import urgen.ur_54A4.UR_2D5C;
import urgen.ur_54A4.UR_6075;
import wq4.al2;
import wq4.f94;
import wq4.kg2;
import wq4.ku0;
import wq4.q04;
import wq4.zd2;

/* loaded from: classes13.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f295879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f295880e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FeedData f295881f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f295882g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f295883h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(p1 p1Var, FinderItem finderItem, FeedData feedData, long j16, boolean z16) {
        super(0);
        this.f295879d = p1Var;
        this.f295880e = finderItem;
        this.f295881f = feedData;
        this.f295882g = j16;
        this.f295883h = z16;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        q0 q0Var;
        f94 f94Var;
        FinderObject finderObject;
        f94 f94Var2;
        ku0 ku0Var;
        p1 p1Var = this.f295879d;
        if (p1Var.B1()) {
            FinderItem finderItem = this.f295880e;
            zd2 object_extend = finderItem.getFinderObject().getObject_extend();
            int integer = (object_extend == null || (ku0Var = (ku0) object_extend.getCustom(38)) == null) ? 0 : ku0Var.getInteger(0);
            String str = v1.f296005a;
            q0 q0Var2 = p1Var.f295939w;
            al2 al2Var = q0Var2 != null ? q0Var2.f295955d : null;
            FeedData nextFeedData = this.f295881f;
            kotlin.jvm.internal.o.g(nextFeedData, "nextFeedData");
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[7];
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(nextFeedData.getId()));
            String sessionBuffer = nextFeedData.getSessionBuffer();
            if (sessionBuffer == null) {
                sessionBuffer = "";
            }
            lVarArr[1] = new oh5.l("session_buffer", sessionBuffer);
            lVarArr[2] = new oh5.l("last_completed_feedid", ah0.v.t(this.f295882g));
            lVarArr[3] = new oh5.l("continue_play_type", Integer.valueOf(integer));
            if (al2Var == null || (string = al2Var.getString(1)) == null) {
                string = "";
            }
            lVarArr[4] = new oh5.l("source_contextid", string);
            lVarArr[5] = new oh5.l("source_commentscene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : "");
            lVarArr[6] = new oh5.l("float_frame_sessionid", v1.f296005a);
            ((kq1.a) vVar).Qb("float_frame_feed_play_next", null, ph5.c1.j(lVarArr), 1, true);
            long j16 = we2.u0.f391426a.j(finderItem);
            if (j16 <= 0) {
                kg2 playhistory_info = finderItem.getFeedObject().getPlayhistory_info();
                j16 = playhistory_info != null ? playhistory_info.getInteger(0) : 0;
            }
            p1Var.U2();
            ej2.h hVar = ej2.h.f221756a;
            long feedId = nextFeedData.getFeedId();
            q04 q04Var = nextFeedData.getMediaList().get(0);
            kotlin.jvm.internal.o.f(q04Var, "get(...)");
            p4 p4VarC = hVar.c(feedId, q04Var, false);
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            FinderThumbPlayerProxy finderThumbPlayerProxy = new FinderThumbPlayerProxy(context);
            p1Var.f295940x = finderThumbPlayerProxy;
            finderThumbPlayerProxy.v(p4VarC, false, nextFeedData);
            p1.K2(p1Var, finderThumbPlayerProxy, j16, 0.0f, false, false, 12, null);
            q0 q0Var3 = p1Var.f295939w;
            if (q0Var3 != null) {
                q0Var3.f295959h = nextFeedData;
            }
            if (q0Var3 != null && (f94Var2 = q0Var3.f295965n) != null) {
                f94Var2.set(11, finderItem.getFeedObject());
            }
            p1Var.C2(4, nextFeedData, "", finderThumbPlayerProxy.getF122832n(), null, 0L, 1.0f, null, false, true, p1Var.F, false);
            p1Var.m2().setMusicCtrlBtnStatus(true);
            if (this.f295883h && (q0Var = p1Var.B) != null && (f94Var = q0Var.f295965n) != null && (finderObject = (FinderObject) f94Var.getCustom(11)) != null) {
                try {
                    l30 l30Var = new l30();
                    l30Var.d(new sl().parseFrom(finderObject.toByteArray()));
                    n53.i0 i0VarA = n53.k0.f308962d.a();
                    n53.h1 h1VarG0 = i0VarA != null ? ((n53.k0) i0VarA).g0() : null;
                    if (h1VarG0 != null) {
                        byte[] byteArray = l30Var.toByteArray();
                        long cppPointer = ((n53.i1) h1VarG0).getCppPointer();
                        kotlin.jvm.internal.o.d(byteArray);
                        UR_2D5C.UR_AD3A(cppPointer, byteArray);
                        int i16 = n53.g1.f308956d;
                        String playSessionId = UR_6075.UR_BC6E();
                        q0 q0Var4 = p1Var.B;
                        if (q0Var4 != null) {
                            kotlin.jvm.internal.o.g(playSessionId, "<set-?>");
                            q0Var4.f295968q = playSessionId;
                        }
                        kotlin.jvm.internal.o.g(playSessionId, "playSessionId");
                        UR_2D5C.UR_593C(((n53.i1) h1VarG0).getCppPointer(), playSessionId);
                    }
                } catch (Exception e16) {
                    m2.s("FinderVideoPassive", "updatePlayingFeed ex " + e16.getMessage(), null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
