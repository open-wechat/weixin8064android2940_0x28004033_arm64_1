package com.tencent.mm.plugin.finder.assist;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMFragmentActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import wq4.al2;

/* loaded from: classes2.dex */
public final class a6 {

    /* renamed from: a */
    public static final a6 f96519a = new a6();

    public final int a() throws NumberFormatException {
        long jT = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_TODAY_REMIND_COUNT_LONG_SYNC, 0L);
        if (jT == 0) {
            return 0;
        }
        String str = new SimpleDateFormat("yyyyMMdd").format((Object) new Date());
        kotlin.jvm.internal.o.d(str);
        long j16 = Long.parseLong(str);
        long j17 = jT / 1000;
        long j18 = j17 == j16 ? jT % j16 : 0L;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRingToneManager", "getTodayRemindCount today:" + j16 + " formatToday:" + j17 + " formatCount:" + jT + " remindCount:" + j18, null);
        return (int) j18;
    }

    public final boolean b(BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        FinderObject finderObject = feed.getFeedObject().getFinderObject();
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc == null || feed.getFeedObject().isMemberFeed()) {
            return false;
        }
        q80.d1 d1Var = (q80.d1) bv4.n0.c(q80.d1.class);
        FinderMedia first = objectDesc.getMedia().getFirst();
        kotlin.jvm.internal.o.f(first, "getFirst(...)");
        cm3.i iVarAa = ((p80.u0) d1Var).aa(finderObject, first);
        ((p80.i0) ((q80.u0) bv4.n0.c(q80.u0.class))).getClass();
        String strS = nt0.w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        cm3.i iVarJ = tl3.i0.j(strS);
        if (iVarAa.f25279d == null) {
            int i16 = iVarAa.f25292q;
            if (i16 == 0 || iVarJ.f25292q != i16) {
                return false;
            }
        } else if (iVarJ.f25290o != iVarAa.f25290o) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((p80.q0) ((q80.w0) bv4.n0.c(q80.w0.class))).getClass();
        cm3.i iVarI = tl3.i0.i("");
        long j16 = iVarI != null ? iVarI.f25294s : 0L;
        return j16 != 0 && jCurrentTimeMillis - j16 <= 7776000000L;
    }

    public final void d(AppCompatActivity context, BaseFinderFeed feed, long j16, boolean z16, String str, String reportJson, int i16, c75.s0 s0Var, di5.l feedOp) {
        FinderObjectDesc objectDesc;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(reportJson, "reportJson");
        kotlin.jvm.internal.o.g(feedOp, "feedOp");
        FinderObject finderObject = feed.getFeedObject().getFinderObject();
        if (finderObject == null || (objectDesc = finderObject.getObjectDesc()) == null) {
            return;
        }
        q80.d1 d1Var = (q80.d1) bv4.n0.c(q80.d1.class);
        FinderMedia first = objectDesc.getMedia().getFirst();
        kotlin.jvm.internal.o.f(first, "getFirst(...)");
        cm3.i iVarAa = ((p80.u0) d1Var).aa(finderObject, first);
        q80.t0 t0Var = (q80.t0) bv4.n0.c(q80.t0.class);
        long id6 = finderObject.getId();
        ((p80.k0) t0Var).getClass();
        cm3.i iVarA = xl3.d.a(id6);
        if (iVarA != null) {
            iVarAa.l(iVarA.f25283h);
            String str2 = iVarA.f25284i;
            kotlin.jvm.internal.o.g(str2, "<set-?>");
            iVarAa.f25284i = str2;
            String str3 = iVarA.f25285j;
            kotlin.jvm.internal.o.g(str3, "<set-?>");
            iVarAa.f25285j = str3;
        }
        String stringExtra = context.getIntent().getStringExtra("KEY_RINGTONE_TO_USERNAME");
        String str4 = stringExtra == null ? "" : stringExtra;
        int intExtra = context.getIntent().getIntExtra("KEY_RINGTONE_CHANNEL", 11);
        int intExtra2 = context.getIntent().getIntExtra("KEY_RINGTONE_CHOOSE_SCENE", 0);
        String stringExtra2 = context.getIntent().getStringExtra("KEY_RINGTONE_REC_REQUEST_ID");
        String str5 = stringExtra2 == null ? "" : stringExtra2;
        boolean booleanExtra = context.getIntent().getBooleanExtra("KEY_IS_VIDEO_STREAM", false);
        bv4.m mVarC = bv4.n0.c(q80.u0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        androidx.lifecycle.o lifecycle = context.getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
        jm3.q.a(context, lifecycle, str4, iVarAa, j16, intExtra, intExtra2, str5, booleanExtra, true, null, new z5(context, s0Var, finderObject, str, z16, reportJson, i16, feedOp, feed));
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        if (al2VarJ3 != null) {
            fk2.i0.f230361a.b(al2VarJ3, feed, 44);
        }
    }
}
