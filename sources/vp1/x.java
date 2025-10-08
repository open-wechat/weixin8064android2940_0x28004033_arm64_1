package vp1;

import android.text.Spanned;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes13.dex */
public class x implements Serializable {

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f385355f = Pattern.compile("\\r\\n|\\r|\\n");

    /* renamed from: d, reason: collision with root package name */
    public final int f385356d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f385357e = new ArrayList();

    public x(Spanned spanned) {
        this.f385356d = 0;
        if (spanned != null) {
            String string = spanned.toString();
            this.f385356d = 1;
            Matcher matcher = f385355f.matcher(string);
            int iEnd = 0;
            while (matcher.find()) {
                this.f385357e.add(new xp1.l(iEnd, matcher.end(), this.f385356d == 1, false));
                iEnd = matcher.end();
                this.f385356d++;
            }
            if (this.f385357e.size() < this.f385356d) {
                this.f385357e.add(new xp1.l(iEnd, string.length(), this.f385356d == 1, true));
            }
        }
    }

    public int a(int i16) {
        ArrayList arrayList;
        int i17 = 0;
        while (true) {
            int i18 = this.f385356d;
            arrayList = this.f385357e;
            if (i17 >= i18 || i16 < ((xp1.l) arrayList.get(i17)).f385346e) {
                break;
            }
            i17++;
        }
        return Math.min(Math.max(0, i17), arrayList.size() - 1);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = this.f385357e.iterator();
        int i16 = 1;
        while (it.hasNext()) {
            xp1.l lVar = (xp1.l) it.next();
            int i17 = i16 + 1;
            sb6.append(i16);
            sb6.append(": ");
            sb6.append(lVar.f385345d);
            sb6.append("-");
            sb6.append(lVar.f385346e);
            sb6.append(lVar.f425805g ? "" : ", ");
            i16 = i17;
        }
        return sb6.toString();
    }
}
