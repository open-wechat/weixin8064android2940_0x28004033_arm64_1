package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class ei extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f187332d;

    /* renamed from: e, reason: collision with root package name */
    public int f187333e;

    /* renamed from: f, reason: collision with root package name */
    public int f187334f;

    /* renamed from: g, reason: collision with root package name */
    public Object f187335g;

    /* renamed from: h, reason: collision with root package name */
    public Object f187336h;

    /* renamed from: i, reason: collision with root package name */
    public Object f187337i;

    /* renamed from: m, reason: collision with root package name */
    public Object f187338m;

    /* renamed from: n, reason: collision with root package name */
    public long f187339n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f187340o;

    /* renamed from: p, reason: collision with root package name */
    public int f187341p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ ArrayList f187342q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ ji f187343r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f187344s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f187345t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei(ArrayList arrayList, ji jiVar, long j16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f187342q = arrayList;
        this.f187343r = jiVar;
        this.f187344s = j16;
        this.f187345t = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ei(this.f187342q, this.f187343r, this.f187344s, this.f187345t, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ei) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:36|37|114|38) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:(1:118)|26|27|120|28|(1:30)(4:31|112|32|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01e9, code lost:
    
        r9.o0(r8, r11, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01e3, code lost:
    
        r4.o0(r8, r11, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01e5, code lost:
    
        r4.o0(r8, r11, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x015f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0168, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x016b, code lost:
    
        r15 = r6;
        r6 = r14;
        r14 = r4;
        r4 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x019f, code lost:
    
        r15 = r6;
        r6 = r14;
        r14 = r4;
        r4 = r9;
        r9 = r8;
     */
    /* JADX WARN: Path cross not found for [B:110:0x0101, B:44:0x011b], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:44:0x011b, B:110:0x0101], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:76:0x0180, B:80:0x018a], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:80:0x018a, B:76:0x0180], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:92:0x01c7, B:96:0x01d1], limit reached: 122 */
    /* JADX WARN: Path cross not found for [B:96:0x01d1, B:92:0x01c7], limit reached: 122 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0121 A[Catch: v3 -> 0x0110, j -> 0x015f, TryCatch #10 {j -> 0x015f, v3 -> 0x0110, blocks: (B:38:0x0108, B:45:0x011d, B:47:0x0121, B:49:0x012b, B:51:0x0133, B:55:0x013a, B:56:0x013f, B:58:0x014a, B:59:0x014d, B:61:0x0151, B:63:0x0155), top: B:114:0x0108 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f A[Catch: v3 -> 0x0110, j -> 0x015f, TryCatch #10 {j -> 0x015f, v3 -> 0x0110, blocks: (B:38:0x0108, B:45:0x011d, B:47:0x0121, B:49:0x012b, B:51:0x0133, B:55:0x013a, B:56:0x013f, B:58:0x014a, B:59:0x014d, B:61:0x0151, B:63:0x0155), top: B:114:0x0108 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01dc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b5 -> B:105:0x01e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00f6 -> B:112:0x00fb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0182 -> B:104:0x01e5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0188 -> B:104:0x01e5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x01c9 -> B:103:0x01e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x01cf -> B:103:0x01e3). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.ei.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
