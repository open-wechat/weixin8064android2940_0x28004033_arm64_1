package mk;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import lk.j;

/* loaded from: classes13.dex */
public class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public final String f305668a;

    /* renamed from: b, reason: collision with root package name */
    public final String f305669b;

    public a(String str, String str2) {
        this.f305668a = str;
        this.f305669b = str2;
    }

    @Override // mk.e
    public void a() {
        ArrayList arrayList;
        String str = this.f305668a;
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioPcmDataTrackCacheToFileTask", "runTask, appId:%s", str);
        String str2 = this.f305669b;
        if (!TextUtils.isEmpty(str2)) {
            m2.j("MicroMsg.Mix.AudioPcmDataTrackCacheToFileTask", "cache to file path :%s, size:%d", str2, Integer.valueOf(j.a().c(str2)));
            kk.d dVarB = j.a().b(str2);
            if (!dVarB.f290806b || dVarB.f290813i) {
                return;
            }
            dVarB.j(str);
            return;
        }
        m2.j("MicroMsg.Mix.AudioPcmDataTrackCacheToFileTask", "cache to file task", null);
        j jVarA = j.a();
        synchronized (jVarA.f298526c) {
            arrayList = new ArrayList();
            arrayList.addAll(jVarA.f298524a);
        }
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            String str3 = "";
            int i17 = 0;
            while (it.hasNext()) {
                String str4 = (String) it.next();
                kk.d dVarB2 = j.a().b(str4);
                if (!dVarB2.f290806b || !dVarB2.f290813i) {
                    int iC = j.a().c(str4);
                    if (iC >= i17) {
                        str3 = str4;
                        i17 = iC;
                    }
                }
            }
            kk.d dVarB3 = j.a().b(str3);
            if (dVarB3.f290806b && !dVarB3.f290813i) {
                dVarB3.j(str);
            }
            Object[] objArr = {str3, Integer.valueOf(i17)};
            int i18 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioPcmDataTrackCacheToFileTask", "cache to file path :%s, size:%d", objArr);
        }
    }

    @Override // mk.e
    public void end() {
    }
}
