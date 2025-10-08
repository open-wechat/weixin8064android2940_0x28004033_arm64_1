package t42;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderDescPanelUIC;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.as;
import wq4.dc0;
import wq4.w26;

/* loaded from: classes2.dex */
public class g2 extends d2 {

    /* renamed from: z, reason: collision with root package name */
    public static final Object f360931z = new Object();

    /* renamed from: y, reason: collision with root package name */
    public final String f360932y = "FeedDynamicCardJumperObserver";

    @Override // b52.h, b52.k
    public void d(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        String str;
        Object next;
        dc0 dc0Var;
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
        String str2 = this.f360932y;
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
                    if (((w26) next).getInteger(2) == 7) {
                        break;
                    }
                }
            }
            w26 w26Var = (w26) next;
            if (w26Var != null && (dc0Var = (dc0) w26Var.getCustom(10)) != null) {
                long integer = dc0Var.getInteger(2) * 1000;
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
                    Object obj = f360931z;
                    if (q3Var != null) {
                        q3Var.removeCallbacksAndMessages(obj);
                    }
                    if (q3Var != null) {
                        q3Var.postAtTime(new f2(this, infoEx, baseFinderFeed2, holder, jumpView, str), obj, jUptimeMillis);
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
        return this.f360932y;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        as asVarP = P(infoEx);
        if (!x8.K0(asVarP != null ? asVarP.getString(1) : null)) {
            as asVarL = L(infoEx);
            if (!x8.K0(asVarL != null ? asVarL.getString(1) : null)) {
                return true;
            }
        }
        return false;
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        Object obj = holder.f20435i;
        sf2.j5 j5Var = obj instanceof sf2.j5 ? (sf2.j5) obj : null;
        if (j5Var != null) {
            long itemId = j5Var.getItemId();
            if (infoEx.f429607a.getBusiness_type() == 2) {
                Context context = holder.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) zVar.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
                if (finderDescPanelUIC != null) {
                    finderDescPanelUIC.N3(itemId, 128);
                }
            }
        }
        z7 z7Var = infoEx.f429606J;
        if ((z7Var != null ? z7Var.f361406c : 1) == 2) {
            I(feed, holder, jumpView, infoEx, source, L(infoEx), false);
        } else {
            K(feed, holder, jumpView, infoEx, P(infoEx), source);
        }
    }

    @Override // b52.h
    public void z(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException, Resources.NotFoundException {
        BaseFinderFeed baseFinderFeed;
        String str;
        Object next;
        dc0 dc0Var;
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
        String str2 = this.f360932y;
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
                if (((w26) next).getInteger(2) == 7) {
                    break;
                }
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var == null || (dc0Var = (dc0) w26Var.getCustom(10)) == null) {
            return;
        }
        StringBuilder sb7 = new StringBuilder("tryFinishExpand: finish_change=");
        sb7.append(dc0Var.getInteger(3));
        sb7.append(", jumpId=");
        sb7.append(finderJumpInfo.getJump_id());
        sb7.append(", feedId=");
        BaseFinderFeed baseFinderFeed3 = infoEx.f429616f;
        sb7.append(ah0.v.t(baseFinderFeed3 != null ? baseFinderFeed3.getItemId() : 0L));
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
        if (dc0Var.getInteger(3) > 0) {
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
            com.tencent.mm.sdk.platformtools.q3 q3Var = j7Var != null ? j7Var.f360771e : null;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(f360931z);
            }
            I(baseFinderFeed, holder, jumpView, infoEx, str, L(infoEx), true);
            G(jumpView, P(infoEx), L(infoEx));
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
