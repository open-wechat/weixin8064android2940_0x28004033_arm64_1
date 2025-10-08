package we2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f391378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f391379e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m82.a f391380f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Context context, String str, m82.a aVar) {
        super(0);
        this.f391378d = context;
        this.f391379e = str;
        this.f391380f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        StringBuilder sb6 = new StringBuilder("deleteSeeLater fail,");
        m82.a aVar = this.f391380f;
        sb6.append(aVar != null ? aVar.f303331a : null);
        sb6.append('!');
        m2.j(this.f391379e, sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
