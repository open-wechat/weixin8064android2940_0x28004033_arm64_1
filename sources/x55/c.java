package x55;

import android.database.Cursor;
import com.tencent.mm.plugin.report.service.f0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vending.base.d;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class c extends d {

    /* renamed from: g */
    public b f420906g;

    /* renamed from: h */
    public final Object f420907h;

    /* renamed from: i */
    public Cursor f420908i = null;

    /* renamed from: m */
    public Map f420909m = null;

    /* renamed from: n */
    public int f420910n = -1;

    public c(Object obj) {
        this.f420907h = obj;
        k(true);
    }

    public void c() {
        Map map = this.f420909m;
        if (map != null) {
            map.clear();
        }
        Cursor cursor = this.f420908i;
        if (cursor != null) {
            cursor.close();
        }
        this.f420910n = -1;
    }

    public abstract Object d(Object obj, Cursor cursor);

    public Cursor e() {
        Cursor cursor = this.f420908i;
        if (cursor == null || cursor.isClosed()) {
            nh5.a.d(null, this.f420908i);
        }
        return this.f420908i;
    }

    public Object g(int i16) {
        Map map = this.f420909m;
        if (map != null) {
            Object obj = ((HashMap) map).get(Integer.valueOf(i16));
            if (obj != null) {
                return obj;
            }
        }
        if (i16 < 0 || !e().moveToPosition(i16)) {
            return null;
        }
        if (this.f420909m == null) {
            return d(this.f420907h, e());
        }
        Object objD = d(null, e());
        ((HashMap) this.f420909m).put(Integer.valueOf(i16), objD);
        return objD;
    }

    public abstract Cursor j();

    public void k(boolean z16) {
        if (z16) {
            if (this.f420909m == null) {
                this.f420909m = new HashMap();
            }
        } else {
            Map map = this.f420909m;
            if (map != null) {
                map.clear();
                this.f420909m = null;
            }
        }
    }

    @Override // com.tencent.mm.vending.base.Vending
    public Object prepareVendingDataAsynchronous() {
        if (this.f420906g != null) {
            SnsMethodCalculate.markStartTimeMs("onBeforeAsynchronous", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$50");
            f0.a(14);
            SnsMethodCalculate.markEndTimeMs("onBeforeAsynchronous", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$50");
        }
        Cursor cursorJ = j();
        if (this.f420906g != null) {
            SnsMethodCalculate.markStartTimeMs("onAfterAsynchronous", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$50");
            f0.b(14);
            SnsMethodCalculate.markEndTimeMs("onAfterAsynchronous", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$50");
        }
        return cursorJ;
    }
}
