package od5;

import com.eclipsesource.mmv8.Platform;
import gd5.k;

/* loaded from: classes15.dex */
public class c {

    /* renamed from: a */
    public final int f318857a;

    /* renamed from: b */
    public final String f318858b;

    /* renamed from: c */
    public final boolean f318859c;

    /* renamed from: d */
    public final boolean f318860d;

    /* renamed from: e */
    public final a f318861e;

    /* renamed from: f */
    public boolean f318862f = false;

    public c(int i16, String str, boolean z16, boolean z17, a aVar, b bVar) {
        this.f318857a = 0;
        this.f318858b = "";
        this.f318859c = false;
        this.f318860d = false;
        this.f318861e = null;
        this.f318857a = i16;
        this.f318858b = str;
        this.f318859c = z16;
        this.f318860d = z17;
        this.f318861e = aVar;
    }

    public static void a(c cVar, k kVar) {
        a aVar = cVar.f318861e;
        if (aVar != null && !cVar.f318862f) {
            if (kVar == null) {
                aVar.a(-1, Platform.UNKNOWN);
            } else if (kVar.a()) {
                aVar.onSuccess();
            } else {
                aVar.a(kVar.f237616a, kVar.f237617b);
            }
        }
        cVar.f318862f = true;
    }
}
