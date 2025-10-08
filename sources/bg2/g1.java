package bg2;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidExposeStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.c3;
import sf2.j5;
import wq4.d22;
import wq4.i52;
import wq4.t71;
import wq4.w74;

/* loaded from: classes9.dex */
public final class g1 extends c75.p {

    /* renamed from: a */
    public final /* synthetic */ q1 f15523a;

    public g1(q1 q1Var) {
        this.f15523a = q1Var;
    }

    @Override // c75.p
    public void b(Set recordsSet) throws JSONException {
        q1 q1Var;
        Iterator it;
        Object obj;
        int iIntValue;
        String strX;
        i52 i52Var;
        d22 d22Var;
        Object tag;
        Object tag2;
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        String str = "NearbyLiveViewCallback";
        Object obj2 = null;
        m2.j("NearbyLiveViewCallback", "onExposeTimeRecorded: size = " + recordsSet.size(), null);
        LinkedList linkedList = new LinkedList();
        Iterator it5 = recordsSet.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            q1Var = this.f15523a;
            if (!zHasNext) {
                break;
            }
            c75.j jVar = (c75.j) it5.next();
            c75.c cVar = jVar.f20381a;
            if (cVar instanceof sf2.f1) {
                w74 w74Var = new w74();
                c75.c cVar2 = jVar.f20381a;
                kotlin.jvm.internal.o.e(cVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderFeedLive");
                sf2.f1 f1Var = (sf2.f1) cVar2;
                w74Var.set(0, Long.valueOf(f1Var.getItemId()));
                c3.f355288d.f(w74Var, q1Var.f15598f.getCommentScene(), -1);
                w74Var.set(5, Integer.valueOf((int) jVar.f20384d));
                w74Var.set(6, Integer.valueOf(jVar.f20385e));
                w74Var.set(4, f1Var.c0());
                View view = jVar.f20386f;
                if (view == null || (tag2 = view.getTag(R.id.k62)) == null) {
                    Integer num = 0;
                    iIntValue = num.intValue();
                } else {
                    long jLongValue = tag2 instanceof Long ? ((Long) tag2).longValue() : 0L;
                    iIntValue = Integer.valueOf(jLongValue != 0 ? (int) (SystemClock.elapsedRealtime() - jLongValue) : 0).intValue();
                }
                w74Var.set(7, Integer.valueOf(iIntValue));
                View view2 = jVar.f20386f;
                w74Var.set(8, Boolean.valueOf((view2 == null || (tag = view2.getTag(R.id.k67)) == null) ? false : Boolean.valueOf(((Boolean) tag).booleanValue()).booleanValue()));
                w74Var.set(9, Long.valueOf(jVar.f20382b));
                w74Var.set(13, Long.valueOf(jVar.f20382b));
                w74Var.set(12, Integer.valueOf(w74Var.getInteger(5)));
                bh2.l lVar = bh2.l.f15935a;
                MMActivity mMActivity = q1Var.f15596d;
                int i16 = jVar.f20385e;
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) cVar2;
                t71 t71Var = b.f15489x;
                int integer = (t71Var == null || (d22Var = (d22) t71Var.getCustom(11)) == null) ? 0 : d22Var.getInteger(0);
                int iL = q1Var.l();
                AbsNearByFragment absNearByFragment = q1Var.f15597e;
                NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = absNearByFragment instanceof NearbyLiveSquareTabFragment ? (NearbyLiveSquareTabFragment) absNearByFragment : null;
                JSONObject jSONObjectD = lVar.d(mMActivity, i16, baseFinderFeed, integer, iL, (nearbyLiveSquareTabFragment == null || (i52Var = nearbyLiveSquareTabFragment.f114606t) == null) ? 0 : i52Var.getInteger(0), q1Var.l() != 0, false);
                c cVar3 = q1Var.f15598f;
                String commentScene = String.valueOf(cVar3.getCommentScene());
                kotlin.jvm.internal.o.g(commentScene, "commentScene");
                rg2.h hVar = rg2.h.f345705a;
                it = it5;
                String str2 = str;
                long j16 = jVar.f20385e;
                yc2.u1 u1Var = yc2.u1.f434602y;
                jSONObjectD.put("exp_time", (int) jVar.f20384d);
                String string = jSONObjectD.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                hVar.a(f1Var, j16, u1Var, commentScene, string);
                linkedList.add(w74Var);
                q1Var.f15608s.g(f1Var, jVar.f20385e, yc2.u1.f434586f, String.valueOf(cVar3.getCommentScene()), (absNearByFragment == null || (strX = absNearByFragment.X()) == null) ? "" : strX, q1Var.f15610u.a(jVar.f20385e, jVar.f20386f, "onExpose"));
                str = str2;
                obj = null;
                m2.j(str, "onExposeTimeRecorded pos:" + jVar.f20385e + " feedId: " + w74Var.getLong(0) + "  startTime: " + jVar.f20382b + " auto_play_time_ms:" + w74Var.getInteger(7) + " auto_play_with_sound:" + w74Var.getBoolean(8) + " exposeTime:" + jVar.f20384d + " nick:" + f1Var.getFeedObject().getFeedObject().getNickname(), null);
            } else {
                it = it5;
                obj = obj2;
                if (cVar instanceof kr) {
                    String string2 = q1Var.a().getString(2);
                    if (string2 == null) {
                        string2 = "";
                    }
                    FinderBroadcastEidExposeStruct finderBroadcastEidExposeStruct = new FinderBroadcastEidExposeStruct();
                    boolean z16 = x8.f182599a;
                    finderBroadcastEidExposeStruct.f53693d = System.currentTimeMillis();
                    finderBroadcastEidExposeStruct.u("");
                    finderBroadcastEidExposeStruct.p(q1Var.f15610u.a(jVar.f20385e, jVar.f20386f, "onExpose"));
                    finderBroadcastEidExposeStruct.A("");
                    finderBroadcastEidExposeStruct.y("");
                    String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
                    if (strYa == null) {
                        strYa = "";
                    }
                    finderBroadcastEidExposeStruct.w(strYa);
                    finderBroadcastEidExposeStruct.r(q1Var.a().getString(1));
                    finderBroadcastEidExposeStruct.q(String.valueOf(q1Var.a().getInteger(5)));
                    finderBroadcastEidExposeStruct.f53701l = finderBroadcastEidExposeStruct.b("TabContextID", string2, true);
                    finderBroadcastEidExposeStruct.x("");
                    finderBroadcastEidExposeStruct.v("");
                    finderBroadcastEidExposeStruct.f53704o = finderBroadcastEidExposeStruct.b("ref_commentscene", "", true);
                    finderBroadcastEidExposeStruct.s("all_my_follow");
                    finderBroadcastEidExposeStruct.t("");
                    finderBroadcastEidExposeStruct.z(((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md());
                    finderBroadcastEidExposeStruct.k();
                }
            }
            obj2 = obj;
            it5 = it;
        }
        qh2.v.f337103a.g(q1Var.f15598f.getCommentScene(), linkedList);
        if (b.f15488w) {
            return;
        }
        c3.f355288d.d(linkedList);
    }

    @Override // c75.p
    public void c(c75.j item) throws JSONException {
        i52 i52Var;
        d22 d22Var;
        kotlin.jvm.internal.o.g(item, "item");
        c75.c cVar = item.f20381a;
        if (cVar instanceof sf2.f1) {
            LinkedList linkedList = new LinkedList();
            w74 w74Var = new w74();
            kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderFeedLive");
            sf2.f1 f1Var = (sf2.f1) cVar;
            w74Var.set(0, Long.valueOf(f1Var.getItemId()));
            w74Var.set(5, Integer.valueOf((int) item.f20382b));
            w74Var.set(9, Long.valueOf(item.f20382b));
            w74Var.set(6, Integer.valueOf(item.f20385e));
            w74Var.set(4, f1Var.c0());
            w74Var.set(11, 2);
            View view = item.f20386f;
            if (view != null) {
                view.setTag(R.id.k67, Boolean.FALSE);
            }
            View view2 = item.f20386f;
            if (view2 != null) {
                view2.setTag(R.id.k62, 0L);
            }
            c3 c3Var = c3.f355288d;
            q1 q1Var = this.f15523a;
            c3Var.f(w74Var, q1Var.f15598f.getCommentScene(), -1);
            qh2.v vVar = qh2.v.f337103a;
            c cVar2 = q1Var.f15598f;
            ((LinkedList) vVar.a(cVar2.getCommentScene())).add(w74Var);
            linkedList.add(w74Var);
            if (!b.f15488w) {
                c3Var.d(linkedList);
            }
            bh2.l lVar = bh2.l.f15935a;
            MMActivity mMActivity = q1Var.f15596d;
            int i16 = item.f20385e;
            j5 j5Var = (j5) cVar;
            t71 t71Var = b.f15489x;
            int integer = (t71Var == null || (d22Var = (d22) t71Var.getCustom(11)) == null) ? 0 : d22Var.getInteger(0);
            int iL = q1Var.l();
            AbsNearByFragment absNearByFragment = q1Var.f15597e;
            NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = absNearByFragment instanceof NearbyLiveSquareTabFragment ? (NearbyLiveSquareTabFragment) absNearByFragment : null;
            JSONObject jSONObjectD = lVar.d(mMActivity, i16, j5Var, integer, iL, (nearbyLiveSquareTabFragment == null || (i52Var = nearbyLiveSquareTabFragment.f114606t) == null) ? 0 : i52Var.getInteger(0), q1Var.l() != 0, false);
            rg2.h hVar = rg2.h.f345705a;
            long j16 = item.f20385e;
            yc2.u1 u1Var = yc2.u1.f434601x;
            String strValueOf = String.valueOf(cVar2.getCommentScene());
            String string = jSONObjectD.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            hVar.a(f1Var, j16, u1Var, strValueOf, string);
            w74Var.getLong(0);
            f1Var.getFeedObject().getFeedObject().getNickname();
        }
    }
}
