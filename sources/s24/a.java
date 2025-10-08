package s24;

import com.tencent.mm.autogen.events.VoiceReminderDeleteRecordMessageEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws IOException {
        String str = ((VoiceReminderDeleteRecordMessageEvent) iEvent).f52279g.f213889a;
        if (str != null) {
            String strB = q24.r.b(str, false);
            if (!x8.K0(strB)) {
                q24.l.fa().e(strB);
            }
            HashMap map = (HashMap) q24.l.fa().f332677e;
            q24.i iVar = (q24.i) map.get(str);
            if (iVar != null) {
                RandomAccessFile randomAccessFile = iVar.f332696a;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                        iVar.f332696a = null;
                    } catch (IOException unused) {
                    }
                }
                map.remove(str);
            }
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a()) {
                z2VarO.f199952a.e(z2VarO.f199953b);
            }
        }
        return false;
    }
}
