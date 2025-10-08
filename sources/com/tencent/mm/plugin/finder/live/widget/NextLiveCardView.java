package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jp1;
import wq4.mx3;
import wq4.zg0;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/NextLiveCardView;", "Lcom/tencent/mm/plugin/finder/live/view/EasySimpleLivingCardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class NextLiveCardView extends EasySimpleLivingCardView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NextLiveCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView
    public void b(FinderItem item) throws JSONException {
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "report nextLive clicked", null);
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        sf2.s2 s2Var = ((wd2.u5) zVar.a((AppCompatActivity) context).a(wd2.u5.class)).f391123e;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("liveid", ah0.v.t(s2Var.f355588m.getLong(0)));
        jSONObject.put("exposeType", 1);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        yc2.u1 u1Var = yc2.u1.f434591n;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "abel end page log, 21053, action=7, extra=".concat(string), null);
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        long refObjectId = item.getRefObjectId();
        jp1 liveInfo = item.getLiveInfo();
        long j16 = liveInfo != null ? liveInfo.getLong(0) : -1L;
        String userName = item.getUserName();
        long integer = item.getLiveInfo() != null ? r0.getInteger(1) : -1L;
        yc2.m1 m1Var = yc2.m1.f434097d;
        h0Var.cb(refObjectId, j16, userName, -1L, integer, u1Var, "temp_30", string, 1, item.getFeedObject());
    }

    @Override // com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView
    public void c(FinderItem item, int i16) throws JSONException {
        String nickname;
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "report nextLive exposed", null);
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        sf2.s2 s2Var = ((wd2.u5) zVar.a((AppCompatActivity) context).a(wd2.u5.class)).f391123e;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("liveid", ah0.v.t(s2Var.f355588m.getLong(0)));
        jSONObject.put("exposeType", 1);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        yc2.u1 u1Var = yc2.u1.f434586f;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "abel end page log, 21053, action=2, extra=".concat(string), null);
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        String userName = item.getUserName();
        String strValueOf = String.valueOf(item.getRefObjectId());
        long refObjectId = item.getRefObjectId();
        jp1 liveInfo = item.getLiveInfo();
        long j16 = liveInfo != null ? liveInfo.getLong(0) : 0L;
        yc2.m1 m1Var = yc2.m1.f434097d;
        jp1 liveInfo2 = item.getLiveInfo();
        int integer = liveInfo2 != null ? liveInfo2.getInteger(1) : -1;
        FinderObject feedObject = item.getFeedObject();
        if (feedObject == null || (nickname = feedObject.getNickname()) == null) {
            nickname = "";
        }
        ((f12.a1) qaVar).aa(new yc2.d0(null, userName, i16, strValueOf, refObjectId, j16, u1Var, "temp_30", integer, nickname, yc2.c0.f433766f, false, false, 0, null, null, string, null, 1L, null, 0, 0L, 0, null, null, null, 66777088, null));
    }

    @Override // com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView
    public void d(FinderItem item, String contextId) throws JSONException {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String strT = ah0.v.t(((wd2.u5) zVar.a((AppCompatActivity) context).a(wd2.u5.class)).f391123e.f355588m.getLong(0));
        Intent intent = new Intent();
        JSONObject jSONObject = new JSONObject();
        yc2.m1 m1Var = yc2.m1.f434097d;
        jSONObject.put("enter_immerse_type", "temp_30");
        jSONObject.put("liveid", strT);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        intent.putExtra("key_chnl_extra", wk5.i0.r(string, ",", ";", false));
        intent.putExtra("KEY_FEED_END_PAGE_EXPOSE_TYPE", 1);
        qb2.nc ncVar = qb2.nc.f334681a;
        xd2.n nVar = qb2.nc.D;
        if (nVar != null) {
            nVar.b(intent);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(item.getFeedObject());
        zg0 zg0Var = new zg0();
        zg0Var.set(0, contextId);
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        mx3 mx3Var = new mx3();
        mx3Var.set(5, item.getFeedObject());
        zg0Var.set(6, mx3Var);
        zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((v52.f1) e0Var).ma(context2, intent, arrayList, 0, zg0Var, null);
    }
}
