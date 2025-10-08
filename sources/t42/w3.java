package t42;

import android.graphics.Color;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.w26;
import wq4.xs0;
import wq4.yg0;

/* loaded from: classes2.dex */
public final class w3 extends b52.h {

    /* renamed from: v, reason: collision with root package name */
    public final String f361340v = "FeedJumperEnhanceBubbleObserver";

    public final int F(xs0 xs0Var) {
        Object objM311constructorimpl;
        String string = xs0Var != null ? oj.C() ? xs0Var.getString(1) : xs0Var.getString(0) : null;
        if (string != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(Integer.valueOf(Color.parseColor(string)));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Integer num = (Integer) (Result.m317isFailureimpl(objM311constructorimpl) ? null : objM311constructorimpl);
            if (num != null) {
                return num.intValue();
            }
        }
        return -1;
    }

    @Override // b52.h, b52.k
    public void c(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.c(holder, jumpView, infoEx, z16, aVar);
    }

    @Override // b52.h, b52.k
    public void d(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.d(holder, jumpView, infoEx, z16, aVar);
    }

    @Override // b52.h
    public String j() {
        return this.f361340v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        String string;
        Object next;
        yg0 yg0Var;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        LinkedList<w26> style = infoEx.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            string = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 32) {
                break;
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var != null && (yg0Var = (yg0) w26Var.getCustom(41)) != null) {
            string = yg0Var.getString(2);
        }
        return !x8.K0(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012f  */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    @Override // b52.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(com.tencent.mm.plugin.finder.model.BaseFinderFeed r21, c75.s0 r22, android.view.View r23, y42.l0 r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.w3.p(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String):void");
    }
}
