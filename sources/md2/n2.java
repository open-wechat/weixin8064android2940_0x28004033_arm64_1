package md2;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qa0.z f304128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f304129e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f304130f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(qa0.z zVar, String str, di5.l lVar) {
        super(0);
        this.f304128d = zVar;
        this.f304129e = str;
        this.f304130f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("onPickImageColorFinished pickColorResult: ");
        qa0.z zVar = this.f304128d;
        sb6.append(zVar);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
        if (zVar != null) {
            qa0.z zVar2 = new qa0.z(zVar.f334042a | (-16777216), zVar.f334043b | (-16777216), zVar.f334044c | (-16777216));
            ((HashMap) k4.f304099h).put(this.f304129e, zVar2);
            this.f304130f.invoke(zVar2);
        }
        return oh5.f0.f319900a;
    }
}
