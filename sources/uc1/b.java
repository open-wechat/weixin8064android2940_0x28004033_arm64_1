package uc1;

import com.tencent.mm.plugin.appbrand.ui.privacy.use_record.AppBrandPrivacyUseRecordPage;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class b extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f372015d;

    /* renamed from: e, reason: collision with root package name */
    public Object f372016e;

    /* renamed from: f, reason: collision with root package name */
    public Object f372017f;

    /* renamed from: g, reason: collision with root package name */
    public Object f372018g;

    /* renamed from: h, reason: collision with root package name */
    public Object f372019h;

    /* renamed from: i, reason: collision with root package name */
    public Object f372020i;

    /* renamed from: m, reason: collision with root package name */
    public Object f372021m;

    /* renamed from: n, reason: collision with root package name */
    public Object f372022n;

    /* renamed from: o, reason: collision with root package name */
    public int f372023o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h0 f372024p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ AppBrandPrivacyUseRecordPage f372025q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ rc1.a f372026r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ k f372027s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h0 h0Var, AppBrandPrivacyUseRecordPage appBrandPrivacyUseRecordPage, rc1.a aVar, k kVar, Continuation continuation) {
        super(2, continuation);
        this.f372024p = h0Var;
        this.f372025q = appBrandPrivacyUseRecordPage;
        this.f372026r = aVar;
        this.f372027s = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f372024p, this.f372025q, this.f372026r, this.f372027s, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f3  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uc1.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
