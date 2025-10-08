package nl;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f312540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f312541e;

    public f0(long j16, int i16) {
        this.f312540d = j16;
        this.f312541e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("reported-crash-tids", 4);
            Map<String, ?> all = sharedPreferences.getAll();
            kotlin.jvm.internal.o.d(all);
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                j16 = this.f312540d;
                if (!zHasNext) {
                    break;
                }
                Map.Entry<String, ?> next = it.next();
                String key = next.getKey();
                Object value = next.getValue();
                long jF1 = x8.F1(key, 0L);
                if (jF1 >= j16 - Downloads.MAX_RETYR_AFTER && jF1 < j16) {
                    kotlin.jvm.internal.o.d(value);
                    if (value instanceof Integer) {
                        linkedHashMap.put(String.valueOf(jF1), value);
                    }
                }
            }
            linkedHashMap.put(String.valueOf(j16), Integer.valueOf(this.f312541e));
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                editorEdit.putInt((String) entry.getKey(), ((Number) entry.getValue()).intValue());
            }
            editorEdit.commit();
            m2.j("MiroMsg.proc.ProcLifeTracker", "noteReportedPidList: " + linkedHashMap.values(), null);
        } catch (Exception e16) {
            m2.s("MiroMsg.proc.ProcLifeTracker", "noteReportedPidList err: " + e16, null);
        }
    }
}
