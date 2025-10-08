package b32;

import android.database.Cursor;
import com.tencent.mm.plugin.finder.service.t1;
import com.tencent.mm.plugin.finder.storage.v20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import pp2.i5;

/* loaded from: classes9.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f11600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Exception f11601e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11602f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(s1 s1Var, Exception exc, int i16) {
        super(0);
        this.f11600d = s1Var;
        this.f11601e = exc;
        this.f11602f = i16;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorA;
        String str;
        s1 s1Var = this.f11600d;
        s1Var.getClass();
        StackTraceElement[] stackTrace = this.f11601e.getStackTrace();
        kotlin.jvm.internal.o.f(stackTrace, "getStackTrace(...)");
        String str2 = "";
        String str3 = "";
        for (StackTraceElement stackTraceElement : stackTrace) {
            str3 = str3 + stackTraceElement + " \n";
        }
        ((t1) ((i5) bv4.n0.c(i5.class))).getClass();
        v20 v20VarYc = ((w6) bv4.n0.c(w6.class)).yc();
        v20VarYc.getClass();
        try {
            cursorA = v20VarYc.f120535d.a("PRAGMA table_info(FinderContact)", null, 2);
        } catch (Exception e16) {
            m2.e("Finder.FinderContactStorage", e16.toString(), null);
            cursorA = null;
        }
        if (cursorA != null) {
            try {
                int columnCount = cursorA.getColumnCount();
                String str4 = "";
                while (cursorA.moveToNext()) {
                    int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    boolean z16 = true;
                    if (columnIndex >= 0 && columnIndex < columnCount) {
                        String string = cursorA.getString(columnIndex);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        str = "" + string + ':';
                    } else {
                        str = "";
                    }
                    int columnIndex2 = cursorA.getColumnIndex("type");
                    if (columnIndex2 < 0 || columnIndex2 >= columnCount) {
                        z16 = false;
                    }
                    if (z16) {
                        String string2 = cursorA.getString(columnIndex2);
                        kotlin.jvm.internal.o.f(string2, "getString(...)");
                        str = str + string2;
                    }
                    str4 = str4 + str + ';';
                }
                ai5.b.a(cursorA, null);
                str2 = str4;
            } finally {
            }
        }
        String str5 = "[colCount=" + this.f11602f + "]###\n[" + s1Var.D2 + "]###\n[" + s1Var.C2 + "]###\n[" + str2 + "]###\n[error: " + str3 + ']';
        kotlin.jvm.internal.o.g(str5, "<set-?>");
        s1Var.D2 = str5;
        m2.j("LocalFinderContact", str5, null);
        ah0.z.a(np2.b.f313277b, "KeyContactConvertError", false, null, null, false, false, new p1(s1Var), 60, null);
        return oh5.f0.f319900a;
    }
}
