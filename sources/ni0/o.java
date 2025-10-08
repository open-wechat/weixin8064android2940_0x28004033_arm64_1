package ni0;

import android.os.Bundle;
import oh5.f0;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f311565d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f311566e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar, Bundle bundle) {
        super(0);
        this.f311565d = sVar;
        this.f311566e = bundle;
    }

    @Override // di5.a
    public Object invoke() {
        sh0.i iVar = this.f311565d.A;
        if (iVar != null) {
            iVar.callback(16, this.f311566e);
        }
        return f0.f319900a;
    }
}
