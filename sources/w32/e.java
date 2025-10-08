package w32;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import java.util.Map;
import kotlin.jvm.internal.o;
import mz.m;
import nz.r;
import oh5.l;
import ph5.c1;
import wq4.jp1;
import yc2.s1;

/* loaded from: classes2.dex */
public final class e implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f388792a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f388793b;

    public e(s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f388792a = s0Var;
        this.f388793b = baseFinderFeed;
    }

    @Override // tq1.a
    public final Map b(String str) {
        long j16;
        l[] lVarArr = new l[5];
        Context context = this.f388792a.f20431e;
        o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        boolean z16 = false;
        lVarArr[0] = new l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        ((m) ((r) n0.c(r.class))).getClass();
        lVarArr[1] = new l("finder_context_id", fx1.b.c());
        ((m) ((r) n0.c(r.class))).getClass();
        lVarArr[2] = new l("finder_tab_context_id", fx1.b.d());
        jp1 liveInfo = this.f388793b.getFeedObject().getLiveInfo();
        if (liveInfo != null && liveInfo.getInteger(2) == 1) {
            z16 = true;
        }
        if (z16) {
            s1 s1Var = s1.f434493e;
            j16 = 1;
        } else {
            s1 s1Var2 = s1.f434493e;
            j16 = 2;
        }
        lVarArr[3] = new l("live_enter_status", Long.valueOf(j16));
        lVarArr[4] = new l("share_username", "");
        return c1.j(lVarArr);
    }
}
