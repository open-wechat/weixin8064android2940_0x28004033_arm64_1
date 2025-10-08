package rs1;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public class a implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ os1.a f348923a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f348924b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pp4.d f348925c;

    public a(os1.a aVar, boolean z16, pp4.d dVar) {
        this.f348923a = aVar;
        this.f348924b = z16;
        this.f348925c = dVar;
    }

    @Override // rs1.j
    public void a(boolean z16) {
        if (z16) {
            ns1.c cVar = new ns1.c();
            os1.a aVar = this.f348923a;
            cVar.a(aVar);
            String str = aVar.field_packageName;
            SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("install_begin_time", 0);
            if (sharedPreferences != null) {
                sharedPreferences.edit().putLong(str, System.currentTimeMillis()).apply();
            }
            ns1.b.b(aVar.field_appId, aVar.field_scene, 4, aVar.field_md5, aVar.field_downloadUrl, null, aVar.field_extInfo);
            cVar.f314013j = (System.currentTimeMillis() - aVar.field_startTime) / 1000;
            ns1.b.c(4, cVar);
            if (this.f348924b) {
                ns1.b.c(15, cVar);
            } else {
                ns1.b.c(16, cVar);
            }
        }
        pp4.d dVar = this.f348925c;
        if (dVar != null) {
            dVar.a(z16);
        }
    }

    @Override // rs1.j
    public void b(boolean z16) {
        ns1.c cVar = new ns1.c();
        cVar.a(this.f348923a);
        if (z16) {
            ns1.b.c(23, cVar);
        } else {
            ns1.b.c(22, cVar);
        }
    }
}
