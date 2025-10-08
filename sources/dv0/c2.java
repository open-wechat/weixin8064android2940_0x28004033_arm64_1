package dv0;

import com.tencent.mmkv.MMKV;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public final class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMKV f216271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f216272e;

    public c2(MMKV mmkv, String str) {
        this.f216271d = mmkv;
        this.f216272e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMKV mmkv = this.f216271d;
        String str = this.f216272e;
        synchronized (mmkv) {
            if (e2.f216292b) {
                return;
            }
            try {
                e2.f216292b = true;
                StringBuilder sb6 = new StringBuilder("dump mmkv: keys=");
                String[] strArrAllKeys = mmkv.allKeys();
                sb6.append(strArrAllKeys != null ? Integer.valueOf(strArrAllKeys.length) : null);
                sb6.append(", totalSize=");
                sb6.append(mmkv.totalSize());
                sb6.append('(');
                long j16 = 1024;
                sb6.append(mmkv.totalSize() / j16);
                sb6.append("KB), caller=");
                sb6.append(str);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncKeyKV", sb6.toString(), null);
                String[] strArrAllKeys2 = mmkv.allKeys();
                if (strArrAllKeys2 != null) {
                    ArrayList arrayList = new ArrayList(strArrAllKeys2.length);
                    for (String str2 : strArrAllKeys2) {
                        byte[] bArrDecodeBytes = mmkv.decodeBytes(str2);
                        arrayList.add(new oh5.l(str2, Integer.valueOf(bArrDecodeBytes != null ? bArrDecodeBytes.length : 0)));
                    }
                    Map mapO = ph5.c1.o(ph5.n0.D0(arrayList, new b2()));
                    Set setEntrySet = mapO.entrySet();
                    int size = mapO.entrySet().size();
                    if (size > 20) {
                        size = 20;
                    }
                    for (Map.Entry entry : ph5.n0.I0(setEntrySet, size)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncKeyKV", " - key=" + ((String) entry.getKey()) + ", size=" + ((Number) entry.getValue()).intValue() + '(' + (((Number) entry.getValue()).intValue() / 1024) + "KB)", null);
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j17 = e2.f216293c;
                if (j17 > 0 && jCurrentTimeMillis - j17 <= 3600000) {
                    e2.f216292b = false;
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncKeyKV", "trim", null);
                mmkv.trim();
                StringBuilder sb7 = new StringBuilder();
                sb7.append("dump mmkv afterTrim: keys=");
                String[] strArrAllKeys3 = mmkv.allKeys();
                sb7.append(strArrAllKeys3 != null ? Integer.valueOf(strArrAllKeys3.length) : null);
                sb7.append(", totalSize=");
                sb7.append(mmkv.totalSize());
                sb7.append('(');
                sb7.append(mmkv.totalSize() / j16);
                sb7.append("KB)");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncKeyKV", sb7.toString(), null);
                e2.f216293c = jCurrentTimeMillis;
                e2.f216292b = false;
            } catch (Throwable th6) {
                e2.f216292b = false;
                throw th6;
            }
        }
    }
}
