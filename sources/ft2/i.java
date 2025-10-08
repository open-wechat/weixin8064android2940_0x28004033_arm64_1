package ft2;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class i extends g {

    /* renamed from: d */
    public final String f233423d;

    /* renamed from: e */
    public final int f233424e;

    /* renamed from: f */
    public final String f233425f;

    /* renamed from: g */
    public final long f233426g;

    /* renamed from: h */
    public final i2 f233427h;

    /* renamed from: i */
    public final int f233428i;

    /* renamed from: m */
    public final long f233429m;

    /* renamed from: n */
    public final String f233430n;

    /* renamed from: o */
    public volatile boolean f233431o;

    /* renamed from: p */
    public Bitmap f233432p;

    /* renamed from: q */
    public final /* synthetic */ j f233433q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, String str, int i16, String str2, long j16, i2 i2Var, int i17, long j17) {
        super(jVar);
        this.f233433q = jVar;
        this.f233423d = str;
        this.f233424e = i16;
        this.f233425f = str2;
        this.f233426g = j16;
        this.f233427h = i2Var;
        this.f233428i = i17;
        this.f233429m = j17;
        this.f233430n = st2.a0.d(str, i2Var, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.sdk.platformtools.k6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 741
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ft2.i.a():boolean");
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        boolean z16 = x8.f182599a;
        String str = this.f233423d;
        if (str == null) {
            str = "";
        }
        return str.equals(iVar.f233423d);
    }

    public int hashCode() {
        boolean z16 = x8.f182599a;
        String str = this.f233423d;
        if (str == null) {
            str = "";
        }
        return str.hashCode();
    }
}
