package aw2;

import android.database.Cursor;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedList;
import ph5.n0;
import vt2.s1;
import vv2.b5;
import vv2.x0;

/* loaded from: classes4.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f10080d;

    public b0(x0 x0Var) {
        this.f10080d = x0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        yu2.e eVar;
        LinkedList PackageInfoList = this.f10080d.f386880d;
        kotlin.jvm.internal.o.f(PackageInfoList, "PackageInfoList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : PackageInfoList) {
            String str = ((b5) obj).f386299e;
            if (!(str == null || str.length() == 0)) {
                arrayList.add(obj);
            }
        }
        for (b5 b5Var : n0.D0(arrayList, new a0())) {
            m2.j("LocalGameReportUtil", "gamelog.reportLocalGameStatus pkgName = " + b5Var.f386299e + "  Priority = " + b5Var.f386298d, null);
            yu2.f fVarFa = ((p1) ((s1) bv4.n0.c(s1.class))).Fa();
            String PackageName = b5Var.f386299e;
            kotlin.jvm.internal.o.f(PackageName, "PackageName");
            yu2.h hVar = (yu2.h) fVarFa;
            hVar.getClass();
            Cursor cursorA = hVar.f439788d.a("SELECT * FROM LocalGameReport WHERE pkgName = " + xu4.a0.q(PackageName), null, 2);
            try {
                if (cursorA.moveToFirst()) {
                    eVar = new yu2.e();
                    eVar.convertFrom(cursorA);
                } else {
                    eVar = null;
                }
                ai5.b.a(cursorA, null);
                c0 c0Var = c0.f10085a;
                if (eVar == null) {
                    c0.a(c0Var, b5Var.f386299e);
                } else if (x8.T0(System.currentTimeMillis(), eVar.field_lastReportTimeStamp)) {
                    m2.j("LocalGameReportUtil", "gamelog.report32418 pkgName = " + b5Var.f386299e + "  Priority = " + b5Var.f386298d + " today has already reported", null);
                } else {
                    c0.a(c0Var, b5Var.f386299e);
                }
            } finally {
            }
        }
    }
}
