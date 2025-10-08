package com.tencent.mm.plugin.finder.live.viewmodel;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.component.UIComponent;
import dz0.pa;
import wq4.o15;
import wq4.s12;
import wq4.tm2;
import wq4.um2;

/* loaded from: classes2.dex */
public final class q9 extends UIComponent implements pp2.s8 {

    /* renamed from: h */
    public static final p9 f110896h = new p9(null);

    /* renamed from: d */
    public String f110897d;

    /* renamed from: e */
    public o15 f110898e;

    /* renamed from: f */
    public boolean f110899f;

    /* renamed from: g */
    public di5.a f110900g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110897d = "";
    }

    public void B3(String encryptedFeedId, long j16) {
        o15 o15Var;
        kotlin.jvm.internal.o.g(encryptedFeedId, "encryptedFeedId");
        o15 o15Var2 = this.f110898e;
        if (!kotlin.jvm.internal.o.b(o15Var2 != null ? o15Var2.getString(2) : null, encryptedFeedId) || (o15Var = this.f110898e) == null) {
            return;
        }
        o15Var.set(0, Long.valueOf(j16));
    }

    public void C3(s12 s12Var) {
        if (s12Var == null) {
            return;
        }
        try {
            s12Var.set(42, ah0.v.t(((yc2.p0) bv4.n0.c(yc2.p0.class)).ma(ah0.v.Y(s12Var.getString(0)))));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductTraceUIC", "insertEnterSessionId " + s12Var.getString(42), null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderProductTraceUIC", th6, "", new Object[0]);
        }
    }

    public void D3(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            boolean z16 = true;
            if (obj instanceof s12) {
                long jY = ah0.v.Y(((s12) obj).getString(0));
                o15 o15Var = this.f110898e;
                if (o15Var == null || jY != o15Var.getLong(1)) {
                    z16 = false;
                }
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderProductTraceUIC", "insertLastGMsgId to live, lastGMsgId:" + this.f110897d, new Object[0]);
                    ((s12) obj).set(41, this.f110897d);
                    return;
                }
                return;
            }
            if (!(obj instanceof um2)) {
                if (obj instanceof tm2) {
                    com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderProductTraceUIC", "insertLastGMsgId to profile, lastGMsgId:" + this.f110897d, new Object[0]);
                    ((tm2) obj).set(7, this.f110897d);
                    return;
                }
                return;
            }
            long jY2 = ah0.v.Y(((um2) obj).getString(0));
            o15 o15Var2 = this.f110898e;
            if (o15Var2 == null || jY2 != o15Var2.getLong(0)) {
                z16 = false;
            }
            if (z16 || this.f110899f) {
                com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderProductTraceUIC", "insertLastGMsgId to feed, lastGMsgId:" + this.f110897d, new Object[0]);
                ((um2) obj).set(27, this.f110897d);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderProductTraceUIC", th6, "", new Object[0]);
        }
    }

    public Intent E3(Intent intent) {
        if (intent == null) {
            intent = new Intent();
        }
        f110896h.a(intent, this.f110897d, this.f110898e);
        return intent;
    }

    public Intent F3(long j16, Intent intent) {
        if (intent == null) {
            intent = new Intent();
        }
        o15 o15Var = this.f110898e;
        boolean z16 = false;
        if (o15Var != null && o15Var.getLong(0) == j16) {
            z16 = true;
        }
        if (z16 || this.f110899f) {
            f110896h.a(intent, this.f110897d, this.f110898e);
        }
        return intent;
    }

    public FinderJumpInfo G3(long j16, FinderJumpInfo jumpInfo) {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        o15 o15Var = this.f110898e;
        boolean z16 = false;
        if (o15Var != null && o15Var.getLong(1) == j16) {
            z16 = true;
        }
        if (z16) {
            f110896h.b(this.f110897d, jumpInfo);
        }
        return jumpInfo;
    }

    public j11.w0 I3(long j16, j11.w0 bundle) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
        o15 o15Var = this.f110898e;
        boolean z16 = false;
        if (o15Var != null && o15Var.getLong(1) == j16) {
            z16 = true;
        }
        if (z16) {
            f110896h.c(this.f110897d, bundle);
        }
        return bundle;
    }

    public void J3(String gmsgId, o15 o15Var) {
        kotlin.jvm.internal.o.g(gmsgId, "gmsgId");
        StringBuilder sb6 = new StringBuilder("set gmsgid manually, gmsgid = ");
        sb6.append(gmsgId);
        sb6.append(", extraInfo: liveId = ");
        sb6.append(o15Var != null ? Long.valueOf(o15Var.getLong(1)) : null);
        sb6.append(", feedId = ");
        sb6.append(o15Var != null ? Long.valueOf(o15Var.getLong(0)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductTraceUIC", sb6.toString(), null);
        this.f110897d = gmsgId;
        this.f110898e = o15Var;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("FINDER_PRODUCT_LAST_GLOBAL_MSG_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f110897d = stringExtra;
        o15 o15Var = new o15();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("FINDER_PRODUCT_TRACE_EXTRA_INFO");
        if (byteArrayExtra == null) {
            o15Var = null;
        } else {
            try {
                o15Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.f110898e = o15Var;
        pa paVar = (pa) bv4.n0.c(pa.class);
        Activity context = getContext();
        ((dz0.d2) paVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        this.f110899f = context instanceof FinderProfileTimeLineUI;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductTraceUIC", "onCreate activity:" + getActivity() + " lastGMsgId:" + this.f110897d + ", traceExtraInfo:" + f110896h.d(this.f110898e), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        di5.a aVar = this.f110900g;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
