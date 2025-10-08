package com.tencent.mm.plugin.scanner.view;

/* loaded from: classes13.dex */
public class e extends xc5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanCardRectView f150559a;

    public e(ScanCardRectView scanCardRectView) {
        this.f150559a = scanCardRectView;
    }

    @Override // xc5.e
    public void a() {
        this.f150559a.i(new f(this));
        if (((xc5.c) this.f150559a.f201916e).f422472b) {
            tn.n.f365950a.f(this.f150559a.getContext());
            return;
        }
        tn.n nVar = tn.n.f365950a;
        nVar.a(this.f150559a.getContext(), xc5.c.class);
        nVar.g(3, true, new di5.a() { // from class: com.tencent.mm.plugin.scanner.view.e$$a
            /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
            @Override // di5.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke() {
                /*
                    r2 = this;
                    com.tencent.mm.plugin.scanner.view.e r0 = r2.f150560d
                    com.tencent.mm.plugin.scanner.view.ScanCardRectView r1 = r0.f150559a
                    android.content.Context r1 = r1.getContext()
                    boolean r1 = r1 instanceof android.app.Activity
                    if (r1 == 0) goto L29
                    com.tencent.mm.plugin.scanner.view.ScanCardRectView r1 = r0.f150559a
                    android.content.Context r1 = r1.getContext()
                    android.app.Activity r1 = (android.app.Activity) r1
                    boolean r1 = r1.isFinishing()
                    if (r1 != 0) goto L29
                    com.tencent.mm.plugin.scanner.view.ScanCardRectView r0 = r0.f150559a
                    int r1 = com.tencent.mm.plugin.scanner.view.ScanCardRectView.f150519z
                    xc5.e0 r0 = r0.f201916e
                    xc5.c r0 = (xc5.c) r0
                    boolean r0 = r0.f422472b
                    if (r0 == 0) goto L27
                    goto L29
                L27:
                    r0 = 0
                    goto L2a
                L29:
                    r0 = 1
                L2a:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.view.e$$a.invoke():java.lang.Object");
            }
        }, new di5.p() { // from class: com.tencent.mm.plugin.scanner.view.e$$b
            @Override // di5.p
            public final Object invoke(Object obj, Object obj2) {
                e eVar = this.f150561d;
                eVar.getClass();
                eVar.f150559a.g(new g(eVar, (Integer) obj, (di5.l) obj2));
                return null;
            }
        });
    }
}
