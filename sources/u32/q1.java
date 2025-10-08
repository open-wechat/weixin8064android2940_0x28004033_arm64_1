package u32;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import wq4.e30;

/* loaded from: classes2.dex */
public final class q1 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ w2 f369444a;

    /* renamed from: b */
    public final /* synthetic */ c75.s0 f369445b;

    /* renamed from: c */
    public final /* synthetic */ long f369446c;

    /* renamed from: d */
    public final /* synthetic */ long f369447d;

    /* renamed from: e */
    public final /* synthetic */ e30 f369448e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f369449f;

    /* renamed from: g */
    public final /* synthetic */ View f369450g;

    /* renamed from: h */
    public final /* synthetic */ View f369451h;

    /* renamed from: i */
    public final /* synthetic */ View f369452i;

    public q1(w2 w2Var, c75.s0 s0Var, long j16, long j17, e30 e30Var, ViewGroup viewGroup, View view, View view2, View view3) {
        this.f369444a = w2Var;
        this.f369445b = s0Var;
        this.f369446c = j16;
        this.f369447d = j17;
        this.f369448e = e30Var;
        this.f369449f = viewGroup;
        this.f369450g = view;
        this.f369451h = view2;
        this.f369452i = view3;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        StringBuilder sb6 = new StringBuilder("imageLoader: result:");
        sb6.append(bitmap != null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", sb6.toString(), null);
        w2 w2Var = this.f369444a;
        c75.s0 s0Var = this.f369445b;
        long j16 = this.f369446c;
        long j17 = this.f369447d;
        e30 e30Var = this.f369448e;
        ViewGroup loadLayout = this.f369449f;
        kotlin.jvm.internal.o.f(loadLayout, "$loadLayout");
        View loadProgress = this.f369450g;
        kotlin.jvm.internal.o.f(loadProgress, "$loadProgress");
        View loadFailIcon = this.f369451h;
        kotlin.jvm.internal.o.f(loadFailIcon, "$loadFailIcon");
        View loadFailText = this.f369452i;
        kotlin.jvm.internal.o.f(loadFailText, "$loadFailText");
        w2.A(w2Var, s0Var, j16, j17, e30Var, loadLayout, loadProgress, loadFailIcon, loadFailText, bitmap != null);
    }
}
