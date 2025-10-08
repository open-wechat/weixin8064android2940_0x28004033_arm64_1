package g33;

import j23.n0;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class a implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f235843a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f235844b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f235845c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f235846d;

    public a(b bVar, String str, String str2, String str3) {
        this.f235843a = bVar;
        this.f235844b = str;
        this.f235845c = str2;
        this.f235846d = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0124  */
    @Override // j23.n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r17, java.lang.String r18, java.lang.Object r19, org.json.JSONObject r20, java.util.Map r21, java.util.Map r22, java.util.Map r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g33.a.a(int, java.lang.String, java.lang.Object, org.json.JSONObject, java.util.Map, java.util.Map, java.util.Map):void");
    }

    @Override // j23.n0
    public void b(JSONObject jSONObject, int i16) {
    }

    @Override // j23.n0
    public void c(int i16, String str, String str2, Map map) throws JSONException {
        b bVar = this.f235843a;
        String str3 = this.f235844b;
        String str4 = this.f235845c;
        if (b.u(bVar, str3, str4)) {
            return;
        }
        bVar.v(str3, str4, i16, str);
    }

    @Override // j23.n0
    public void d(int i16, long j16, long j17) {
    }
}
