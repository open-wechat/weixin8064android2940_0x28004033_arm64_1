package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.coroutines.Continuation;
import wq4.al2;
import wq4.u06;

/* loaded from: classes2.dex */
public final class pc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f127368d;

    /* renamed from: e, reason: collision with root package name */
    public Object f127369e;

    /* renamed from: f, reason: collision with root package name */
    public Object f127370f;

    /* renamed from: g, reason: collision with root package name */
    public int f127371g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u06 f127372h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ xc f127373i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f127374m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f127375n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ sb f127376o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ tb f127377p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ al2 f127378q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ FinderObject f127379r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f127380s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ FinderItem f127381t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc(u06 u06Var, xc xcVar, boolean z16, int i16, sb sbVar, tb tbVar, al2 al2Var, FinderObject finderObject, long j16, FinderItem finderItem, Continuation continuation) {
        super(2, continuation);
        this.f127372h = u06Var;
        this.f127373i = xcVar;
        this.f127374m = z16;
        this.f127375n = i16;
        this.f127376o = sbVar;
        this.f127377p = tbVar;
        this.f127378q = al2Var;
        this.f127379r = finderObject;
        this.f127380s = j16;
        this.f127381t = finderItem;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pc(this.f127372h, this.f127373i, this.f127374m, this.f127375n, this.f127376o, this.f127377p, this.f127378q, this.f127379r, this.f127380s, this.f127381t, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((pc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x028e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0293 A[LOOP:1: B:83:0x0260->B:95:0x0293, LOOP_END] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.AbstractList, java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r2v57, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Object, java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v21 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 1484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.pc.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
