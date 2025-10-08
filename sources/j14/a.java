package j14;

import android.content.SharedPreferences;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import i14.n;
import vn.v1;

/* loaded from: classes10.dex */
public class a implements ld5.b {

    /* renamed from: a */
    public final /* synthetic */ b f276062a;

    public a(b bVar) {
        this.f276062a = bVar;
    }

    @Override // ld5.b
    public void a(ld5.e eVar) {
        SharedPreferences sharedPreferencesD;
        ld5.d dVar = (ld5.d) eVar;
        m2.j("MicroMsg.SoterInitFunc", "SoterInitFunc onResult errCode: %d, errMsg: %s", Integer.valueOf(dVar.f237616a), dVar.f237617b);
        boolean zA = dVar.a();
        b bVar = this.f276062a;
        if (zA) {
            System.currentTimeMillis();
            h.f276068a = true;
            bVar.getClass();
            SharedPreferences sharedPreferencesD2 = a3.d();
            if (sharedPreferencesD2 != null) {
                bVar.f276064b = 1;
                sharedPreferencesD2.edit().putBoolean("init_success", true).commit();
            }
            bVar.f276063a.resume();
            return;
        }
        n.c(0, dVar.f237616a, 0L);
        if (bVar.f276064b <= 0 && (sharedPreferencesD = a3.d()) != null) {
            bVar.f276064b = sharedPreferencesD.getBoolean("init_success", false) ? 1 : 2;
        }
        if (bVar.f276064b == 2 && dVar.f237616a == 2 && v1.f384940h.f384922a) {
            g0.INSTANCE.y(1104, 3);
            tm4.i.f365905a.a("5", "1", "9999", "ever init success");
        }
        int i16 = dVar.f237616a;
        if (i16 != 1028) {
            h.f276068a = false;
        }
        h.f276069b = i16;
        bVar.f276063a.a(h65.j.c(Integer.valueOf(i16), dVar.f237617b));
    }
}
