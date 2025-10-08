package f91;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import oh5.f0;

/* loaded from: classes8.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g91.e f227454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f227455e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g91.e eVar, boolean z16) {
        super(0);
        this.f227454d = eVar;
        this.f227455e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = a3.f181960a;
        StringBuilder sb6 = new StringBuilder("WxaPkg path from OpenSdk accepted appId[");
        g91.e eVar = this.f227454d;
        sb6.append(eVar.f406916d);
        sb6.append("] key[");
        sb6.append(eVar.f406917e);
        sb6.append("] type[");
        sb6.append(eVar.f406918f);
        sb6.append("] version[");
        sb6.append(eVar.f406919g);
        sb6.append("] zstd?[");
        sb6.append(this.f227455e);
        sb6.append(']');
        co.a.makeText(context, sb6.toString(), 0).show();
        return f0.f319900a;
    }
}
