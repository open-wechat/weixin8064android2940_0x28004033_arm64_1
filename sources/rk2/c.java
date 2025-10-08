package rk2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import java.util.Map;
import ph5.c1;
import wq4.jp1;
import yc2.s1;

/* loaded from: classes2.dex */
public final class c implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f346754a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f346755b;

    public c(Context context, BaseFinderFeed baseFinderFeed) {
        this.f346754a = context;
        this.f346755b = baseFinderFeed;
    }

    @Override // tq1.a
    public final Map b(String str) {
        long j16;
        oh5.l[] lVarArr = new oh5.l[5];
        Context context = this.f346754a;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        boolean z16 = false;
        lVarArr[0] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lVarArr[1] = new oh5.l("finder_context_id", String.valueOf(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126832o));
        kotlin.jvm.internal.o.g(context, "context");
        z zVar2 = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lVarArr[2] = new oh5.l("finder_tab_context_id", ((jz) zVar2.a((AppCompatActivity) context).a(jz.class)).f126838r);
        jp1 liveInfo = this.f346755b.getFeedObject().getLiveInfo();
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
        lVarArr[3] = new oh5.l("live_enter_status", Long.valueOf(j16));
        lVarArr[4] = new oh5.l("share_username", "");
        return c1.j(lVarArr);
    }
}
