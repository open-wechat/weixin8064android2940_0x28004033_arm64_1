package f71;

import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.vfs.r6;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class i implements Comparable {

    /* renamed from: o */
    public static final Pattern f226197o = Pattern.compile("^([^.]+)\\.(\\d+)\\.(\\d+)\\.(\\w+)\\.(\\d+)(\\.v1\\.dat)$");

    /* renamed from: d */
    public final String f226198d;

    /* renamed from: e */
    public final long f226199e;

    /* renamed from: f */
    public final long f226200f;

    /* renamed from: g */
    public final long f226201g;

    /* renamed from: h */
    public final h71.b f226202h;

    /* renamed from: i */
    public final boolean f226203i;

    /* renamed from: m */
    public final r6 f226204m;

    /* renamed from: n */
    public final long f226205n;

    public i(String str, long j16, long j17, long j18, h71.b bVar, boolean z16, long j19, r6 r6Var) {
        this.f226198d = str;
        this.f226199e = j16;
        this.f226200f = j17;
        this.f226201g = j18;
        this.f226202h = bVar;
        this.f226203i = z16;
        this.f226204m = r6Var;
        this.f226205n = j19;
    }

    public static i b(r6 r6Var) throws NumberFormatException {
        String str;
        h71.b bVar;
        Matcher matcher = f226197o.matcher(r6Var.getName());
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        long j16 = Long.parseLong(matcher.group(2));
        long j17 = Long.parseLong(matcher.group(3));
        String strGroup2 = matcher.group(4);
        HashMap map = h71.b.f259557g;
        if (map.containsKey(strGroup2)) {
            bVar = (h71.b) map.get(strGroup2);
        } else {
            try {
                str = new String(j71.b.a(strGroup2), rv.f32703b);
            } catch (UnsupportedEncodingException unused) {
                str = Platform.UNKNOWN;
            }
            h71.b bVarA = h71.b.a(str);
            map.put(strGroup2, bVarA);
            bVar = bVarA;
        }
        return new i(strGroup, j16, r6Var.z(), j17, bVar, true, Long.parseLong(matcher.group(5)), r6Var);
    }

    public static r6 c(r6 r6Var, String str, long j16, long j17, h71.b bVar, long j18) {
        String strB;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(".");
        sb6.append(j16);
        sb6.append(".");
        sb6.append(j17);
        sb6.append(".");
        if (TextUtils.isEmpty(bVar.f259559b)) {
            try {
                strB = j71.b.b(bVar.f259558a.getBytes(rv.f32703b));
            } catch (UnsupportedEncodingException unused) {
                strB = j71.b.b(h71.b.f259556f);
            }
            bVar.f259559b = strB;
        } else {
            strB = bVar.f259559b;
        }
        sb6.append(strB);
        sb6.append(".");
        sb6.append(j18);
        sb6.append(".v1.dat");
        return new r6(r6Var, sb6.toString());
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(i iVar) {
        String str = iVar.f226198d;
        String str2 = this.f226198d;
        if (!str2.equals(str)) {
            return str2.compareTo(iVar.f226198d);
        }
        long j16 = this.f226199e - iVar.f226199e;
        if (j16 == 0) {
            return 0;
        }
        return j16 < 0 ? -1 : 1;
    }
}
