package s3;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final IconCompat f351550a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f351551b;

    /* renamed from: c, reason: collision with root package name */
    public final PendingIntent f351552c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f351553d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f351554e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f351555f;

    /* renamed from: g, reason: collision with root package name */
    public final int f351556g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f351557h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f351558i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f351559j;

    public d0(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
    }

    public e0 a() {
        Set set;
        if (this.f351558i && this.f351552c == null) {
            throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f351555f;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                t1 t1Var = (t1) it.next();
                if ((t1Var.f351656c || (set = t1Var.f351658e) == null || set.isEmpty()) ? false : true) {
                    arrayList.add(t1Var);
                } else {
                    arrayList2.add(t1Var);
                }
            }
        }
        return new e0(this.f351550a, this.f351551b, this.f351552c, this.f351554e, arrayList2.isEmpty() ? null : (t1[]) arrayList2.toArray(new t1[arrayList2.size()]), arrayList.isEmpty() ? null : (t1[]) arrayList.toArray(new t1[arrayList.size()]), this.f351553d, this.f351556g, this.f351557h, this.f351558i, this.f351559j);
    }

    public d0(int i16, CharSequence charSequence, PendingIntent pendingIntent) {
        this(i16 != 0 ? IconCompat.e(null, "", i16) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
    }

    public d0(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, t1[] t1VarArr, boolean z16, int i16, boolean z17, boolean z18, boolean z19) {
        this.f351553d = true;
        this.f351557h = true;
        this.f351550a = iconCompat;
        this.f351551b = j0.d(charSequence);
        this.f351552c = pendingIntent;
        this.f351554e = bundle;
        this.f351555f = t1VarArr == null ? null : new ArrayList(Arrays.asList(t1VarArr));
        this.f351553d = z16;
        this.f351556g = i16;
        this.f351557h = z17;
        this.f351558i = z18;
        this.f351559j = z19;
    }
}
