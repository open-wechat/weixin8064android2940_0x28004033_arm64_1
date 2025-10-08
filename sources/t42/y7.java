package t42;

import android.os.Looper;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.is;
import wq4.w26;

/* loaded from: classes2.dex */
public final class y7 extends b52.h {

    /* renamed from: v, reason: collision with root package name */
    public final String f361389v = "Finder.CarouselCardObserver";

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f361390w = new com.tencent.mm.sdk.platformtools.q3(Looper.myLooper());

    /* renamed from: x, reason: collision with root package name */
    public boolean f361391x;

    public final void F(View view, y42.l0 l0Var, String str) {
        Object next;
        is isVar;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f361390w;
        q3Var.removeCallbacksAndMessages(null);
        boolean z16 = this.f361391x;
        String str2 = this.f361389v;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "checkLoopCard: cancel loop isFocus=false, source=" + str, null);
            return;
        }
        LinkedList<w26> style = l0Var.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((w26) next).getInteger(2) == 21) {
                    break;
                }
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var == null || (isVar = (is) w26Var.getCustom(29)) == null) {
            return;
        }
        if (isVar.getInteger(5) > 0) {
            q3Var.postDelayed(new n7(view, this, str, isVar, l0Var), isVar.getInteger(5));
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "checkLoopCard: source=" + str + ", carousel_time=" + isVar.getInteger(5), null);
    }

    @Override // b52.h
    public hj2.a i(FinderJumpInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        return info.getBusiness_type() == 2 ? info.getExt_type() == 3 ? hj2.a.f262118h : hj2.a.f262120m : super.i(info);
    }

    @Override // b52.h
    public String j() {
        return this.f361389v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0131  */
    /* JADX WARN: Type inference failed for: r11v7, types: [com.tencent.mm.plugin.finder.feed.component.FinderJumperCarouselCardObserver$onBindView$1$2] */
    @Override // b52.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(com.tencent.mm.plugin.finder.model.BaseFinderFeed r25, c75.s0 r26, android.view.View r27, y42.l0 r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.y7.p(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String):void");
    }

    @Override // b52.h
    public void q(c75.s0 holder, View jumpView, y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
    }

    @Override // b52.h
    public void u(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.u(holder, jumpView, infoEx);
        this.f361391x = true;
        F(jumpView, infoEx, "onJumpViewFocus");
    }

    @Override // b52.h
    public void v(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.v(holder, jumpView, infoEx);
        this.f361391x = false;
        this.f361390w.removeCallbacksAndMessages(null);
    }

    @Override // b52.h
    public void w(View jumpView, y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.w(jumpView, infoEx);
        this.f361391x = false;
        this.f361390w.removeCallbacksAndMessages(null);
    }
}
