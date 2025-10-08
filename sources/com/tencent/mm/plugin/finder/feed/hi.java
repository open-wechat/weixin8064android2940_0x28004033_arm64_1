package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONObject;
import wq4.jp1;
import wq4.s12;

/* loaded from: classes2.dex */
public final class hi {

    /* renamed from: a, reason: collision with root package name */
    public static final hi f101066a = new hi();

    public static final void a(hi hiVar, AppCompatActivity activity, String str, String str2, FinderItem finderItem, di5.l lVar) {
        hiVar.getClass();
        FinderObject feedObject = finderItem.getFeedObject();
        oh5.g gVar = j42.i0.f276623a;
        kotlin.jvm.internal.o.g(feedObject, "<this>");
        if (!((feedObject.getPermissionFlag() & 1) == 0)) {
            String string = activity.getString(R.string.exu);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            j42.a1.x(activity, string);
            return;
        }
        StringBuilder sb6 = new StringBuilder("share live  ");
        sb6.append(finderItem.getId());
        sb6.append(' ');
        FinderObject feedObject2 = finderItem.getFeedObject();
        sb6.append(feedObject2 != null ? Integer.valueOf(feedObject2.getForward_style()) : null);
        sb6.append(" to conversation,liveId:");
        jp1 liveInfo = finderItem.getLiveInfo();
        sb6.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
        sb6.append(",desc:");
        sb6.append(finderItem.getDescription());
        sb6.append(",liveStatus ");
        jp1 liveInfo2 = finderItem.getLiveInfo();
        sb6.append(liveInfo2 != null ? Integer.valueOf(liveInfo2.getInteger(2)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", sb6.toString(), null);
        rn0.q qVar = new rn0.q();
        pp2.c cVar = new pp2.c();
        s12 finderLive = finderItem.getFinderLive();
        kotlin.jvm.internal.o.g(finderLive, "<set-?>");
        cVar.f329411b = finderLive;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a(activity).c(pp2.s8.class))).D3(cVar.f329411b);
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a(activity).c(pp2.s8.class))).C3(cVar.f329411b);
        qVar.f(cVar);
        oh5.l lVarC = hiVar.c(finderItem);
        qVar.f347435i = ((Number) lVarC.f319907d).intValue();
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48243gj0);
        Intent intent = new Intent();
        intent.putExtra("Retr_Msg_Type", ((Number) lVarC.f319908e).intValue());
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVar, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        intent.putExtra("Retr_MsgQuickShare", true);
        intent.putExtra("custom_send_text", str);
        intent.putExtra("Select_Conv_User", str2);
        intent.putExtra("Retr_finder_in_stream", true);
        intent.setClassName(activity, "com.tencent.mm.ui.transmit.MsgRetransmitUI");
        MMFragmentActivity mMFragmentActivity = activity instanceof MMFragmentActivity ? (MMFragmentActivity) activity : null;
        com.tencent.mm.ui.oc ocVarStartActivityForResult = mMFragmentActivity != null ? mMFragmentActivity.startActivityForResult(intent) : null;
        if (ocVarStartActivityForResult != null) {
            ((com.tencent.mm.ui.tc) ocVarStartActivityForResult).f196675a = new fi(finderItem, lVar);
        }
    }

    public static final void b(hi hiVar) {
        hiVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "3");
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434008m, jSONObject.toString(), null, 4, null);
    }

    public final oh5.l c(FinderItem finderItem) {
        if (!((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(finderItem.getLiveInfo())) {
            if (!((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ya(finderItem.getLiveInfo())) {
                return new oh5.l(63, 23);
            }
        }
        return new oh5.l(88, 31);
    }
}
