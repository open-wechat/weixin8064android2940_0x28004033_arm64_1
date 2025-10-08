package qq2;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f339023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f339024e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f339025f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f339026g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderObject f339027h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f339028i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Class f339029m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Bundle f339030n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f339031o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(h0 h0Var, String str, Map map, FinderObject finderObject, Context context, Class cls, Bundle bundle, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f339024e = h0Var;
        this.f339025f = str;
        this.f339026g = map;
        this.f339027h = finderObject;
        this.f339028i = context;
        this.f339029m = cls;
        this.f339030n = bundle;
        this.f339031o = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f339024e, this.f339025f, this.f339026g, this.f339027h, this.f339028i, this.f339029m, this.f339030n, this.f339031o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qq2.b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
