package bw;

import android.content.Context;
import android.os.Bundle;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f18488d;

    /* renamed from: e */
    public long f18489e;

    /* renamed from: f */
    public int f18490f;

    /* renamed from: g */
    public final /* synthetic */ String f18491g;

    /* renamed from: h */
    public final /* synthetic */ String f18492h;

    /* renamed from: i */
    public final /* synthetic */ k1 f18493i;

    /* renamed from: m */
    public final /* synthetic */ d0 f18494m;

    /* renamed from: n */
    public final /* synthetic */ Context f18495n;

    /* renamed from: o */
    public final /* synthetic */ Bundle f18496o;

    /* renamed from: p */
    public final /* synthetic */ boolean f18497p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, String str2, k1 k1Var, d0 d0Var, Context context, Bundle bundle, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f18491g = str;
        this.f18492h = str2;
        this.f18493i = k1Var;
        this.f18494m = d0Var;
        this.f18495n = context;
        this.f18496o = bundle;
        this.f18497p = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f18491g, this.f18492h, this.f18493i, this.f18494m, this.f18495n, this.f18496o, this.f18497p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0235  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bw.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
