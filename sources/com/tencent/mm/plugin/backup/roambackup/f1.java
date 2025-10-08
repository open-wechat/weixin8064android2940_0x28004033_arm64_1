package com.tencent.mm.plugin.backup.roambackup;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f87172d;

    /* renamed from: e */
    public Object f87173e;

    /* renamed from: f */
    public Object f87174f;

    /* renamed from: g */
    public Object f87175g;

    /* renamed from: h */
    public Object f87176h;

    /* renamed from: i */
    public Object f87177i;

    /* renamed from: m */
    public Object f87178m;

    /* renamed from: n */
    public long f87179n;

    /* renamed from: o */
    public long f87180o;

    /* renamed from: p */
    public int f87181p;

    /* renamed from: q */
    public /* synthetic */ Object f87182q;

    /* renamed from: r */
    public final /* synthetic */ o1 f87183r;

    /* renamed from: s */
    public final /* synthetic */ String f87184s;

    /* renamed from: t */
    public final /* synthetic */ long f87185t;

    /* renamed from: u */
    public final /* synthetic */ long f87186u;

    /* renamed from: v */
    public final /* synthetic */ String f87187v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(o1 o1Var, String str, long j16, long j17, String str2, Continuation continuation) {
        super(2, continuation);
        this.f87183r = o1Var;
        this.f87184s = str;
        this.f87185t = j16;
        this.f87186u = j17;
        this.f87187v = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f1 f1Var = new f1(this.f87183r, this.f87184s, this.f87185t, this.f87186u, this.f87187v, continuation);
        f1Var.f87182q = obj;
        return f1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00ea -> B:61:0x0196). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x018b -> B:60:0x018e). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.backup.roambackup.f1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
