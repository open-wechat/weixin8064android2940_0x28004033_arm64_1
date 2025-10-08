package lh4;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class m implements jh4.w {

    /* renamed from: d, reason: collision with root package name */
    public final String f298210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f298211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f298212f;

    public m(String str, String str2, y yVar) {
        this.f298211e = str2;
        this.f298212f = yVar;
        this.f298210d = str;
    }

    @Override // jh4.w
    public String getId() {
        return this.f298210d;
    }

    @Override // jh4.w
    public void m(int i16) {
        String str = this.f298211e;
        y yVar = this.f298212f;
        try {
            k kVar = y.I;
            ((r4) y.K.i()).x(str + "-MinBizPkgVersion", i16);
            String str2 = yVar.C;
        } catch (Exception e16) {
            m2.n(yVar.C, e16, "setMinBizPkgVersion:" + str + ", " + i16, new Object[0]);
        }
    }

    @Override // jh4.c
    public void u(String eventType, String event, ValueCallback valueCallback) {
        kotlin.jvm.internal.o.g(eventType, "eventType");
        kotlin.jvm.internal.o.g(event, "event");
        this.f298212f.u(eventType, event, valueCallback);
    }
}
