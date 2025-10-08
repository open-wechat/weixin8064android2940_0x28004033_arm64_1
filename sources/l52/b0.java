package l52;

import com.tencent.mm.plugin.finder.storage.FeedData;
import fk2.p5;
import wq4.al2;

/* loaded from: classes13.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final p1 f295861a;

    public b0(p1 instance) {
        kotlin.jvm.internal.o.g(instance, "instance");
        this.f295861a = instance;
    }

    public final void a(lf0.g gVar, String str, int i16) {
        String string;
        String string2;
        p0 p0Var;
        p0 p0Var2;
        FeedData feedData;
        al2 al2Var;
        al2 al2Var2;
        al2 al2Var3;
        gVar.h("float_frame_id", str);
        gVar.o("float_frame_create_type", i16);
        p1 p1Var = this.f295861a;
        q0 q0Var = p1Var.f295939w;
        Object objValueOf = "";
        if (q0Var == null || (al2Var3 = q0Var.f295955d) == null || (string = al2Var3.getString(2)) == null) {
            string = "";
        }
        gVar.h("source_tabcontextid", string);
        q0 q0Var2 = p1Var.f295939w;
        if (q0Var2 == null || (al2Var2 = q0Var2.f295955d) == null || (string2 = al2Var2.getString(1)) == null) {
            string2 = "";
        }
        gVar.h("source_contextid", string2);
        q0 q0Var3 = p1Var.f295939w;
        if (q0Var3 != null && (al2Var = q0Var3.f295955d) != null) {
            objValueOf = Integer.valueOf(al2Var.getInteger(5));
        }
        gVar.h("source_commentscene", objValueOf);
        q0 q0Var4 = p1Var.f295939w;
        long jB = 0;
        gVar.h("feed_id", ah0.v.t((q0Var4 == null || (feedData = q0Var4.f295959h) == null) ? 0L : feedData.getFeedId()));
        q0 q0Var5 = p1Var.f295939w;
        gVar.p("real_play_time", (q0Var5 == null || (p0Var2 = q0Var5.f295962k) == null) ? 0L : p0Var2.a());
        q0 q0Var6 = p1Var.f295939w;
        if (q0Var6 != null && (p0Var = q0Var6.f295962k) != null) {
            jB = p0Var.b();
        }
        gVar.p("stay_time_ms", jB);
    }

    public final void b() {
        al2 al2Var;
        al2 al2Var2;
        al2 al2Var3;
        p5 p5Var = p5.f230556a;
        al2 al2Var4 = new al2();
        p1 p1Var = this.f295861a;
        q0 q0Var = p1Var.f295939w;
        String string = null;
        al2Var4.set(1, (q0Var == null || (al2Var3 = q0Var.f295955d) == null) ? null : al2Var3.getString(1));
        q0 q0Var2 = p1Var.f295939w;
        if (q0Var2 != null && (al2Var2 = q0Var2.f295955d) != null) {
            string = al2Var2.getString(2);
        }
        al2Var4.set(2, string);
        q0 q0Var3 = p1Var.f295939w;
        al2Var4.set(5, Integer.valueOf((q0Var3 == null || (al2Var = q0Var3.f295955d) == null) ? 0 : al2Var.getInteger(5)));
        lf0.g gVar = new lf0.g();
        String str = p1Var.C;
        if (str == null) {
            str = "";
        }
        a(gVar, str, p1Var.D);
        p5.e(p5Var, al2Var4, "button_close_float_frame", 1, gVar, false, 16, null);
    }

    public final void c() {
        String string;
        p0 p0Var;
        p0 p0Var2;
        al2 al2Var;
        String string2;
        al2 al2Var2;
        al2 al2Var3;
        p0 p0Var3;
        FeedData feedData;
        p1 p1Var = this.f295861a;
        q0 q0Var = p1Var.H;
        long jB = 0;
        long feedId = (q0Var == null || (feedData = q0Var.f295959h) == null) ? 0L : feedData.getFeedId();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[9];
        String str = p1Var.C;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        lVarArr[0] = new oh5.l("float_frame_id", str);
        lVarArr[1] = new oh5.l("float_frame_create_type", String.valueOf(p1Var.D));
        q0 q0Var2 = p1Var.H;
        lVarArr[2] = new oh5.l("finder_float_frame_stay_time", Long.valueOf((q0Var2 == null || (p0Var3 = q0Var2.f295962k) == null) ? 0L : p0Var3.b()));
        q0 q0Var3 = p1Var.H;
        if (q0Var3 == null || (al2Var3 = q0Var3.f295955d) == null || (string = al2Var3.getString(1)) == null) {
            string = "";
        }
        lVarArr[3] = new oh5.l("source_contextid", string);
        q0 q0Var4 = p1Var.H;
        lVarArr[4] = new oh5.l("source_commentscene", (q0Var4 == null || (al2Var2 = q0Var4.f295955d) == null) ? "" : Integer.valueOf(al2Var2.getInteger(5)));
        q0 q0Var5 = p1Var.H;
        if (q0Var5 != null && (al2Var = q0Var5.f295955d) != null && (string2 = al2Var.getString(2)) != null) {
            str2 = string2;
        }
        lVarArr[5] = new oh5.l("source_tabcontextid", str2);
        lVarArr[6] = new oh5.l("feedid", ah0.v.t(feedId));
        q0 q0Var6 = p1Var.H;
        lVarArr[7] = new oh5.l("real_play_time", Long.valueOf((q0Var6 == null || (p0Var2 = q0Var6.f295962k) == null) ? 0L : p0Var2.a()));
        q0 q0Var7 = p1Var.H;
        if (q0Var7 != null && (p0Var = q0Var7.f295962k) != null) {
            jB = p0Var.b();
        }
        lVarArr[8] = new oh5.l("stay_time_ms", Long.valueOf(jB));
        ((kq1.a) vVar).hc("finder_float_frame_disappear", null, ph5.c1.j(lVarArr), 25496);
    }

    public final void d() {
        String string;
        al2 al2Var;
        String string2;
        al2 al2Var2;
        al2 al2Var3;
        p0 p0Var;
        p0 p0Var2;
        FeedData feedData;
        p1 p1Var = this.f295861a;
        q0 q0Var = p1Var.f295939w;
        long jB = 0;
        long feedId = (q0Var == null || (feedData = q0Var.f295959h) == null) ? 0L : feedData.getFeedId();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[8];
        String str = p1Var.C;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        lVarArr[0] = new oh5.l("float_frame_id", str);
        lVarArr[1] = new oh5.l("float_frame_create_type", String.valueOf(p1Var.D));
        q0 q0Var2 = p1Var.f295939w;
        lVarArr[2] = new oh5.l("real_play_time", Long.valueOf((q0Var2 == null || (p0Var2 = q0Var2.f295962k) == null) ? 0L : p0Var2.a()));
        q0 q0Var3 = p1Var.f295939w;
        if (q0Var3 != null && (p0Var = q0Var3.f295962k) != null) {
            jB = p0Var.b();
        }
        lVarArr[3] = new oh5.l("stay_time_ms", Long.valueOf(jB));
        q0 q0Var4 = p1Var.f295939w;
        if (q0Var4 == null || (al2Var3 = q0Var4.f295955d) == null || (string = al2Var3.getString(1)) == null) {
            string = "";
        }
        lVarArr[4] = new oh5.l("source_contextid", string);
        q0 q0Var5 = p1Var.f295939w;
        lVarArr[5] = new oh5.l("source_commentscene", (q0Var5 == null || (al2Var2 = q0Var5.f295955d) == null) ? "" : Integer.valueOf(al2Var2.getInteger(5)));
        q0 q0Var6 = p1Var.f295939w;
        if (q0Var6 != null && (al2Var = q0Var6.f295955d) != null && (string2 = al2Var.getString(2)) != null) {
            str2 = string2;
        }
        lVarArr[6] = new oh5.l("source_tabcontextid", str2);
        lVarArr[7] = new oh5.l("feedid", ah0.v.t(feedId));
        ((kq1.a) vVar).hc("finder_float_frame_end_play", null, ph5.c1.j(lVarArr), 25496);
    }
}
