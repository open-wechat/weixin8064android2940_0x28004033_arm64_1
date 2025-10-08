package cg2;

import di5.l;
import org.json.JSONException;
import zb5.d0;

/* loaded from: classes3.dex */
public final class b implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f23647a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f23648b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f23649c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f23650d;

    public b(String str, long j16, String str2, l lVar) {
        this.f23647a = str;
        this.f23648b = j16;
        this.f23649c = str2;
        this.f23650d = lVar;
    }

    @Override // zb5.d0
    public void a() throws JSONException {
        og2.a aVar = og2.a.f319477a;
        long j16 = this.f23648b;
        aVar.a(this.f23647a, 0, String.valueOf(j16), e.a(e.f23654a, j16, this.f23649c));
    }

    @Override // zb5.d0
    public void onFailed(int i16) throws JSONException {
        l lVar = this.f23650d;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
        og2.a aVar = og2.a.f319477a;
        long j16 = this.f23648b;
        aVar.a(this.f23647a, i16, String.valueOf(j16), e.a(e.f23654a, j16, this.f23649c));
    }
}
