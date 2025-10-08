package u70;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.storage.i8;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f370669e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f370670f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f370671g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f370672h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f370673i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f370674m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, i8 i8Var, Intent intent, String str, String str2, Context context2, Continuation continuation) {
        super(2, continuation);
        this.f370669e = context;
        this.f370670f = i8Var;
        this.f370671g = intent;
        this.f370672h = str;
        this.f370673i = str2;
        this.f370674m = context2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f370669e, this.f370670f, this.f370671g, this.f370672h, this.f370673i, this.f370674m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f370668d
            android.content.Intent r2 = r5.f370671g
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3e
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = 0
            java.lang.String r1 = "MicroMsg.HandleRecommendRemarkSendTipClickListener"
            java.lang.String r4 = "onClickImp() called launch have img"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r6)
            java.lang.Class<qr.u0> r6 = qr.u0.class
            bv4.m r6 = bv4.n0.c(r6)
            qr.u0 r6 = (qr.u0) r6
            java.lang.String r1 = "$ctx"
            android.content.Context r4 = r5.f370669e
            kotlin.jvm.internal.o.f(r4, r1)
            r5.f370668d = r3
            pz4.g r6 = (pz4.g) r6
            com.tencent.mm.storage.i8 r1 = r5.f370670f
            java.lang.Object r6 = r6.da(r4, r1, r2, r5)
            if (r6 != r0) goto L3e
            return r0
        L3e:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L98
            r6 = 0
            java.lang.String r0 = r5.f370672h
            if (r0 == 0) goto L54
            boolean r0 = wk5.n0.K(r0)
            if (r0 == 0) goto L52
            goto L54
        L52:
            r0 = r6
            goto L55
        L54:
            r0 = r3
        L55:
            android.content.Context r1 = r5.f370674m
            if (r0 == 0) goto L67
            java.lang.String r0 = r5.f370673i
            if (r0 == 0) goto L65
            boolean r0 = wk5.n0.K(r0)
            if (r0 == 0) goto L64
            goto L65
        L64:
            r3 = r6
        L65:
            if (r3 != 0) goto L86
        L67:
            java.lang.Class<vr.v1> r0 = vr.v1.class
            bv4.m r0 = bv4.n0.c(r0)
            vr.v1 r0 = (vr.v1) r0
            ur.d r0 = (ur.d) r0
            com.tencent.mm.app.p7 r0 = r0.f375172d
            r0.j(r2, r1)
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L86
            r0 = r1
            android.app.Activity r0 = (android.app.Activity) r0
            r2 = 2130772152(0x7f0100b8, float:1.7147414E38)
            r3 = 2130771992(0x7f010018, float:1.714709E38)
            r0.overridePendingTransition(r2, r3)
        L86:
            int r0 = com.tencent.mm.ui.widget.dialog.c4.f198366n
            com.tencent.mm.ui.widget.dialog.b4 r0 = new com.tencent.mm.ui.widget.dialog.b4
            r0.<init>(r1)
            r1 = 2131773952(0x7f104a00, float:1.9179306E38)
            r0.d(r1)
            r0.f198356f = r6
            r0.c()
        L98:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: u70.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
