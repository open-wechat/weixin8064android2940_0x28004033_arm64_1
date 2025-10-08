package com.tencent.mm.plugin.profile;

import com.tencent.mm.storage.t6;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f144606d;

    /* renamed from: e, reason: collision with root package name */
    public Object f144607e;

    /* renamed from: f, reason: collision with root package name */
    public Object f144608f;

    /* renamed from: g, reason: collision with root package name */
    public int f144609g;

    /* renamed from: h, reason: collision with root package name */
    public int f144610h;

    /* renamed from: i, reason: collision with root package name */
    public long f144611i;

    /* renamed from: m, reason: collision with root package name */
    public int f144612m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f144613n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ t6 f144614o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f144615p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(String str, t6 t6Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f144613n = str;
        this.f144614o = t6Var;
        this.f144615p = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f144613n, this.f144614o, this.f144615p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x022d  */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0150 -> B:68:0x0219). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01f2 -> B:67:0x01f5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x021d -> B:70:0x022a). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 734
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.f1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
