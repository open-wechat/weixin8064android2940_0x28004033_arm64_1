package t42;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.w26;

/* loaded from: classes2.dex */
public final class v3 extends b52.h {

    /* renamed from: v, reason: collision with root package name */
    public final String f361311v = "Finder.FeedAdCommonJumperObserver";

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(boolean r24, android.view.View r25) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.v3.F(boolean, android.view.View):void");
    }

    @Override // b52.h
    public String j() {
        return this.f361311v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        Object next;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        LinkedList<w26> style = infoEx.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 2) {
                break;
            }
        }
        String strO = y42.t2.f429717a.o((w26) next);
        kotlin.jvm.internal.o.f(com.tencent.mm.sdk.platformtools.a3.f181960a, "getContext(...)");
        return !x8.K0(k(strO, r0.p(r3, r6)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02a3  */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60, types: [java.lang.Object] */
    @Override // b52.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(com.tencent.mm.plugin.finder.model.BaseFinderFeed r28, c75.s0 r29, android.view.View r30, y42.l0 r31, java.lang.String r32) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.v3.p(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String):void");
    }

    @Override // b52.h
    public void x(c75.s0 holder, View jumpView, y42.l0 infoEx, g42.f event) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(event, "event");
        super.x(holder, jumpView, infoEx, event);
        int i16 = event.f236016d;
        if (i16 == 1) {
            F(true, jumpView);
        } else {
            if (i16 != 11) {
                return;
            }
            F(false, jumpView);
        }
    }
}
