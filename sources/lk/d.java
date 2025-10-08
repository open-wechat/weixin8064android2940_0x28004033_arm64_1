package lk;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.z6;
import java.io.BufferedReader;
import java.io.IOException;

/* loaded from: classes6.dex */
public class d implements mk.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f298502a;

    public d(e eVar) {
        this.f298502a = eVar;
    }

    @Override // mk.e
    public void a() {
        e eVar = this.f298502a;
        synchronized (eVar) {
            try {
                eVar.f298504a.clear();
                BufferedReader bufferedReader = new BufferedReader(new z6(eVar.b()));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else if (!TextUtils.isEmpty(line)) {
                        eVar.f298504a.add(line);
                    }
                }
                Object[] objArr = {Integer.valueOf(eVar.f298504a.size())};
                int i16 = uk.b.f373543a;
                m2.j("MicroMsg.Mix.AudioCachePathMgr", "line count:%s", objArr);
                bufferedReader.close();
            } catch (IOException e16) {
                int i17 = uk.b.f373543a;
                m2.n("MicroMsg.Mix.AudioCachePathMgr", e16, "asyncRead", new Object[0]);
            }
        }
    }

    @Override // mk.e
    public void end() {
    }
}
