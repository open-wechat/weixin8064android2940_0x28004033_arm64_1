package u54;

import b64.f;
import com.tencent.tav.coremedia.TimeUtil;
import e64.n1;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import p64.z0;

/* loaded from: classes10.dex */
public final class c implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final List f370160d;

    /* renamed from: g, reason: collision with root package name */
    public String f370163g;

    /* renamed from: i, reason: collision with root package name */
    public long f370165i;

    /* renamed from: e, reason: collision with root package name */
    public List f370161e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public List f370162f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public List f370164h = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public List f370166m = new LinkedList();

    public c(List list) throws ParseException {
        this.f370160d = list;
        a();
    }

    public final void a() throws ParseException {
        boolean z16 = true;
        List<n1> list = this.f370160d;
        if (list != null) {
            for (n1 n1Var : list) {
                f fVarA = b.a(n1Var);
                this.f370164h.add(fVarA);
                List list2 = this.f370161e;
                String field_IconID = fVarA.field_IconID;
                o.f(field_IconID, "field_IconID");
                list2.add(field_IconID);
                String str = fVarA.field_backgroundId;
                if (str == null || str.length() == 0) {
                    this.f370162f.add(z0.f325517a.d());
                } else {
                    List list3 = this.f370162f;
                    String field_backgroundId = fVarA.field_backgroundId;
                    o.f(field_backgroundId, "field_backgroundId");
                    list3.add(field_backgroundId);
                }
                String text_status_id = n1Var.f219249d;
                if (text_status_id != null) {
                    List list4 = this.f370166m;
                    o.f(text_status_id, "text_status_id");
                    list4.add(text_status_id);
                } else {
                    this.f370166m.add("");
                }
            }
        }
        if (!(list == null || list.isEmpty())) {
            o.d(list);
            this.f370165i = ((n1) list.get(0)).f219255m;
        }
        List list5 = this.f370164h;
        if (list5 != null && !list5.isEmpty()) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS);
        Date date = simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(((f) this.f370164h.get(0)).field_CreateTime * 1000)));
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        this.f370163g = String.valueOf(calendar.get(5));
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
