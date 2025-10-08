package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FollowUserEvent;
import java.util.Iterator;
import wq4.zo1;

/* loaded from: classes3.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FollowUserEvent f113492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f113493e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(FollowUserEvent followUserEvent, f2 f2Var) {
        super(0);
        this.f113492d = followUserEvent;
        this.f113493e = f2Var;
    }

    @Override // di5.a
    public Object invoke() {
        FollowUserEvent followUserEvent = this.f113492d;
        String str = followUserEvent.f51691g.f214635a;
        f2 f2Var = this.f113493e;
        zo1 zo1Var = f2Var.f111744d;
        boolean zB = kotlin.jvm.internal.o.b(str, zo1Var != null ? zo1Var.getString(0) : null);
        dl.yd ydVar = followUserEvent.f51691g;
        if (zB) {
            int i16 = ydVar.f214636b;
            boolean z16 = i16 == 4 || i16 == 1;
            View view = f2Var.f111748h;
            if (z16) {
                zo1 zo1Var2 = f2Var.f111744d;
                if (zo1Var2 != null && zo1Var2.getBoolean(4)) {
                    z = true;
                }
                if (!z) {
                    zo1 zo1Var3 = f2Var.f111744d;
                    if (zo1Var3 != null) {
                        zo1Var3.set(4, Boolean.TRUE);
                    }
                    f2Var.a(view != null ? view.findViewById(R.id.i_f) : null, f2Var.f111744d);
                }
            } else {
                if (i16 == 5 || i16 == 2) {
                    zo1 zo1Var4 = f2Var.f111744d;
                    if (zo1Var4 != null && !zo1Var4.getBoolean(4)) {
                        z = true;
                    }
                    if (!z) {
                        zo1 zo1Var5 = f2Var.f111744d;
                        if (zo1Var5 != null) {
                            zo1Var5.set(4, Boolean.FALSE);
                        }
                        f2Var.a(view != null ? view.findViewById(R.id.i_f) : null, f2Var.f111744d);
                    }
                }
            }
        } else {
            s1 s1Var = f2Var.f111746f;
            Iterator it = s1Var.f113096d.iterator();
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i17 = -1;
                    break;
                }
                if (kotlin.jvm.internal.o.b(((zo1) it.next()).getString(0), ydVar.f214635a)) {
                    break;
                }
                i17++;
            }
            if (i17 != -1) {
                int i18 = ydVar.f214636b;
                if (!(i18 == 4 || i18 == 1)) {
                    if ((i18 == 5 || i18 == 2) && ((zo1) s1Var.f113096d.get(i17)).getBoolean(4)) {
                        ((zo1) s1Var.f113096d.get(i17)).set(4, Boolean.FALSE);
                        s1Var.notifyItemChanged(i17);
                    }
                } else if (!((zo1) s1Var.f113096d.get(i17)).getBoolean(4)) {
                    ((zo1) s1Var.f113096d.get(i17)).set(4, Boolean.TRUE);
                    s1Var.notifyItemChanged(i17);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
