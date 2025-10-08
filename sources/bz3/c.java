package bz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f18750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f18751e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f18752f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f18753g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f18754h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f18755i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, kotlin.jvm.internal.f0 f0Var, List list, int i16, kotlin.jvm.internal.h0 h0Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f18750d = eVar;
        this.f18751e = f0Var;
        this.f18752f = list;
        this.f18753g = i16;
        this.f18754h = h0Var;
        this.f18755i = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.header.HeaderErrorPostHandle$refreshError$1$2");
        c cVar = new c(this.f18750d, this.f18751e, this.f18752f, this.f18753g, this.f18754h, this.f18755i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.header.HeaderErrorPostHandle$refreshError$1$2");
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.HeaderErrorPostHandle$refreshError$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.HeaderErrorPostHandle$refreshError$1$2");
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.HeaderErrorPostHandle$refreshError$1$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.HeaderErrorPostHandle$refreshError$1$2");
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ce  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.component.header.HeaderErrorPostHandle$refreshError$1$2"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.jvm.internal.f0 r13 = r12.f18751e
            int r13 = r13.f292775d
            java.util.List r2 = r12.f18752f
            int r2 = r2.size()
            java.lang.String r3 = "access$getNotifyView"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ui.improve.component.header.HeaderErrorPostHandle"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            bz3.e r5 = r12.f18750d
            r5.getClass()
            java.lang.String r6 = "getNotifyView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r4)
            java.util.HashMap r7 = r5.f18765c
            java.lang.Integer r8 = java.lang.Integer.valueOf(r13)
            java.lang.Object r8 = r7.get(r8)
            android.view.View r8 = (android.view.View) r8
            android.widget.LinearLayout r9 = r5.f18764b
            if (r8 == 0) goto L50
            android.view.ViewParent r13 = r8.getParent()
            if (r13 == 0) goto L4c
            android.view.ViewParent r13 = r8.getParent()
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.o.e(r13, r2)
            android.view.ViewGroup r13 = (android.view.ViewGroup) r13
            r13.removeView(r8)
        L4c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r4)
            goto L7a
        L50:
            android.content.Context r8 = r5.f18766d
            android.view.LayoutInflater r8 = com.tencent.mm.ui.ad.b(r8)
            r10 = 2131497156(0x7f0c10c4, float:1.8617897E38)
            r11 = 0
            android.view.View r8 = r8.inflate(r10, r9, r11)
            java.lang.String r10 = "null cannot be cast to non-null type android.widget.LinearLayout"
            kotlin.jvm.internal.o.e(r8, r10)
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            bz3.a r10 = new bz3.a
            int r11 = r12.f18753g
            r10.<init>(r5, r2, r11)
            r8.setOnClickListener(r10)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r7.put(r13, r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r4)
        L7a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            kotlin.jvm.internal.h0 r13 = r12.f18754h
            java.lang.Object r13 = r13.f292782d
            r8.setTag(r13)
            r13 = 2131319697(0x7f095b91, float:1.8257968E38)
            android.view.View r13 = r8.findViewById(r13)
            java.lang.String r2 = "null cannot be cast to non-null type android.widget.TextView"
            kotlin.jvm.internal.o.e(r13, r2)
            android.widget.TextView r13 = (android.widget.TextView) r13
            java.lang.Object r2 = r12.f18755i
            boolean r3 = r2 instanceof com.tencent.mm.plugin.sns.storage.SnsInfo
            if (r3 == 0) goto La2
            r2 = 2131777276(0x7f1056fc, float:1.9186048E38)
            r13.setText(r2)
            goto Ld4
        La2:
            boolean r3 = r2 instanceof jx3.l
            if (r3 == 0) goto Ld4
            jx3.l r2 = (jx3.l) r2
            int r2 = r2.f284540f
            r3 = 1
            if (r2 == r3) goto Lce
            r3 = 2
            if (r2 == r3) goto Lc7
            r3 = 7
            if (r2 == r3) goto Lce
            r3 = 8
            if (r2 == r3) goto Lc7
            r3 = 20
            if (r2 == r3) goto Lc0
            r3 = 21
            if (r2 == r3) goto Lc0
            goto Ld4
        Lc0:
            r2 = 2131776881(0x7f105571, float:1.9185247E38)
            r13.setText(r2)
            goto Ld4
        Lc7:
            r2 = 2131777165(0x7f10568d, float:1.9185823E38)
            r13.setText(r2)
            goto Ld4
        Lce:
            r2 = 2131777167(0x7f10568f, float:1.9185827E38)
            r13.setText(r2)
        Ld4:
            java.lang.String r13 = "getLayout"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r4)
            r9.addView(r8)
            oh5.f0 r13 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: bz3.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
