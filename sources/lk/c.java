package lk;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.a7;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class c implements mk.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f298501a;

    public c(e eVar) {
        this.f298501a = eVar;
    }

    @Override // mk.e
    public void a() {
        e eVar = this.f298501a;
        synchronized (eVar) {
            if (eVar.f298504a.isEmpty()) {
                int i16 = uk.b.f373543a;
                m2.j("MicroMsg.Mix.AudioCachePathMgr", "data is empty", null);
                return;
            }
            try {
                z7 z7VarA = z7.a(eVar.f298506c);
                String str = z7VarA.f199965f;
                if (str != null) {
                    String strK = e8.k(str, false, false);
                    if (!z7VarA.f199965f.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a()) {
                    z2VarO.f199952a.e(z2VarO.f199953b);
                }
                BufferedWriter bufferedWriter = new BufferedWriter(new a7(eVar.b()));
                Iterator it = eVar.f298504a.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    bufferedWriter.newLine();
                    bufferedWriter.write(str2);
                }
                Object[] objArr = {Integer.valueOf(eVar.f298504a.size())};
                int i17 = uk.b.f373543a;
                m2.j("MicroMsg.Mix.AudioCachePathMgr", "line count:%s", objArr);
                bufferedWriter.flush();
                bufferedWriter.close();
            } catch (IOException e16) {
                int i18 = uk.b.f373543a;
                m2.n("MicroMsg.Mix.AudioCachePathMgr", e16, "asyncRead", new Object[0]);
            }
            m2.j("MicroMsg.Mix.AudioCachePathMgr", "save end", null);
        }
    }

    @Override // mk.e
    public void end() {
    }
}
