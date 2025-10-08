package rv3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f350174d;

    /* renamed from: e, reason: collision with root package name */
    public int f350175e;

    /* renamed from: f, reason: collision with root package name */
    public int f350176f;

    /* renamed from: g, reason: collision with root package name */
    public int f350177g;

    /* renamed from: h, reason: collision with root package name */
    public int f350178h;

    /* renamed from: i, reason: collision with root package name */
    public int f350179i;

    /* renamed from: m, reason: collision with root package name */
    public Object f350180m;

    /* renamed from: n, reason: collision with root package name */
    public Object f350181n;

    /* renamed from: o, reason: collision with root package name */
    public Object f350182o;

    /* renamed from: p, reason: collision with root package name */
    public int f350183p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Context f350184q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ f0 f350185r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f350186s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, f0 f0Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f350184q = context;
        this.f350185r = f0Var;
        this.f350186s = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1$1");
        p pVar = new p(this.f350184q, this.f350185r, this.f350186s, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1$1");
        return pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1$1");
        Object objInvokeSuspend = ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Path cross not found for [B:50:0x01dc, B:22:0x0101], limit reached: 61 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f4  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rv3.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
