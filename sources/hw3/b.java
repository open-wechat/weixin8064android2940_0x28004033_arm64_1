package hw3;

import com.tencent.mm.modelbase.n1;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f265449d;

    /* renamed from: e */
    public final /* synthetic */ int f265450e;

    /* renamed from: f */
    public final /* synthetic */ n1 f265451f;

    /* renamed from: g */
    public final /* synthetic */ String f265452g;

    /* renamed from: h */
    public final /* synthetic */ c f265453h;

    public b(c cVar, int i16, int i17, n1 n1Var, String str) {
        this.f265453h = cVar;
        this.f265449d = i16;
        this.f265450e = i17;
        this.f265451f = n1Var;
        this.f265452g = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws org.json.JSONException {
        /*
            r15 = this;
            java.lang.String r0 = "run"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneEnd$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "access$100"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneEnd"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            hw3.c r4 = r15.f265453h
            java.lang.ref.WeakReference r5 = r4.f265454d
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            java.lang.String r6 = "HalfScreenAddBrandController"
            r7 = 0
            if (r5 != 0) goto L24
            java.lang.String r2 = "AddContactSceneEnd, controllerRef is null"
            com.tencent.mm.sdk.platformtools.m2.s(r6, r2, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L24:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            java.lang.ref.WeakReference r5 = r4.f265454d
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            java.lang.Object r2 = r5.get()
            r8 = r2
            hw3.f r8 = (hw3.f) r8
            if (r8 != 0) goto L3e
            java.lang.String r2 = "AddContactSceneEnd, controllerRef get is null"
            com.tencent.mm.sdk.platformtools.m2.s(r6, r2, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L3e:
            java.lang.String r2 = "access$200"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r5)
            android.content.Context r9 = r8.f265465c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r5)
            com.tencent.mm.ui.widget.dialog.r3 r2 = hw3.f.a(r8)
            if (r2 == 0) goto L61
            com.tencent.mm.ui.widget.dialog.r3 r2 = hw3.f.a(r8)
            r2.dismiss()
            java.lang.String r2 = "access$302"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r5)
            r8.f265468f = r7
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r5)
        L61:
            int r2 = r15.f265449d
            if (r2 != 0) goto L8b
            int r2 = r15.f265450e
            if (r2 != 0) goto L8b
            com.tencent.mm.modelbase.n1 r2 = r15.f265451f
            int r5 = r2.getType()
            r6 = 30
            if (r5 != r6) goto L7c
            gr.l r2 = (gr.l) r2
            com.tencent.mm.pluginsdk.model.a3 r2 = (com.tencent.mm.pluginsdk.model.a3) r2
            java.lang.String r2 = r2.L()
            goto L8d
        L7c:
            int r5 = r2.getType()
            r6 = 667(0x29b, float:9.35E-43)
            if (r5 != r6) goto L8b
            o60.s r2 = (o60.s) r2
            ox0.o r2 = (ox0.o) r2
            java.lang.String r2 = r2.f322932f
            goto L8d
        L8b:
            java.lang.String r2 = ""
        L8d:
            r14 = r2
            int r10 = r15.f265449d
            int r11 = r15.f265450e
            java.lang.String r12 = r15.f265452g
            java.lang.String r2 = "access$400"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            int r13 = r4.f265455e
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            hw3.f.b(r8, r9, r10, r11, r12, r13, r14)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: hw3.b.run():void");
    }
}
