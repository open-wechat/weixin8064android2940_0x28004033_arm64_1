package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.qc;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.al2;
import wq4.jp1;
import wq4.u06;
import wq4.yq4;

/* loaded from: classes2.dex */
public final class y6 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f97204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f97205e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97206f;

    public y6(Bundle bundle, AppCompatActivity appCompatActivity, BaseFinderFeed baseFinderFeed) {
        this.f97204d = bundle;
        this.f97205e = appCompatActivity;
        this.f97206f = baseFinderFeed;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
        BaseFinderFeed feed = this.f97206f;
        AppCompatActivity activity = this.f97205e;
        if (i17 != -1) {
            kotlin.jvm.internal.o.g(activity, "activity");
            Object objA = d05.z.f207384a.a(activity).a(jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            g42.d dVarR = pp2.k9.R((pp2.k9) objA, 0, 1, null);
            if (dVarR != null) {
                dVarR.a(new g42.a(4, feed.getFeedObject().getExpectId()));
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "4");
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434008m, jSONObject.toString(), null, 4, null);
            return;
        }
        Bundle bundle = this.f97204d;
        if ((bundle != null ? bundle.getInt("FinderLiveShareExtraScene") : 0) == 1) {
            tw4.e1.S(activity, activity.getString(R.string.f46493xh));
        } else {
            tw4.e1.S(activity, activity.getString(R.string.f46532yi));
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        Object objA2 = d05.z.f207384a.a(activity).a(jz.class);
        kotlin.jvm.internal.o.f(objA2, "get(...)");
        g42.d dVarR2 = pp2.k9.R((pp2.k9) objA2, 0, 1, null);
        if (dVarR2 != null) {
            dVarR2.a(new g42.a(2, feed.getFeedObject().getExpectId()));
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "2");
        bv4.m mVarC2 = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qa.L6((qa) mVarC2, yc2.i4.f434008m, jSONObject2.toString(), null, 4, null);
        kotlin.jvm.internal.o.g(feed, "feed");
        LinkedList linkedList = new LinkedList();
        u06 u06Var = new u06();
        u06Var.set(0, Long.valueOf(feed.getFeedObject().getId()));
        u06Var.set(4, feed.getFeedObject().getObjectNonceId());
        yq4 yq4Var = new yq4();
        yq4Var.set(18, 1);
        yq4Var.set(7, 1);
        u06Var.set(3, yq4Var);
        String sessionBuffer = feed.getFeedObject().getFeedObject().getSessionBuffer();
        if (sessionBuffer == null) {
            sessionBuffer = "";
        }
        u06Var.set(8, sessionBuffer);
        u06Var.set(5, feed.getFeedObject().getUserName());
        u06Var.set(10, 65);
        jp1 liveInfo = feed.getFeedObject().getLiveInfo();
        u06Var.set(19, Long.valueOf(liveInfo != null ? liveInfo.getLong(0) : 0L));
        linkedList.add(u06Var);
        al2 al2Var = new al2();
        al2Var.set(5, 65);
        new g32.o2(linkedList, al2Var).j().H(new f6(linkedList));
    }
}
