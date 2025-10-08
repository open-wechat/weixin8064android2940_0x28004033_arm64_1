package y42;

import android.content.Context;

/* loaded from: classes4.dex */
public final class s1 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f429698a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f429699b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0 f429700c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f429701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f429702e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f429703f;

    public s1(kotlin.jvm.internal.c0 c0Var, Context context, l0 l0Var, c75.s0 s0Var, boolean z16, String str) {
        this.f429698a = c0Var;
        this.f429699b = context;
        this.f429700c = l0Var;
        this.f429701d = s0Var;
        this.f429702e = z16;
        this.f429703f = str;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "jumpLiteApp fail", null);
        ah0.v.V(new r1(this.f429698a, this.f429699b, this.f429700c, this.f429701d, this.f429702e, this.f429703f));
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "jumpLiteApp success", null);
    }
}
