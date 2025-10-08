package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.widget.TextView;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class i2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f114802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f114803e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114804f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ vg2.b f114805g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f114806h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(q2 q2Var, c75.s0 s0Var, vg2.b bVar, TextView textView, Continuation continuation) {
        super(2, continuation);
        this.f114803e = q2Var;
        this.f114804f = s0Var;
        this.f114805g = bVar;
        this.f114806h = textView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i2(this.f114803e, this.f114804f, this.f114805g, this.f114806h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0117  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0297 -> B:75:0x029a). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.i2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
