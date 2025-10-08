package io3;

import bv4.n0;
import com.tencent.mm.plugin.scanner.word.ImageWordScanDetailEngine;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import v80.f2;
import w80.j2;
import wq4.fi5;
import wq4.gi5;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f271753a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f271754b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageWordScanDetailEngine f271755c;

    public c(ImageWordScanDetailEngine imageWordScanDetailEngine, long j16, String str) {
        this.f271755c = imageWordScanDetailEngine;
        this.f271753a = j16;
        this.f271754b = str;
    }

    public void a(i iVar) {
        String strB;
        fi5 fi5VarA;
        r4 r4Var;
        j2 j2Var = (j2) n0.c(j2.class);
        w80.a aVar = w80.a.f389715g;
        String sessionId = this.f271753a + "";
        ((f2) j2Var).getClass();
        o.g(sessionId, "sessionId");
        boolean zC = in3.e.f271239a.c();
        String str = this.f271754b;
        if (zC) {
            if (!(str == null || str.length() == 0)) {
                String str2 = (String) in3.e.f271242d.remove(str);
                if (!(str2 == null || str2.length() == 0) && (fi5VarA = in3.e.a((strB = in3.e.b(aVar, str)))) != null) {
                    LinkedList crashList = fi5VarA.f399103d;
                    if (crashList != null) {
                        crashList.size();
                    }
                    o.f(crashList, "crashList");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : crashList) {
                        if (!o.b(((gi5) obj).f399955e, str2)) {
                            arrayList.add(obj);
                        }
                    }
                    crashList.clear();
                    crashList.addAll(arrayList);
                    arrayList.size();
                    if (crashList.isEmpty()) {
                        y3 y3Var = in3.e.f271241c;
                        if (y3Var != null && (r4Var = (r4) y3Var.i()) != null) {
                            r4Var.remove(strB);
                        }
                        ((on0.f) in3.e.f271243e).remove(strB);
                    } else {
                        in3.e.e(strB, fi5VarA);
                    }
                }
            }
        }
        ImageWordScanDetailEngine imageWordScanDetailEngine = this.f271755c;
        if (iVar != null) {
            imageWordScanDetailEngine.f150647f.put(str, iVar);
        }
        ImageWordScanDetailEngine.a(imageWordScanDetailEngine, str, new j(iVar));
    }
}
