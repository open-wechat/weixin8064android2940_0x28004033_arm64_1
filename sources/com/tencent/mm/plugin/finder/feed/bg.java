package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.ad2;
import wq4.ef2;
import wq4.qw1;
import wq4.y61;

/* loaded from: classes2.dex */
public final class bg extends UIComponent implements pp2.c7 {

    /* renamed from: d, reason: collision with root package name */
    public final String f100522d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f100523e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f100522d = "FinderLiveFeedUIC";
        this.f100523e = new HashMap();
    }

    public static final void B3(bg bgVar, long j16, ad2 ad2Var) {
        bgVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(bgVar.f100522d, "updateLiveInfo objectId=" + j16 + " liveInfo=" + ad2Var.hashCode(), null);
        bgVar.f100523e.put(Long.valueOf(j16), ad2Var);
    }

    public y61 C3(long j16) {
        qw1 qw1Var;
        ad2 ad2Var = (ad2) this.f100523e.get(Long.valueOf(j16));
        if (ad2Var == null || (qw1Var = (qw1) ad2Var.getCustom(6)) == null) {
            return null;
        }
        return (y61) qw1Var.getCustom(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object D3(long r32, java.lang.String r34, long r35, android.content.Context r37, kotlin.coroutines.Continuation r38) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.bg.D3(long, java.lang.String, long, android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void E3(long j16, String str, long j17, Context context) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f100522d, "tryFetchPreloadInfo objectId:" + j16 + " nonceId:" + str + " context:" + context, null);
        if (C3(j16) == null) {
            ArrayList arrayList = new ArrayList();
            ef2 ef2Var = new ef2();
            ef2Var.set(0, Long.valueOf(j16));
            ef2Var.set(1, str == null ? "" : str);
            ef2Var.set(5, Long.valueOf(j17));
            arrayList.add(ef2Var);
            bv4.m mVarC = bv4.n0.c(dz0.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            e65.d dVarS = ah0.v.S(dz0.qa.wd((dz0.qa) mVarC, arrayList, 3, 0, 0, null, null, null, null, 0, null, null, null, null, context != null ? ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).aa(context) : null, null, 24572, null).j(), new ag(this, j16, str));
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity != null) {
                dVarS.m(mMActivity);
            }
        }
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f100523e.clear();
    }
}
