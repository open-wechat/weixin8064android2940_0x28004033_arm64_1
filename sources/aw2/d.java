package aw2;

import com.tencent.mm.plugin.game.ui.p5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public Map f10086a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10087b = false;

    /* renamed from: c, reason: collision with root package name */
    public final c f10088c = new c();

    /* renamed from: d, reason: collision with root package name */
    public final Map f10089d = new ConcurrentHashMap();

    public d(a aVar) {
    }

    public synchronized Map a() {
        b();
        return this.f10086a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    public synchronized void b() {
        if (this.f10086a == null) {
            this.f10086a = new LinkedHashMap();
        }
        if (this.f10086a.size() <= 0) {
            String str = "";
            InputStream inputStream = null;
            InputStream inputStreamOpen = null;
            try {
                try {
                    inputStreamOpen = a3.f181960a.getAssets().open("game_region_data.txt");
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    String str2 = new String(bArr);
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e16) {
                        boolean z16 = x8.f182599a;
                        m2.e("MicroMsg.GameCacheUtil", "exception:%s", c4.c(e16));
                    }
                    str = str2;
                } catch (IOException e17) {
                    boolean z17 = x8.f182599a;
                    m2.e("MicroMsg.GameCacheUtil", "exception:%s", c4.c(e17));
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e18) {
                            boolean z18 = x8.f182599a;
                            m2.e("MicroMsg.GameCacheUtil", "exception:%s", c4.c(e18));
                        }
                    }
                }
                String[] strArrSplit = str.trim().split("\n|\r\n|\r");
                inputStream = null;
                for (?? r36 = inputStream; r36 < strArrSplit.length; r36++) {
                    String[] strArrSplit2 = strArrSplit[r36].trim().split("\\|");
                    if (strArrSplit2.length < 4) {
                        m2.e("MicroMsg.GameCacheUtil", "this GameRegion item has problem %s", strArrSplit[r36]);
                    } else {
                        p5 p5Var = new p5();
                        p5Var.f133262a = strArrSplit2[0];
                        p5Var.f133263b = strArrSplit2[1];
                        p5Var.f133264c = strArrSplit2[2];
                        String str3 = strArrSplit2[3];
                        p5Var.f133265d = str3;
                        p5Var.f133266e = false;
                        p5Var.f133267f = false;
                        this.f10086a.put(str3, p5Var);
                    }
                }
                p5 p5Var2 = (p5) this.f10086a.get(com.tencent.mm.plugin.game.model.f.b());
                if (p5Var2 != null) {
                    String strB = com.tencent.mm.plugin.game.model.f.b();
                    d dVar = b.f10079a;
                    p5 p5Var3 = (p5) dVar.a().get(strB);
                    StringBuffer stringBuffer = new StringBuffer();
                    if (p5Var3 != null) {
                        stringBuffer.append(p5Var3.f133262a);
                        stringBuffer.append(com.tencent.mm.plugin.game.model.f.c("zh_CN"));
                    }
                    p5Var2.f133262a = stringBuffer.toString();
                    p5 p5Var4 = (p5) dVar.a().get(com.tencent.mm.plugin.game.model.f.b());
                    StringBuffer stringBuffer2 = new StringBuffer();
                    if (p5Var4 != null) {
                        stringBuffer2.append(p5Var4.f133263b);
                        stringBuffer2.append(com.tencent.mm.plugin.game.model.f.c("zh_TW"));
                    }
                    p5Var2.f133263b = stringBuffer2.toString();
                    p5 p5Var5 = (p5) dVar.a().get(com.tencent.mm.plugin.game.model.f.b());
                    StringBuffer stringBuffer3 = new StringBuffer();
                    if (p5Var5 != null) {
                        stringBuffer3.append(p5Var5.f133264c);
                        stringBuffer3.append(com.tencent.mm.plugin.game.model.f.c("en"));
                    }
                    p5Var2.f133264c = stringBuffer3.toString();
                    p5Var2.f133267f = true;
                }
            } finally {
            }
        }
    }
}
