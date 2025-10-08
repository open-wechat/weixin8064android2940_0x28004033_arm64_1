package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.ag;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.qc;
import wq4.al2;

/* loaded from: classes2.dex */
public final class e7 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f96652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f96653e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderItem f96654f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f96655g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f96656h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ al2 f96657i;

    public e7(boolean z16, MMFragmentActivity mMFragmentActivity, FinderItem finderItem, di5.p pVar, int i16, al2 al2Var) {
        this.f96652d = z16;
        this.f96653e = mMFragmentActivity;
        this.f96654f = finderItem;
        this.f96655g = pVar;
        this.f96656h = i16;
        this.f96657i = al2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        boolean z16 = i17 == -1;
        Boolean boolValueOf = null;
        String stringExtra = intent != null ? intent.getStringExtra("sns_upload_desc") : null;
        FinderItem feedItem = this.f96654f;
        MMFragmentActivity activity = this.f96653e;
        if (z16) {
            if (this.f96652d) {
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activity);
                b4Var.f198353c = activity.getString(R.string.f46532yi);
                b4Var.c();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "share feed to sns desc = " + stringExtra, null);
                kotlin.jvm.internal.o.g(activity, "context");
                ag agVar = (ag) d05.z.f207384a.a(activity).e(ag.class);
                if (agVar != null) {
                    kotlin.jvm.internal.o.g(feedItem, "feedItem");
                    FinderObject feedObject = feedItem.getFeedObject();
                    oh5.g gVar = j42.i0.f276623a;
                    boolean z17 = ((feedObject != null ? feedObject.getPermissionFlag() : 0) & 67108864) == 0;
                    int iE = com.tencent.mm.ui.tools.q3.e(stringExtra, com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2);
                    StringBuilder sb6 = new StringBuilder("enable=");
                    boolean z18 = agVar.f125751m;
                    sb6.append(z18);
                    sb6.append(" hasPermission:");
                    sb6.append(z17);
                    sb6.append(" maxLen=");
                    oh5.g gVar2 = agVar.f125752n;
                    sb6.append(((Number) ((oh5.n) gVar2).getValue()).intValue());
                    sb6.append(" desc=");
                    sb6.append(stringExtra);
                    sb6.append(" len:");
                    sb6.append(stringExtra != null ? Integer.valueOf(stringExtra.length()) : null);
                    sb6.append(" count:");
                    sb6.append(iE);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderFeedShareDescToCommentUIC", sb6.toString(), null);
                    if (z18) {
                        if (!(stringExtra == null || stringExtra.length() == 0) && iE <= ((Number) ((oh5.n) gVar2).getValue()).intValue() && z17) {
                            agVar.f125747f = feedItem;
                            agVar.f125748g = stringExtra;
                            agVar.f125745d = true;
                            if (agVar.f125746e) {
                                agVar.f125745d = true;
                            } else {
                                View rootView = agVar.getRootView();
                                oh5.n nVar = (oh5.n) agVar.f125754p;
                                rootView.removeCallbacks((Runnable) nVar.getValue());
                                agVar.getRootView().postDelayed((Runnable) nVar.getValue(), 500L);
                            }
                        }
                    }
                }
            }
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        Object objA = d05.z.f207384a.a(activity).a(jz.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        g42.d dVarR = pp2.k9.R((pp2.k9) objA, 0, 1, null);
        if (dVarR != null) {
            feedItem.getExpectId();
            if (z16) {
                dVarR.a(new g42.a(2, feedItem.getExpectId()));
            } else {
                dVarR.a(new g42.a(4, feedItem.getExpectId()));
            }
        }
        String stringExtra2 = intent != null ? intent.getStringExtra("sns_upload_session_id") : null;
        di5.p pVar = this.f96655g;
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(z16), stringExtra2);
        }
        long j16 = z16 ? 1L : 2L;
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        long id6 = feedItem.getId();
        int i18 = this.f96656h;
        al2 al2Var = this.f96657i;
        FinderItem finderItem = this.f96654f;
        if (stringExtra != null) {
            boolValueOf = Boolean.valueOf(stringExtra.length() > 0);
        }
        fk2.f3.xd(f3Var, id6, i18, j16, "", al2Var, 0L, finderItem, boolValueOf, 32, null);
    }
}
