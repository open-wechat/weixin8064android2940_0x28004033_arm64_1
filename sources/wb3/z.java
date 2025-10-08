package wb3;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.Map;
import ph5.c1;
import ph5.n0;
import wq4.vj4;
import wq4.wj4;

/* loaded from: classes7.dex */
public final class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f390376d;

    /* renamed from: e */
    public final /* synthetic */ long f390377e;

    /* renamed from: f */
    public final /* synthetic */ long f390378f;

    /* renamed from: g */
    public final /* synthetic */ wj4 f390379g;

    /* renamed from: h */
    public final /* synthetic */ b0 f390380h;

    public z(String str, long j16, long j17, wj4 wj4Var, b0 b0Var) {
        this.f390376d = str;
        this.f390377e = j16;
        this.f390378f = j17;
        this.f390379g = wj4Var;
        this.f390380h = b0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr;
        vj4 vj4Var;
        vj4 vj4Var2 = new vj4();
        String str = this.f390376d;
        vj4Var2.set(0, str);
        vj4Var2.set(1, Long.valueOf(this.f390377e));
        vj4Var2.set(2, Long.valueOf(this.f390378f));
        long j16 = vj4Var2.getLong(2);
        wj4 wj4Var = this.f390379g;
        vj4Var2.set(3, Long.valueOf(j16 - wj4Var.getLong(2)));
        long j17 = vj4Var2.getLong(2);
        LinkedList list = wj4Var.getList(7);
        vj4Var2.set(4, Long.valueOf(j17 - ((list == null || (vj4Var = (vj4) n0.i0(list)) == null) ? wj4Var.getLong(2) : vj4Var.getLong(2))));
        wj4Var.getList(7).add(vj4Var2);
        oh5.l[] lVarArr = new oh5.l[13];
        lVarArr[0] = new oh5.l("contextid", wj4Var.getString(0));
        String string = wj4Var.getString(3);
        if (string == null) {
            string = "";
        }
        lVarArr[1] = new oh5.l("reddotuuid", string);
        lVarArr[2] = new oh5.l("cachetype", Integer.valueOf(wj4Var.getInteger(4)));
        lVarArr[3] = new oh5.l("action", vj4Var2.getString(0));
        lVarArr[4] = new oh5.l(AppMeasurement.Param.TIMESTAMP, Long.valueOf(vj4Var2.getLong(1)));
        lVarArr[5] = new oh5.l("uptime", Long.valueOf(vj4Var2.getLong(2)));
        lVarArr[6] = new oh5.l("timefromfirstaction", Long.valueOf(vj4Var2.getLong(3)));
        lVarArr[7] = new oh5.l("timefrompreaction", Long.valueOf(vj4Var2.getLong(4)));
        lVarArr[8] = new oh5.l("isnewlifetab", Integer.valueOf(wj4Var.getInteger(5)));
        lVarArr[9] = new oh5.l("openbyview", Integer.valueOf(wj4Var.getInteger(9)));
        lVarArr[10] = new oh5.l("useinstancecache", Integer.valueOf(wj4Var.getInteger(6)));
        lVarArr[11] = new oh5.l("fromfindmoretabresume", Long.valueOf(wj4Var.getLong(8)));
        lVarArr[12] = new oh5.l("innerversion", 10);
        Map mapJ = c1.j(lVarArr);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("newlife_enter", null, mapJ, 30923);
        if (kotlin.jvm.internal.o.b(str, "OnBackBtnClick") || kotlin.jvm.internal.o.b(str, "HomeUIOnDestroy") || kotlin.jvm.internal.o.b(str, "FirstItemExpose") || kotlin.jvm.internal.o.b(str, "SwitchToOtherTab")) {
            int integer = wj4Var.getInteger(6);
            b0 b0Var = this.f390380h;
            long jAa = integer == 0 ? b0.aa(b0Var, wj4Var, "StartNewLife", "InitFlutterHomePage") : b0.aa(b0Var, wj4Var, "StartNewLife", "InitNewLifeFlutterInstance");
            long j18 = vj4Var2.getLong(3) - jAa;
            oh5.l[] lVarArr2 = new oh5.l[15];
            lVarArr2[0] = new oh5.l("contextid", wj4Var.getString(0));
            String string2 = wj4Var.getString(3);
            if (string2 == null) {
                string2 = "";
            }
            lVarArr2[1] = new oh5.l("reddotuuid", string2);
            lVarArr2[2] = new oh5.l("cachetype", Integer.valueOf(wj4Var.getInteger(4)));
            lVarArr2[3] = new oh5.l("action", str);
            lVarArr2[4] = new oh5.l(AppMeasurement.Param.TIMESTAMP, Long.valueOf(vj4Var2.getLong(1)));
            lVarArr2[5] = new oh5.l("uptime", Long.valueOf(vj4Var2.getLong(2)));
            lVarArr2[6] = new oh5.l("totalcost", Long.valueOf(vj4Var2.getLong(3)));
            lVarArr2[7] = new oh5.l("isnewlifetab", Integer.valueOf(wj4Var.getInteger(5)));
            lVarArr2[8] = new oh5.l("openbyview", Integer.valueOf(wj4Var.getInteger(9)));
            lVarArr2[9] = new oh5.l("useinstancecache", Integer.valueOf(wj4Var.getInteger(6)));
            lVarArr2[10] = new oh5.l(oa.b.SUCCESS, Integer.valueOf(kotlin.jvm.internal.o.b(str, "FirstItemExpose") ? 1 : 0));
            lVarArr2[11] = new oh5.l("nativecost", Long.valueOf(jAa));
            lVarArr2[12] = new oh5.l("fluttercost", Long.valueOf(j18));
            lVarArr2[13] = new oh5.l("fromfindmoretabresume", Long.valueOf(wj4Var.getLong(8)));
            lVarArr2[14] = new oh5.l("innerversion", 10);
            objArr = null;
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("newlife_end", null, c1.j(lVarArr2), 30923);
            b0Var.f390334d = null;
        } else {
            objArr = null;
        }
        m2.j("MicroMsg.NewLife.NewLifeDataFeatureService", "newlife_enter " + mapJ, objArr);
    }
}
