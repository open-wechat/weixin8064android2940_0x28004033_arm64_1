package u32;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.autogen.mmdata.rpt.FinderCommentResourceLoadingStruct;
import wq4.e30;

/* loaded from: classes13.dex */
public final class r1 implements oj0.a {

    /* renamed from: a */
    public final /* synthetic */ w2 f369459a;

    /* renamed from: b */
    public final /* synthetic */ c75.s0 f369460b;

    /* renamed from: c */
    public final /* synthetic */ long f369461c;

    /* renamed from: d */
    public final /* synthetic */ long f369462d;

    /* renamed from: e */
    public final /* synthetic */ e30 f369463e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f369464f;

    /* renamed from: g */
    public final /* synthetic */ View f369465g;

    /* renamed from: h */
    public final /* synthetic */ View f369466h;

    /* renamed from: i */
    public final /* synthetic */ View f369467i;

    /* renamed from: j */
    public final /* synthetic */ long f369468j;

    /* renamed from: k */
    public final /* synthetic */ kotlin.jvm.internal.h0 f369469k;

    /* renamed from: l */
    public final /* synthetic */ String f369470l;

    /* renamed from: m */
    public final /* synthetic */ kotlin.jvm.internal.g0 f369471m;

    public r1(w2 w2Var, c75.s0 s0Var, long j16, long j17, e30 e30Var, ViewGroup viewGroup, View view, View view2, View view3, long j18, kotlin.jvm.internal.h0 h0Var, String str, kotlin.jvm.internal.g0 g0Var) {
        this.f369459a = w2Var;
        this.f369460b = s0Var;
        this.f369461c = j16;
        this.f369462d = j17;
        this.f369463e = e30Var;
        this.f369464f = viewGroup;
        this.f369465g = view;
        this.f369466h = view2;
        this.f369467i = view3;
        this.f369468j = j18;
        this.f369469k = h0Var;
        this.f369470l = str;
        this.f369471m = g0Var;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "imageLoader: download:" + z16, null);
        FinderCommentResourceLoadingStruct finderCommentResourceLoadingStruct = new FinderCommentResourceLoadingStruct();
        finderCommentResourceLoadingStruct.q(ah0.v.t(this.f369462d));
        finderCommentResourceLoadingStruct.p(ah0.v.t(this.f369461c));
        finderCommentResourceLoadingStruct.f53840f = 2L;
        finderCommentResourceLoadingStruct.f53841g = !z16 ? 1L : 0L;
        finderCommentResourceLoadingStruct.f53842h = System.currentTimeMillis() - this.f369468j;
        finderCommentResourceLoadingStruct.f53843i = finderCommentResourceLoadingStruct.b("Url", (String) this.f369469k.f292782d, true);
        finderCommentResourceLoadingStruct.f53846l = finderCommentResourceLoadingStruct.b("Token", this.f369470l, true);
        finderCommentResourceLoadingStruct.f53844j = this.f369471m.f292780d;
        finderCommentResourceLoadingStruct.k();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(2091L, z16 ? 2L : 3L, 1L, false);
        w2 w2Var = this.f369459a;
        c75.s0 s0Var = this.f369460b;
        long j16 = this.f369461c;
        long j17 = this.f369462d;
        e30 e30Var = this.f369463e;
        ViewGroup loadLayout = this.f369464f;
        kotlin.jvm.internal.o.f(loadLayout, "$loadLayout");
        View loadProgress = this.f369465g;
        kotlin.jvm.internal.o.f(loadProgress, "$loadProgress");
        View loadFailIcon = this.f369466h;
        kotlin.jvm.internal.o.f(loadFailIcon, "$loadFailIcon");
        View loadFailText = this.f369467i;
        kotlin.jvm.internal.o.f(loadFailText, "$loadFailText");
        w2.A(w2Var, s0Var, j16, j17, e30Var, loadLayout, loadProgress, loadFailIcon, loadFailText, z16);
    }
}
