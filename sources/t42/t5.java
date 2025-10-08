package t42;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.qa;
import java.util.LinkedList;
import pp2.i9;
import wq4.ef2;
import wq4.w26;
import wq4.zc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class t5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y42.l0 f361255d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f361256e;

    /* renamed from: f */
    public final /* synthetic */ w26 f361257f;

    /* renamed from: g */
    public final /* synthetic */ View f361258g;

    /* renamed from: h */
    public final /* synthetic */ v5 f361259h;

    /* renamed from: i */
    public final /* synthetic */ c75.s0 f361260i;

    /* renamed from: m */
    public final /* synthetic */ w26 f361261m;

    /* renamed from: n */
    public final /* synthetic */ String f361262n;

    public t5(y42.l0 l0Var, BaseFinderFeed baseFinderFeed, w26 w26Var, View view, v5 v5Var, c75.s0 s0Var, w26 w26Var2, String str) {
        this.f361255d = l0Var;
        this.f361256e = baseFinderFeed;
        this.f361257f = w26Var;
        this.f361258g = view;
        this.f361259h = v5Var;
        this.f361260i = s0Var;
        this.f361261m = w26Var2;
        this.f361262n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zd2 object_extend;
        zc2 zc2Var;
        LinkedList linkedList = new LinkedList();
        ef2 ef2Var = new ef2();
        BaseFinderFeed baseFinderFeed = this.f361256e;
        ef2Var.set(0, Long.valueOf(baseFinderFeed.getFeedObject().getId()));
        ef2Var.set(1, baseFinderFeed.getFeedObject().getObjectNonceId());
        ef2Var.set(2, Integer.valueOf(baseFinderFeed.getFeedObject().getFeedObject().getAdFlag()));
        ef2Var.set(3, baseFinderFeed.getFeedObject().getFeedObject().getCookie());
        linkedList.add(ef2Var);
        y42.l0 l0Var = this.f361255d;
        y42.k0 k0Var = l0Var.f429618h;
        y42.p pVar = k0Var instanceof y42.p ? (y42.p) k0Var : null;
        String string = pVar != null ? pVar.f429666h : null;
        if ((string == null || string.length() == 0) && ((object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend()) == null || (zc2Var = (zc2) object_extend.getCustom(4)) == null || (string = zc2Var.getString(2)) == null)) {
            string = "";
        }
        String str = string;
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        int integer = this.f361257f.getInteger(36);
        View view = this.f361258g;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        int i16 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m;
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        String strE = np2.c.e(context2);
        i9 i9Var = (i9) bv4.n0.c(i9.class);
        Context context3 = view.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        qp2.j jVarWd = qa.wd(qaVar, linkedList, integer, 0, i16, strE, str, null, null, 0, null, null, null, null, ((dz0.a8) i9Var).aa(context3), null, 24516, null);
        l0Var.f429609b = SystemClock.elapsedRealtime();
        ma5.g gVarS = jVarWd.j().s(new s5(this.f361255d, this.f361259h, this.f361260i, this.f361258g, this.f361261m, this.f361256e, this.f361262n));
        Object obj = this.f361260i.f20431e;
        c65.b bVar = obj instanceof c65.b ? (c65.b) obj : null;
        if (bVar != null) {
            gVarS.m(bVar);
        }
    }
}
