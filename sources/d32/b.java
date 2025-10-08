package d32;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dz0.m7;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import pp2.d7;
import pp2.qa;
import v52.f1;
import wq4.a04;
import wq4.bj1;
import wq4.jp1;
import wq4.mx3;
import wq4.n00;
import wq4.xz3;
import wq4.zg0;
import yc2.m1;
import yc2.u1;

/* loaded from: classes2.dex */
public final class b extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f207741d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f207742e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f207743f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f207744g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f207745h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, BaseFinderFeed baseFinderFeed, int i16, View view, long j16) {
        super(2);
        this.f207741d = gVar;
        this.f207742e = baseFinderFeed;
        this.f207743f = i16;
        this.f207744g = view;
        this.f207745h = j16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        int i16;
        bj1 bj1Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent intent = (Intent) obj2;
        h hVar = h.f207764a;
        BaseFinderFeed baseFinderFeed = this.f207742e;
        if (intent == null) {
            intent = new Intent();
        }
        g gVar = this.f207741d;
        String strA = hVar.a(gVar);
        bv4.m mVarC = n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        long j16 = this.f207743f;
        u1 u1Var = u1.f434591n;
        m1 m1Var = m1.f434097d;
        qa.E1((qa) mVarC, baseFinderFeed, j16, u1Var, "temp_5", strA, null, 32, null);
        MMActivity mMActivity = gVar.f101159d;
        long longExtra = mMActivity.getIntent().getLongExtra("finder_from_feed_id", 0L);
        if (longExtra != 0) {
            intent.putExtra("KEY_ENTER_LIVE_PARAM_FROM_OBJECT_ID", longExtra);
            m2.j("Finder.ProfileFeedUIC", "jumpToLive refObjectId/fromObjectId:".concat(ah0.v.t(longExtra)), null);
        }
        int intExtra = mMActivity.getIntent().getIntExtra("finder_from_feed_type", 0);
        if (intExtra != 0) {
            intent.putExtra("KEY_FINDER_FROM_FEED_TYPE", intExtra);
        }
        m2.j("Finder.FinderBizProfileContract", "enableDragToClose=true", null);
        if (((m7) ((d7) n0.c(d7.class))).ga()) {
            i16 = intExtra;
            ((z22.u) ((a32.e) n0.c(a32.e.class))).Ma(intent, this.f207744g, 280L);
        } else {
            i16 = intExtra;
        }
        intent.putExtra("CURRENT_FEED_ID", baseFinderFeed.getFeedObject().getFeedObject().getId());
        intent.putExtra("LAUNCH_WITH_ANIM", zBooleanValue);
        jp1 liveInfo = baseFinderFeed.getFeedObject().getFeedObject().getLiveInfo();
        intent.putExtra("KEY_ENTER_LIVE_PARAM_VR_LIVE_TYPE", liveInfo != null ? liveInfo.getInteger(42) : 0);
        intent.putExtra("key_chnl_extra", strA);
        jp1 liveInfo2 = baseFinderFeed.getFeedObject().getFeedObject().getLiveInfo();
        if (liveInfo2 != null && (bj1Var = (bj1) liveInfo2.getCustom(45)) != null) {
            intent.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_INFO", bj1Var.toByteArray());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(baseFinderFeed.getFeedObject().getFeedObject());
        zg0 zg0Var = new zg0();
        zg0Var.set(0, "");
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        mx3 mx3Var = new mx3();
        mx3Var.set(1, Integer.valueOf(((jz) d05.z.f207384a.a(mMActivity).a(jz.class)).f126830m));
        mx3Var.set(5, baseFinderFeed.getFeedObject().getFeedObject());
        zg0Var.set(6, mx3Var);
        if (longExtra != 0) {
            a04 a04Var = new a04();
            a04Var.set(13, new n00());
            n00 n00Var = (n00) a04Var.getCustom(13);
            if (n00Var != null) {
                n00Var.set(0, Long.valueOf(longExtra));
            }
            Integer numValueOf = Integer.valueOf(mMActivity.getIntent().getIntExtra("key_from_comment_scene", 0));
            if (!(numValueOf.intValue() != 0)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                n00 n00Var2 = (n00) a04Var.getCustom(13);
                if (n00Var2 != null) {
                    n00Var2.set(2, String.valueOf(iIntValue));
                }
            }
            n00 n00Var3 = (n00) a04Var.getCustom(13);
            if (n00Var3 != null) {
                n00Var3.set(1, Integer.valueOf(i16 == 1 ? 1 : 2));
            }
            LinkedList list = a04Var.getList(20);
            xz3 xz3Var = new xz3();
            xz3Var.set(0, "UserClick");
            xz3Var.set(1, Long.valueOf(this.f207745h));
            list.add(xz3Var);
            zg0Var.set(7, a04Var);
        } else {
            a04 a04Var2 = new a04();
            a04Var2.set(13, new n00());
            Integer numValueOf2 = Integer.valueOf(mMActivity.getIntent().getIntExtra("key_from_comment_scene", 0));
            Integer num = numValueOf2.intValue() != 0 ? numValueOf2 : null;
            if (num != null) {
                int iIntValue2 = num.intValue();
                n00 n00Var4 = (n00) a04Var2.getCustom(13);
                if (n00Var4 != null) {
                    n00Var4.set(2, String.valueOf(iIntValue2));
                }
            }
            zg0Var.set(7, a04Var2);
        }
        ((f1) ((zb5.e0) n0.c(zb5.e0.class))).ma(gVar.f101159d, intent, arrayList, 0, zg0Var, null);
        return oh5.f0.f319900a;
    }
}
