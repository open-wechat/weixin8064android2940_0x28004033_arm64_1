package md2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.qa;
import pp2.k9;
import wq4.jp1;

/* loaded from: classes.dex */
public final class s1 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f304184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304186f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f304187g;

    public s1(BaseFinderFeed baseFinderFeed, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, Context context) {
        this.f304184d = baseFinderFeed;
        this.f304185e = h0Var;
        this.f304186f = h0Var2;
        this.f304187g = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var;
        k4 k4Var = k4.f304092a;
        BaseFinderFeed baseFinderFeed = this.f304184d;
        jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
        if (!k4Var.p(liveInfo != null ? liveInfo.getInteger(55) : 0) || (i1Var = (com.tencent.mm.ui.widget.dialog.i1) this.f304185e.f292782d) == null) {
            return;
        }
        Context context = this.f304187g;
        qo4.w1 w1Var = (qo4.w1) this.f304186f.f292782d;
        kotlin.jvm.internal.o.d(g4Var);
        ((com.tencent.mm.pluginsdk.forward.m) w1Var).da(context, g4Var, i1Var, 2, r1.f304175d);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        yc2.r1 r1Var = yc2.r1.f434449q;
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((f12.a1) qaVar).lb(r1Var, baseFinderFeed, ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3());
    }
}
