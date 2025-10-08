package dn0;

import android.graphics.SurfaceTexture;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f215017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Float f215018e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f215019f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar, Float f16, di5.l lVar) {
        super(1);
        this.f215017d = jVar;
        this.f215018e = f16;
        this.f215019f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j jVar = this.f215017d;
        jVar.f215046e.post(new c(jVar, (SurfaceTexture) obj, this.f215018e, this.f215019f));
        return f0.f319900a;
    }
}
