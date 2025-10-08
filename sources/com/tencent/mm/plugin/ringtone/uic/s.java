package com.tencent.mm.plugin.ringtone.uic;

import android.content.Intent;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f149139d;

    /* renamed from: e, reason: collision with root package name */
    public Object f149140e;

    /* renamed from: f, reason: collision with root package name */
    public Object f149141f;

    /* renamed from: g, reason: collision with root package name */
    public Object f149142g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f149143h;

    /* renamed from: i, reason: collision with root package name */
    public int f149144i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ yq4.l0 f149145m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ v f149146n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ cm3.i f149147o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r3 f149148p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Intent f149149q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(yq4.l0 l0Var, v vVar, cm3.i iVar, r3 r3Var, Intent intent, Continuation continuation) {
        super(2, continuation);
        this.f149145m = l0Var;
        this.f149146n = vVar;
        this.f149147o = iVar;
        this.f149148p = r3Var;
        this.f149149q = intent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f149145m, this.f149146n, this.f149147o, this.f149148p, this.f149149q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0165  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ringtone.uic.s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
