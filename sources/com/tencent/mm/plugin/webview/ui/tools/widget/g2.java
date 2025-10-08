package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public class g2 extends com.tencent.xweb.z {

    /* renamed from: a, reason: collision with root package name */
    public boolean f177062a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.xweb.z f177063b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o2 f177064c;

    public g2(o2 o2Var, com.tencent.xweb.z zVar) {
        this.f177064c = o2Var;
        this.f177063b = zVar;
        o2Var.f177311d.add(this);
        this.f177062a = false;
    }

    @Override // com.tencent.xweb.z
    public void a() {
        if (!this.f177062a) {
            this.f177063b.a();
            this.f177062a = true;
        }
        this.f177064c.f177311d.remove(this);
    }

    @Override // com.tencent.xweb.z
    public void b() {
        if (!this.f177062a) {
            this.f177063b.b();
            this.f177062a = true;
        }
        this.f177064c.f177311d.remove(this);
    }
}
