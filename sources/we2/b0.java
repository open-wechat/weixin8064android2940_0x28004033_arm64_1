package we2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f391279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f391280e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m82.a f391281f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Context context, String str, m82.a aVar) {
        super(0);
        this.f391279d = context;
        this.f391280e = str;
        this.f391281f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        m2.j(this.f391280e, "deleteSeeLater fail," + this.f391281f.f303331a + '!', null);
        return oh5.f0.f319900a;
    }
}
