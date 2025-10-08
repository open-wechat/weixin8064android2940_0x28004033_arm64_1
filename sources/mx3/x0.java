package mx3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class x0 {

    /* renamed from: a */
    public final LinkedList f307661a = new LinkedList();

    /* renamed from: b */
    public nx3.j0 f307662b = null;

    /* renamed from: c */
    public nx3.f f307663c = null;

    /* renamed from: d */
    public js3.l f307664d = null;

    /* renamed from: e */
    public uq3.w f307665e = null;

    /* renamed from: f */
    public js3.m f307666f = null;

    /* renamed from: g */
    public js3.a f307667g = null;

    /* renamed from: h */
    public nx3.v0 f307668h;

    /* renamed from: i */
    public nx3.g0 f307669i;

    /* renamed from: j */
    public String f307670j;

    /* renamed from: k */
    public int f307671k;

    /* renamed from: l */
    public int f307672l;

    public x0(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a(str, str2, null);
        m2.j("AdLandingPagesParseHelper", "parse adlanding xml, timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:312:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0388 A[EDGE_INSN: B:476:0x0388->B:361:0x0388 BREAK  A[LOOP:1: B:338:0x02fc->B:454:0x059a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0427 A[EDGE_INSN: B:481:0x0427->B:388:0x0427 BREAK  A[LOOP:4: B:379:0x03f2->B:437:0x0501], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:497:0x049e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r28, java.lang.String r29, android.content.Context r30) {
        /*
            Method dump skipped, instructions count: 1458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mx3.x0.a(java.lang.String, java.lang.String, android.content.Context):void");
    }

    public final void b(nx3.d0 d0Var, int i16) {
        List listA;
        SnsMethodCalculate.markStartTimeMs("setPageIdxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$AdLandingPagesParser");
        d0Var.E = i16;
        if (z0.s(d0Var.f315134q) && (listA = d0Var.a()) != null) {
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                b((nx3.d0) it.next(), i16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setPageIdxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$AdLandingPagesParser");
    }

    public x0(String str, String str2, Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a(str, str2, context);
        m2.j("AdLandingPagesParseHelper", "parse adlanding xml, timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }
}
