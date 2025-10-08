package tl4;

import android.text.Spanned;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes13.dex */
public class i0 implements Serializable {

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f365654f = Pattern.compile("\\r\\n|\\r|\\n");

    /* renamed from: d, reason: collision with root package name */
    public final int f365655d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f365656e = new ArrayList();

    public i0(Spanned spanned) {
        this.f365655d = 0;
        if (spanned != null) {
            String string = spanned.toString();
            this.f365655d = 1;
            Matcher matcher = f365654f.matcher(string);
            int iEnd = 0;
            while (matcher.find()) {
                this.f365656e.add(new vl4.o(iEnd, matcher.end(), this.f365655d == 1, false));
                iEnd = matcher.end();
                this.f365655d++;
            }
            if (this.f365656e.size() < this.f365655d) {
                this.f365656e.add(new vl4.o(iEnd, string.length(), this.f365655d == 1, true));
            }
        }
    }

    public int a(int i16) {
        ArrayList arrayList;
        int i17 = 0;
        while (true) {
            int i18 = this.f365655d;
            arrayList = this.f365656e;
            if (i17 >= i18 || i16 < ((vl4.o) arrayList.get(i17)).f365718e) {
                break;
            }
            i17++;
        }
        return Math.min(Math.max(0, i17), arrayList.size() - 1);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = this.f365656e.iterator();
        int i16 = 1;
        while (it.hasNext()) {
            vl4.o oVar = (vl4.o) it.next();
            int i17 = i16 + 1;
            sb6.append(i16);
            sb6.append(": ");
            sb6.append(oVar.f365717d);
            sb6.append("-");
            sb6.append(oVar.f365718e);
            sb6.append(oVar.f384386g ? "" : ", ");
            i16 = i17;
        }
        return sb6.toString();
    }
}
