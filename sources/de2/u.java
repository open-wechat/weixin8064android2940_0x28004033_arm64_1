package de2;

import kotlin.coroutines.Continuation;
import wq4.ev0;

/* loaded from: classes3.dex */
public final class u implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f210529e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f210530f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f210531g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f210532h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ev0 f210533i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f210534m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f210535n;

    public u(k4 k4Var, boolean z16, int i16, boolean z17, String str, ev0 ev0Var, int i17, String str2) {
        this.f210528d = k4Var;
        this.f210529e = z16;
        this.f210530f = i16;
        this.f210531g = z17;
        this.f210532h = str;
        this.f210533i = ev0Var;
        this.f210534m = i17;
        this.f210535n = str2;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f210528d.f210430f, "isReadyPluginCountDownOk collect: " + zBooleanValue, null);
        if (zBooleanValue) {
            ah0.v.V(new t(this.f210528d, this.f210529e, this.f210530f, this.f210531g, this.f210532h, this.f210533i, this.f210534m, this.f210535n));
        }
        return oh5.f0.f319900a;
    }
}
