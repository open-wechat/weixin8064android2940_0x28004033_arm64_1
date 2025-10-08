package t42;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.as;
import wq4.ec0;
import wq4.w26;

/* loaded from: classes2.dex */
public final class k2 extends d2 {

    /* renamed from: y, reason: collision with root package name */
    public final String f361041y = "FeedDynamicMultiCardJumperObserver";

    @Override // b52.h, b52.k
    public void d(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        String str;
        Object next;
        ec0 ec0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.d(holder, jumpView, infoEx, z16, aVar);
        z7 z7Var = infoEx.f429606J;
        int i16 = z7Var != null ? z7Var.f361406c : 0;
        StringBuilder sb6 = new StringBuilder("onRealShow: jumperState=");
        sb6.append(i16);
        sb6.append(", jumpId=");
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        sb6.append(finderJumpInfo.getJump_id());
        sb6.append(", feedId=");
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        sb6.append(ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        String string = sb6.toString();
        String str2 = this.f361041y;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string, null);
        if (i16 != 2) {
            BaseFinderFeed baseFinderFeed2 = infoEx.f429616f;
            if (baseFinderFeed2 == null || (str = infoEx.f429619i) == null) {
                return;
            }
            LinkedList<w26> style = finderJumpInfo.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator<T> it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((w26) next).getInteger(2) == 31) {
                        break;
                    }
                }
            }
            w26 w26Var = (w26) next;
            if (w26Var != null && (ec0Var = (ec0) w26Var.getCustom(40)) != null) {
                long integer = ec0Var.getInteger(2) * 1000;
                StringBuilder sb7 = new StringBuilder("tryDelayExpand: delayExpandMs=");
                sb7.append(integer);
                sb7.append(", jumpId=");
                sb7.append(finderJumpInfo.getJump_id());
                sb7.append(", feedId=");
                BaseFinderFeed baseFinderFeed3 = infoEx.f429616f;
                sb7.append(ah0.v.t(baseFinderFeed3 != null ? baseFinderFeed3.getItemId() : 0L));
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
                if (integer > 0) {
                    Context context = holder.f20431e;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
                    com.tencent.mm.sdk.platformtools.q3 q3Var = j7Var != null ? j7Var.f360771e : null;
                    long jUptimeMillis = SystemClock.uptimeMillis() + integer;
                    if (q3Var != null) {
                        q3Var.removeCallbacksAndMessages(g2.f360931z);
                    }
                    if (q3Var != null) {
                        q3Var.postAtTime(new j2(this, infoEx, baseFinderFeed2, holder, jumpView, str), g2.f360931z, jUptimeMillis);
                    }
                }
            }
        }
        y42.u2 u2Var = this.f12662n;
        y42.b bVar = u2Var instanceof y42.b ? (y42.b) u2Var : null;
        if (bVar == null || infoEx.f429632v != 0 || bVar.f429481n <= 0) {
            return;
        }
        infoEx.f429632v = (int) Math.abs((SystemClock.uptimeMillis() - bVar.f429481n) / 1000);
    }

    @Override // b52.h
    public String j() {
        return this.f361041y;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        as asVarM = M(infoEx);
        if (!x8.K0(asVarM != null ? asVarM.getString(1) : null)) {
            as asVarO = O(infoEx);
            if (!x8.K0(asVarO != null ? asVarO.getString(1) : null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02e3 A[PHI: r14
  0x02e3: PHI (r14v130 java.lang.String) = (r14v23 java.lang.String), (r14v134 java.lang.String) binds: [B:61:0x02dd, B:47:0x02a3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // b52.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(com.tencent.mm.plugin.finder.model.BaseFinderFeed r39, c75.s0 r40, android.view.View r41, y42.l0 r42, java.lang.String r43) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.k2.p(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String):void");
    }

    @Override // b52.h
    public void z(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException, Resources.NotFoundException {
        BaseFinderFeed baseFinderFeed;
        String str;
        Object next;
        ec0 ec0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.z(holder, jumpView, infoEx);
        z7 z7Var = infoEx.f429606J;
        int i16 = z7Var != null ? z7Var.f361406c : 0;
        StringBuilder sb6 = new StringBuilder("onVideoFinish: jumperState=");
        sb6.append(i16);
        sb6.append(", jumpId=");
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        sb6.append(finderJumpInfo.getJump_id());
        sb6.append(", feedId=");
        BaseFinderFeed baseFinderFeed2 = infoEx.f429616f;
        sb6.append(ah0.v.t(baseFinderFeed2 != null ? baseFinderFeed2.getItemId() : 0L));
        String string = sb6.toString();
        String str2 = this.f361041y;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string, null);
        if (i16 == 2 || (baseFinderFeed = infoEx.f429616f) == null || (str = infoEx.f429619i) == null) {
            return;
        }
        LinkedList<w26> style = finderJumpInfo.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((w26) next).getInteger(2) == 31) {
                    break;
                }
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var == null || (ec0Var = (ec0) w26Var.getCustom(40)) == null) {
            return;
        }
        StringBuilder sb7 = new StringBuilder("tryFinishExpand: finish_change=");
        sb7.append(ec0Var.getInteger(3));
        sb7.append(", jumpId=");
        sb7.append(finderJumpInfo.getJump_id());
        sb7.append(", feedId=");
        BaseFinderFeed baseFinderFeed3 = infoEx.f429616f;
        sb7.append(ah0.v.t(baseFinderFeed3 != null ? baseFinderFeed3.getItemId() : 0L));
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
        if (ec0Var.getInteger(3) > 0) {
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
            com.tencent.mm.sdk.platformtools.q3 q3Var = j7Var != null ? j7Var.f360771e : null;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(g2.f360931z);
            }
            J(baseFinderFeed, holder, jumpView, infoEx, str, O(infoEx), true);
            z7 z7Var2 = infoEx.f429606J;
            if (z7Var2 != null) {
                z7Var2.f361406c = 2;
            }
            H(jumpView, M(infoEx), O(infoEx));
            V(holder, jumpView, infoEx, "tryFinishExpand");
            y42.u2 u2Var = this.f12662n;
            y42.b bVar = u2Var instanceof y42.b ? (y42.b) u2Var : null;
            if (bVar == null || infoEx.f429633w != 0 || bVar.f429481n <= 0) {
                return;
            }
            infoEx.f429633w = (int) Math.abs((SystemClock.uptimeMillis() - bVar.f429481n) / 1000);
        }
    }
}
