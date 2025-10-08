package xq2;

import com.tencent.mm.plugin.flutter.plugin.LVNativePlugin;
import gf5.u30;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f427040d;

    /* renamed from: e */
    public final /* synthetic */ boolean f427041e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f427042f;

    /* renamed from: g */
    public final /* synthetic */ LVNativePlugin f427043g;

    /* renamed from: h */
    public final /* synthetic */ Map f427044h;

    /* renamed from: i */
    public final /* synthetic */ String f427045i;

    /* renamed from: m */
    public final /* synthetic */ kotlin.jvm.internal.c0 f427046m;

    /* renamed from: n */
    public final /* synthetic */ u30 f427047n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(boolean z16, kotlin.jvm.internal.h0 h0Var, LVNativePlugin lVNativePlugin, Map map, String str, kotlin.jvm.internal.c0 c0Var, u30 u30Var, Continuation continuation) {
        super(2, continuation);
        this.f427041e = z16;
        this.f427042f = h0Var;
        this.f427043g = lVNativePlugin;
        this.f427044h = map;
        this.f427045i = str;
        this.f427046m = c0Var;
        this.f427047n = u30Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f427041e, this.f427042f, this.f427043g, this.f427044h, this.f427045i, this.f427046m, this.f427047n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0089  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq2.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
