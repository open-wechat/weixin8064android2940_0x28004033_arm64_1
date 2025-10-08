package s3;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes11.dex */
public class e0 {

    /* renamed from: a */
    public final Bundle f351565a;

    /* renamed from: b */
    public IconCompat f351566b;

    /* renamed from: c */
    public final t1[] f351567c;

    /* renamed from: d */
    public final boolean f351568d;

    /* renamed from: e */
    public final boolean f351569e;

    /* renamed from: f */
    public final int f351570f;

    /* renamed from: g */
    public final boolean f351571g;

    /* renamed from: h */
    public final int f351572h;

    /* renamed from: i */
    public final CharSequence f351573i;

    /* renamed from: j */
    public final PendingIntent f351574j;

    /* renamed from: k */
    public final boolean f351575k;

    public e0(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, t1[] t1VarArr, t1[] t1VarArr2, boolean z16, int i16, boolean z17, boolean z18, boolean z19) {
        this.f351569e = true;
        this.f351566b = iconCompat;
        if (iconCompat != null) {
            int i17 = iconCompat.f6712a;
            if ((i17 == -1 ? y3.e.c(iconCompat.f6713b) : i17) == 2) {
                this.f351572h = iconCompat.f();
            }
        }
        this.f351573i = j0.d(charSequence);
        this.f351574j = pendingIntent;
        this.f351565a = bundle == null ? new Bundle() : bundle;
        this.f351567c = t1VarArr;
        this.f351568d = z16;
        this.f351570f = i16;
        this.f351569e = z17;
        this.f351571g = z18;
        this.f351575k = z19;
    }

    public IconCompat a() {
        int i16;
        if (this.f351566b == null && (i16 = this.f351572h) != 0) {
            this.f351566b = IconCompat.e(null, "", i16);
        }
        return this.f351566b;
    }
}
