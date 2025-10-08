package com.tencent.mm.plugin.multitalk.model;

import android.util.ArrayMap;
import com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes13.dex */
public final class k2 {

    /* renamed from: a */
    public c0 f141226a;

    /* renamed from: c */
    public ArrayList f141228c;

    /* renamed from: b */
    public final ArrayMap f141227b = new ArrayMap();

    /* renamed from: d */
    public final Map f141229d = ph5.c1.j(new oh5.l(100, new g2(this)), new oh5.l(101, new i2(this)), new oh5.l(102, new h2(this)), new oh5.l(104, new j2(this)));

    public static final void a(k2 k2Var, String wxUserName) {
        c0 c0Var = k2Var.f141226a;
        if (c0Var != null) {
            a aVar = (a) c0Var;
            kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
            a2 a2VarN = e3.sa().n();
            if (a2VarN != null) {
                a2VarN.j(wxUserName);
            }
            aVar.f141072a.l(wxUserName, 3);
        }
    }

    public static final void b(k2 k2Var, String wxUserName) {
        c0 c0Var = k2Var.f141226a;
        if (c0Var != null) {
            a aVar = (a) c0Var;
            kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
            a2 a2VarN = e3.sa().n();
            if (a2VarN != null) {
                a2VarN.k();
            }
            aVar.f141072a.l(wxUserName, 0);
        }
    }

    public final int c(String wxUserName) {
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        Integer num = (Integer) this.f141227b.get(wxUserName);
        if (num == null) {
            return 100;
        }
        return num.intValue();
    }

    public final void d(String wxUserName) {
        MultitalkFrameView multitalkFrameView;
        c0 c0Var = this.f141226a;
        if (c0Var != null) {
            a aVar = (a) c0Var;
            kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
            a2 a2VarN = e3.sa().n();
            if (a2VarN != null) {
                a2VarN.j(wxUserName);
            }
            j jVar = aVar.f141072a;
            jVar.l(wxUserName, 3);
            k83.j jVar2 = jVar.f141206h;
            if (kotlin.jvm.internal.o.b((jVar2 == null || (multitalkFrameView = jVar2.f287450d) == null) ? null : multitalkFrameView.getF141535m(), wxUserName)) {
                jVar.l(wxUserName, 4);
            }
        }
    }
}
