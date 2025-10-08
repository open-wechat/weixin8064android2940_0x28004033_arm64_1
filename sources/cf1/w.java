package cf1;

import android.content.Context;
import android.os.Bundle;
import gf5.jx;
import gf5.kb0;
import gf5.vc0;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f23373d;

    /* renamed from: e, reason: collision with root package name */
    public int f23374e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f23375f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kb0 f23376g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x74.e f23377h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f23378i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ vc0 f23379m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Boolean f23380n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ vj.a f23381o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Bundle f23382p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f23383q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ List f23384r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ jx f23385s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ di5.a f23386t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a0 a0Var, kb0 kb0Var, x74.e eVar, Context context, vc0 vc0Var, Boolean bool, vj.a aVar, Bundle bundle, boolean z16, List list, jx jxVar, di5.a aVar2, Continuation continuation) {
        super(2, continuation);
        this.f23375f = a0Var;
        this.f23376g = kb0Var;
        this.f23377h = eVar;
        this.f23378i = context;
        this.f23379m = vc0Var;
        this.f23380n = bool;
        this.f23381o = aVar;
        this.f23382p = bundle;
        this.f23383q = z16;
        this.f23384r = list;
        this.f23385s = jxVar;
        this.f23386t = aVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f23375f, this.f23376g, this.f23377h, this.f23378i, this.f23379m, this.f23380n, this.f23381o, this.f23382p, this.f23383q, this.f23384r, this.f23385s, this.f23386t, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0199 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dc A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cf1.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
