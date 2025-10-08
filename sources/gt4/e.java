package gt4;

import android.os.Message;
import android.text.TextUtils;
import java.util.Calendar;

/* loaded from: classes8.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public k f255825a;

    /* renamed from: b, reason: collision with root package name */
    public long f255826b = System.currentTimeMillis();

    /* renamed from: c, reason: collision with root package name */
    public int f255827c;

    /* renamed from: d, reason: collision with root package name */
    public String f255828d;

    /* renamed from: e, reason: collision with root package name */
    public a f255829e;

    /* renamed from: f, reason: collision with root package name */
    public a f255830f;

    /* renamed from: g, reason: collision with root package name */
    public a f255831g;

    public e(k kVar, Message message, String str, a aVar, a aVar2, a aVar3) {
        this.f255825a = kVar;
        this.f255827c = message != null ? message.what : 0;
        this.f255828d = str;
        this.f255829e = aVar;
        this.f255830f = aVar2;
        this.f255831g = aVar3;
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("time=");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.f255826b);
        sb6.append(String.format("%tm-%td %tH:%tM:%tS.%tL", calendar, calendar, calendar, calendar, calendar, calendar));
        sb6.append(" processed=");
        a aVar = this.f255829e;
        sb6.append(aVar == null ? "<null>" : aVar.getName());
        sb6.append(" org=");
        a aVar2 = this.f255830f;
        sb6.append(aVar2 == null ? "<null>" : aVar2.getName());
        sb6.append(" dest=");
        a aVar3 = this.f255831g;
        sb6.append(aVar3 != null ? aVar3.getName() : "<null>");
        sb6.append(" what=");
        k kVar = this.f255825a;
        if (kVar != null) {
            kVar.getClass();
            str = null;
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            sb6.append(this.f255827c);
            sb6.append("(0x");
            sb6.append(Integer.toHexString(this.f255827c));
            sb6.append(")");
        } else {
            sb6.append(str);
        }
        if (!TextUtils.isEmpty(this.f255828d)) {
            sb6.append(" ");
            sb6.append(this.f255828d);
        }
        return sb6.toString();
    }
}
