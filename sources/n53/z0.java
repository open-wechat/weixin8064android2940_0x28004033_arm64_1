package n53;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f309026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.a f309027e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Activity activity, m82.a aVar) {
        super(0);
        this.f309026d = activity;
        this.f309027e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        StringBuilder sb6 = new StringBuilder("deleteSeeLater fail,");
        m82.a aVar = this.f309027e;
        sb6.append(aVar != null ? aVar.f303331a : null);
        sb6.append('!');
        m2.j("MicroMsg.NativeCgiJavaStatic", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
