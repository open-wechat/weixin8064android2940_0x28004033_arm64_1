package t42;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderDescPanelUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.fc0;
import wq4.pt4;
import wq4.w26;
import x52.nl;

/* loaded from: classes2.dex */
public final class i2 extends v5 {
    public static final Object C = new Object();
    public final String B = "FeedDynamicCarouseCardJumperObserver";

    @Override // b52.h, b52.k
    public void d(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        String str;
        Object next;
        fc0 fc0Var;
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
        String str2 = this.B;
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
                    if (((w26) next).getInteger(2) == 24) {
                        break;
                    }
                }
            }
            w26 w26Var = (w26) next;
            if (w26Var != null && (fc0Var = (fc0) w26Var.getCustom(32)) != null) {
                long integer = fc0Var.getInteger(2) * 1000;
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
                    Object obj = C;
                    if (q3Var != null) {
                        q3Var.removeCallbacksAndMessages(obj);
                    }
                    if (q3Var != null) {
                        q3Var.postAtTime(new h2(this, baseFinderFeed2, holder, jumpView, infoEx, str), obj, jUptimeMillis);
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
        return this.B;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        pt4 pt4VarO = O(infoEx);
        if (!x8.K0(pt4VarO != null ? pt4VarO.getString(1) : null)) {
            pt4 pt4VarL = L(infoEx);
            if (!x8.K0(pt4VarL != null ? pt4VarL.getString(1) : null)) {
                return true;
            }
        }
        return false;
    }

    @Override // t42.v5, b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        Object obj = holder.f20435i;
        sf2.j5 j5Var = obj instanceof sf2.j5 ? (sf2.j5) obj : null;
        Context context = holder.f20431e;
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        if (j5Var != null) {
            long itemId = j5Var.getItemId();
            if (finderJumpInfo.getBusiness_type() == 2) {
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
        StringBuilder sb6 = new StringBuilder("nativeType: ");
        NativeInfo native_info = finderJumpInfo.getNative_info();
        sb6.append(native_info != null ? Integer.valueOf(native_info.getNative_type()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.B, sb6.toString(), null);
        NativeInfo native_info2 = finderJumpInfo.getNative_info();
        boolean z16 = false;
        if (native_info2 != null && native_info2.getNative_type() == 14) {
            z16 = true;
        }
        if (z16) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            sf2.m2.f355463f.a().g(this.f12657f, ((jz) zVar2.a((AppCompatActivity) context).a(jz.class)).f126830m, sf2.f2.f355347i);
        }
        z7 z7Var = infoEx.f429606J;
        if ((z7Var != null ? z7Var.f361406c : 1) == 2) {
            H(feed, holder, jumpView, infoEx, source, L(infoEx), false);
        } else {
            I(feed, holder, jumpView, infoEx, O(infoEx), source);
        }
    }

    @Override // b52.h
    public void t(boolean z16, c75.s0 holder, View jumpView, y42.l0 infoEx) {
        BaseFinderFeed baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.t(z16, holder, jumpView, infoEx);
        if (z16) {
            if (((Number) nl.f420402a.e().p()).intValue() == 1) {
                NativeInfo native_info = infoEx.f429607a.getNative_info();
                if (!(native_info != null && native_info.getNative_type() == 14) || (baseFinderFeed = infoEx.f429616f) == null) {
                    return;
                }
                sf2.i2 i2Var = sf2.m2.f355463f;
                sf2.m2 m2VarA = i2Var.a();
                sf2.m2 m2VarA2 = i2Var.a();
                long id6 = baseFinderFeed.getFeedObject().getId();
                Context context = holder.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                m2VarA.h(0, m2VarA2.c(id6, ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m), null, null, jumpView);
            }
        }
    }

    @Override // b52.h
    public void z(c75.s0 holder, View jumpView, y42.l0 infoEx) {
        BaseFinderFeed baseFinderFeed;
        String str;
        Object next;
        fc0 fc0Var;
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
        String str2 = this.B;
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
                if (((w26) next).getInteger(2) == 24) {
                    break;
                }
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var == null || (fc0Var = (fc0) w26Var.getCustom(32)) == null) {
            return;
        }
        StringBuilder sb7 = new StringBuilder("tryFinishExpand: finish_change=");
        sb7.append(fc0Var.getInteger(3));
        sb7.append(", jumpId=");
        sb7.append(finderJumpInfo.getJump_id());
        sb7.append(", feedId=");
        BaseFinderFeed baseFinderFeed3 = infoEx.f429616f;
        sb7.append(ah0.v.t(baseFinderFeed3 != null ? baseFinderFeed3.getItemId() : 0L));
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
        if (fc0Var.getInteger(3) > 0) {
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
            com.tencent.mm.sdk.platformtools.q3 q3Var = j7Var != null ? j7Var.f360771e : null;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(C);
            }
            H(baseFinderFeed, holder, jumpView, infoEx, str, L(infoEx), true);
            F(jumpView, O(infoEx), L(infoEx));
            X(holder, jumpView, "tryFinishExpand");
            y42.u2 u2Var = this.f12662n;
            y42.b bVar = u2Var instanceof y42.b ? (y42.b) u2Var : null;
            if (bVar == null || infoEx.f429633w != 0 || bVar.f429481n <= 0) {
                return;
            }
            infoEx.f429633w = (int) Math.abs((SystemClock.uptimeMillis() - bVar.f429481n) / 1000);
        }
    }
}
