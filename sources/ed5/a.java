package ed5;

import android.content.Context;
import android.preference.PreferenceManager;

/* loaded from: classes15.dex */
public class a extends j {

    /* renamed from: a, reason: collision with root package name */
    public boolean f220563a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f220564b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f220565c;

    public a(c cVar, Context context) {
        this.f220564b = cVar;
        this.f220565c = context;
    }

    @Override // ed5.j
    public void a(int i16, CharSequence charSequence) {
        gd5.h.a("Soter.FingerprintManagerCompat", "soter: basic onAuthenticationError", new Object[0]);
        if (this.f220563a) {
            return;
        }
        boolean z16 = true;
        this.f220563a = true;
        c cVar = this.f220564b;
        if (i16 == 5) {
            gd5.h.c("Soter.FingerprintManagerCompat", "soter: user cancelled fingerprint authen", new Object[0]);
            cVar.a();
            return;
        }
        if (i16 != 7) {
            cVar.b(i16, charSequence);
            return;
        }
        gd5.h.c("Soter.FingerprintManagerCompat", "soter: system call too many trial.", new Object[0]);
        Context context = this.f220565c;
        Integer numValueOf = Integer.valueOf(PreferenceManager.getDefaultSharedPreferences(context).getInt("key_fail_times", 0));
        gd5.h.c("Soter.SoterAntiBruteForceStrategy", "soter: current retry time: " + numValueOf, new Object[0]);
        if (numValueOf.intValue() < 5) {
            gd5.h.c("Soter.SoterAntiBruteForceStrategy", "soter: fail time available", new Object[0]);
        } else {
            z16 = false;
        }
        if (!z16) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lValueOf = Long.valueOf(PreferenceManager.getDefaultSharedPreferences(context).getLong("key_last_freeze_time", -1L));
            gd5.h.c("Soter.SoterAntiBruteForceStrategy", "soter: current last freeze time: " + lValueOf, new Object[0]);
            int iLongValue = (int) ((jCurrentTimeMillis - lValueOf.longValue()) / 1000);
            gd5.h.c("Soter.SoterAntiBruteForceStrategy", "soter: tween sec after last freeze: " + iLongValue, new Object[0]);
            if (iLongValue > 30) {
                gd5.h.a("Soter.SoterAntiBruteForceStrategy", "soter: after last freeze", new Object[0]);
            }
        }
        this.f220563a = false;
        a(10308, "Too many failed times");
    }
}
