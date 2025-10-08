package jo1;

import android.text.TextUtils;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import ho1.l0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes10.dex */
public class l {

    /* renamed from: r, reason: collision with root package name */
    public static final Comparator f281568r = new l$$a();

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f281569s = {"INVALID", "IMAGE", "VOICE", "VIDEO", "ATTACH", "RECORD", "NOTE"};

    /* renamed from: a, reason: collision with root package name */
    public long f281570a;

    /* renamed from: b, reason: collision with root package name */
    public int f281571b;

    /* renamed from: c, reason: collision with root package name */
    public String f281572c;

    /* renamed from: d, reason: collision with root package name */
    public String f281573d;

    /* renamed from: e, reason: collision with root package name */
    public String f281574e;

    /* renamed from: f, reason: collision with root package name */
    public long f281575f;

    /* renamed from: g, reason: collision with root package name */
    public long f281576g;

    /* renamed from: h, reason: collision with root package name */
    public int f281577h;

    /* renamed from: i, reason: collision with root package name */
    public String f281578i;

    /* renamed from: j, reason: collision with root package name */
    public String f281579j;

    /* renamed from: l, reason: collision with root package name */
    public int f281581l;

    /* renamed from: m, reason: collision with root package name */
    public int f281582m;

    /* renamed from: n, reason: collision with root package name */
    public long f281583n;

    /* renamed from: p, reason: collision with root package name */
    public List f281585p;

    /* renamed from: q, reason: collision with root package name */
    public List f281586q;

    /* renamed from: k, reason: collision with root package name */
    public int f281580k = -1;

    /* renamed from: o, reason: collision with root package name */
    public final List f281584o = new ArrayList();

    public boolean a(UUID uuid) {
        List list = this.f281586q;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.f281586q = arrayList;
            arrayList.add(new m(uuid));
            return true;
        }
        int iBinarySearch = Collections.binarySearch(list, uuid);
        if (iBinarySearch < 0) {
            this.f281586q.add((-iBinarySearch) - 1, new m(uuid));
            return true;
        }
        ((m) this.f281586q.get(iBinarySearch)).f281588e++;
        return false;
    }

    public int b() {
        if (this.f281581l == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.f281576g);
            this.f281581l = ((calendar.get(2) + 1) & 255) | ((calendar.get(1) & 32767) << 8);
        }
        return this.f281581l;
    }

    public void c(l lVar) {
        if (this.f281572c == null) {
            this.f281572c = lVar.f281572c;
        }
        if (this.f281573d == null) {
            this.f281573d = lVar.f281573d;
        }
        this.f281582m = Math.max(this.f281582m, lVar.f281582m);
        this.f281570a += lVar.f281570a;
        this.f281583n += lVar.f281583n;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(256);
        sb6.append("> ");
        int i16 = this.f281571b;
        sb6.append(i16 >= 7 ? Integer.toString(i16) : f281569s[i16]);
        sb6.append(APLogFileUtil.SEPARATOR_LOG);
        sb6.append(l0.b(this.f281570a));
        sb6.append(" [");
        sb6.append(((ArrayList) this.f281584o).size());
        sb6.append("] ");
        sb6.append(this.f281573d);
        if (this.f281586q != null) {
            sb6.append(", maxLink: ");
            sb6.append(this.f281582m);
            sb6.append(", linked: ");
            List list = this.f281585p;
            sb6.append(list == null ? "(null)" : Integer.valueOf(((ArrayList) list).size()));
            sb6.append(", uuids = [");
            sb6.append(TextUtils.join(", ", this.f281586q));
            sb6.append(']');
        }
        return sb6.toString();
    }
}
