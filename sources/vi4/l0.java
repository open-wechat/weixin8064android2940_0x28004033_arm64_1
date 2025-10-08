package vi4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import wq4.sz;
import wq4.tz;

/* loaded from: classes4.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f382857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String[] f382858e;

    public l0(m0 m0Var, String[] strArr) {
        this.f382857d = m0Var;
        this.f382858e = strArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        Charset charset;
        String str;
        boolean z16;
        m0 m0Var = this.f382857d;
        vk4.g0 g0Var = m0Var.f382875u;
        kotlin.jvm.internal.o.f(k2.c(a3.f181960a), "getActualTranslateLanguageIso(...)");
        k0 k0Var = new k0(m0Var);
        g0Var.getClass();
        String[] sampleArray = this.f382858e;
        kotlin.jvm.internal.o.g(sampleArray, "sampleArray");
        if (sampleArray.length == 0) {
            return;
        }
        List listU0 = ph5.z.u0(sampleArray);
        if (listU0.size() > 1000) {
            listU0 = listU0.subList(0, 1000);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listU0.iterator();
        int length = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            charset = g0Var.f383999a;
            if (!zHasNext) {
                break;
            }
            String input = (String) it.next();
            Pattern patternCompile = Pattern.compile("[0-9]");
            kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
            kotlin.jvm.internal.o.g(input, "input");
            String strReplaceAll = patternCompile.matcher(input).replaceAll("");
            kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
            String[] strArr = {"@", "\uff20", "\u00a5", "\u00a9", "{{", "<%", "http"};
            int i16 = 0;
            while (true) {
                if (i16 >= 7) {
                    z16 = false;
                    break;
                } else {
                    if (wk5.n0.y(strReplaceAll, strArr[i16], true)) {
                        z16 = true;
                        break;
                    }
                    i16++;
                }
            }
            if (!z16) {
                arrayList.add(strReplaceAll);
            }
            byte[] bytes = strReplaceAll.getBytes(charset);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            length += bytes.length;
        }
        if (length < 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        loop2: while (true) {
            str = "";
            while (it5.hasNext()) {
                String str2 = (String) it5.next();
                byte[] bytes2 = str2.getBytes(charset);
                kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                if (bytes2.length > 100) {
                    arrayList2.add(str2);
                } else {
                    str = str + ' ' + str2;
                    byte[] bytes3 = str.getBytes(charset);
                    kotlin.jvm.internal.o.f(bytes3, "getBytes(...)");
                    if (bytes3.length > 100) {
                        break;
                    }
                }
            }
            arrayList2.add(str);
        }
        if (str.length() > 0) {
            arrayList2.add(str);
        }
        if (arrayList2.size() > 1) {
            ph5.g0.t(arrayList2, new vk4.f0());
        }
        int size = arrayList2.size();
        Collection collectionSubList = arrayList2;
        if (size > 10) {
            collectionSubList = arrayList2.subList(0, 10);
        }
        LinkedList linkedList = new LinkedList();
        Iterator it6 = collectionSubList.iterator();
        while (it6.hasNext()) {
            linkedList.add((String) it6.next());
        }
        com.tencent.mm.plugin.webview.model.v0 v0Var = new com.tencent.mm.plugin.webview.model.v0();
        String strC = k2.c(a3.f181960a);
        int i17 = 2;
        try {
            int[] iArr = {2};
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new sz();
            lVar.f66575b = new tz();
            lVar.f66576c = "/cgi-bin/micromsg-bin/checktextlanguage";
            lVar.f66577d = 528;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            sz szVar = (sz) lVar.a().f66620a.f66594a;
            szVar.f410295d = linkedList;
            szVar.f410296e = strC;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Bundle();
            ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new com.tencent.mm.plugin.webview.model.u0(v0Var, iArr, countDownLatch));
            try {
                countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e16) {
                m2.s("MicroMsg.NetSceneCheckTextLanguage", e16.getMessage(), null);
                m2.n("MicroMsg.NetSceneCheckTextLanguage", e16, "", new Object[0]);
            }
            m2.j("MicroMsg.NetSceneCheckTextLanguage", "CheckTextLanguage end", null);
            i17 = iArr[0];
        } catch (Exception unused) {
            m2.e("MicroMsg.NetSceneCheckTextLanguage", "CheckTextLanguage failed", null);
        }
        g0Var.f384001c = i17;
        g0Var.f384000b = i17 == 0 ? 1.0d : 0.0d;
        m2.j("MicroMsg.WebViewLanguageCheckTask", "check ratio = " + g0Var.f384000b, null);
        k0Var.invoke();
    }
}
