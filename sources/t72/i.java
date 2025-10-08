package t72;

import android.content.Context;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.assist.u3;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.d2;
import dz0.pa;
import ph5.c1;
import pp2.k9;
import wq4.al2;
import wq4.jp1;
import yc2.q1;
import yc2.r1;

/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f362013a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static o55.r f362014b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f362015c;

    public static final void a(i iVar, s0 s0Var, q1 q1Var) {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        k9 k9VarWc;
        iVar.getClass();
        Context context = s0Var.f20431e;
        al2 al2VarJ3 = (context == null || (k9VarWc = ((d2) ((pa) n0.c(pa.class))).Wc(context)) == null) ? null : ((jz) k9VarWc).J3();
        Object obj = s0Var.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        u3 u3Var = u3.f97096a;
        oh5.l[] lVarArr = new oh5.l[1];
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        u3Var.d(al2VarJ3, q1Var, c1.h(lVarArr));
    }

    public final void b(s0 s0Var, r1 r1Var) {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        k9 k9VarWc;
        Context context = s0Var.f20431e;
        al2 al2VarJ3 = (context == null || (k9VarWc = ((d2) ((pa) n0.c(pa.class))).Wc(context)) == null) ? null : ((jz) k9VarWc).J3();
        Object obj = s0Var.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        u3 u3Var = u3.f97096a;
        oh5.l[] lVarArr = new oh5.l[1];
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        u3Var.c(al2VarJ3, r1Var, c1.h(lVarArr));
    }
}
