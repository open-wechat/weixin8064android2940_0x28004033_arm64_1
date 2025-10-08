package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.os.Process;
import com.tencent.mm.plugin.appbrand.utils.p4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final a f80927d = new a();

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        ve.h hVar;
        p4.a(com.tencent.mm.app.z.f51272c, Process.myPid(), true, true);
        int iMyPid = Process.myPid();
        r6 r6Var = new r6("/proc/" + iMyPid + "/maps");
        if (r6Var.m() && r6Var.h()) {
            m2.j("MicroMsg.Luggage.ProcMapsInfo", "doParse for " + iMyPid, null);
            InputStream inputStreamD = w6.D(r6Var);
            kotlin.jvm.internal.o.f(inputStreamD, "openRead(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamD, wk5.c.f393260a);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                List listE = new wk5.t("\\s+").e(line, 6);
                if (listE.size() < 5) {
                    String string = Arrays.toString(listE.toArray(new String[0]));
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    m2.e("MicroMsg.Luggage.ProcMapsInfo", "doParse, invalid tokens: ".concat(string), null);
                } else {
                    List listB0 = wk5.n0.b0((CharSequence) listE.get(0), new String[]{"-"}, false, 0, 6, null);
                    if (listB0.size() < 2) {
                        String string2 = Arrays.toString(listB0.toArray(new String[0]));
                        kotlin.jvm.internal.o.f(string2, "toString(...)");
                        m2.e("MicroMsg.Luggage.ProcMapsInfo", "doParse, invalid addrTokens: ".concat(string2), null);
                    } else {
                        CharSequence charSequence = (CharSequence) (5 <= ph5.c0.h(listE) ? listE.get(5) : "[anon]");
                        String str = (String) (wk5.n0.K(charSequence) ? "[anon]" : charSequence);
                        Long lI = wk5.h0.i((String) listB0.get(0), 16);
                        Long lI2 = wk5.h0.i((String) listB0.get(1), 16);
                        if (lI == null || lI2 == null) {
                            String string3 = Arrays.toString(listB0.toArray(new String[0]));
                            kotlin.jvm.internal.o.f(string3, "toString(...)");
                            m2.e("MicroMsg.Luggage.ProcMapsInfo", "doParse, invalid addrTokens: ".concat(string3), null);
                        } else {
                            ve.t tVar = new ve.t(str, lI.longValue(), lI2.longValue(), (String) listE.get(1));
                            arrayList.add(tVar);
                            Object arrayList2 = map.get(str);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                map.put(str, arrayList2);
                            }
                            ((ArrayList) arrayList2).add(tVar);
                        }
                    }
                }
            }
            hVar = new ve.h(arrayList, map);
        } else {
            m2.j("MicroMsg.Luggage.ProcMapsInfo", "doParse, maps can not read", null);
            hVar = null;
        }
        if (hVar != null) {
            m2.j("MicroMsg.Luggage.ProcMapsInfo", "free: " + ((ve.a) ((oh5.n) hVar.f381191d).getValue()), null);
            StringBuilder sb6 = new StringBuilder("allocated: ");
            ArrayList arrayList3 = new ArrayList(10);
            Iterator it = ((Map) ((oh5.n) hVar.f381190c).getValue()).entrySet().iterator();
            int i16 = 0;
            while (it.hasNext()) {
                arrayList3.add((ve.b) ((Map.Entry) it.next()).getValue());
                i16++;
                if (i16 >= 10) {
                    break;
                }
            }
            String string4 = Arrays.toString(arrayList3.toArray(new ve.b[0]));
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            sb6.append(string4);
            m2.j("MicroMsg.Luggage.ProcMapsInfo", sb6.toString(), null);
        }
    }
}
