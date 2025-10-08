package r84;

import com.tencent.unit_rc.BaseObjectDef;
import do5.n;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f343393d;

    /* renamed from: e */
    public final /* synthetic */ long f343394e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, long j16) {
        super(0);
        this.f343393d = hVar;
        this.f343394e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        BaseObjectDef baseObjectDefM = this.f343393d.m();
        if (baseObjectDefM != null) {
            ((n) baseObjectDefM).c1(this.f343394e);
        }
        return f0.f319900a;
    }
}
