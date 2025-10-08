package us4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import wk5.n0;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: f */
    public static final Pattern f375393f = Pattern.compile("([0-9]+):([0-9]+)-([0-9]+):([0-9]+)");

    /* renamed from: a */
    public final String f375394a;

    /* renamed from: b */
    public final long f375395b;

    /* renamed from: c */
    public final long f375396c;

    /* renamed from: d */
    public final long f375397d;

    /* renamed from: e */
    public final List f375398e;

    public b(String tag, long j16, long j17, long j18) {
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f375394a = tag;
        this.f375395b = j16;
        this.f375396c = j17;
        this.f375397d = j18;
        this.f375398e = new ArrayList();
        m2.j(tag, "init check controller now:" + j16 + " lastCheckTime:" + j17 + " defaultInterval:" + j18, null);
    }

    public final void a(String configStr) {
        kotlin.jvm.internal.o.g(configStr, "configStr");
        List listB0 = n0.b0(configStr, new String[]{"@"}, false, 0, 6, null);
        Matcher matcher = f375393f.matcher((CharSequence) listB0.get(0));
        boolean zFind = matcher.find();
        String str = this.f375394a;
        if (!zFind) {
            m2.j(str, "not match regex ".concat(configStr), null);
            return;
        }
        String strGroup = matcher.group(1);
        int i16 = strGroup != null ? Integer.parseInt(strGroup) : 0;
        String strGroup2 = matcher.group(2);
        int i17 = strGroup2 != null ? Integer.parseInt(strGroup2) : 0;
        String strGroup3 = matcher.group(3);
        int i18 = strGroup3 != null ? Integer.parseInt(strGroup3) : 0;
        String strGroup4 = matcher.group(4);
        int i19 = strGroup4 != null ? Integer.parseInt(strGroup4) : 0;
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, i16);
        calendar.set(12, i17);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, i18);
        calendar2.set(12, i19);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        long timeInMillis2 = calendar2.getTimeInMillis() < timeInMillis ? calendar2.getTimeInMillis() + 86400000 : calendar2.getTimeInMillis();
        long j16 = Long.parseLong((String) listB0.get(1)) * 1000;
        m2.j(str, "addCheckCondition startTime:" + timeInMillis + " endTime:" + timeInMillis2 + " interval:" + j16, null);
        a aVar = new a(timeInMillis, timeInMillis2, j16);
        ArrayList arrayList = (ArrayList) this.f375398e;
        if (arrayList.contains(aVar)) {
            return;
        }
        arrayList.add(aVar);
    }

    public final boolean b() {
        List<a> list = this.f375398e;
        boolean z16 = !list.isEmpty();
        String str = this.f375394a;
        long j16 = this.f375395b;
        long j17 = this.f375396c;
        if (z16) {
            for (a aVar : list) {
                if (aVar.f375390a <= j16) {
                    long j18 = aVar.f375391b;
                    if (j18 >= j16) {
                        long j19 = aVar.f375392c;
                        if (j17 + j19 < j16) {
                            m2.j(str, "condition true startTime:" + aVar.f375390a + " endTime:" + j18 + " interval:" + j19, null);
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        boolean z17 = j17 + this.f375397d < j16;
        if (z17) {
            m2.j(str, "condition true default condition", null);
        }
        return z17;
    }
}
