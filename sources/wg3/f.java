package wg3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import sn0.g0;

/* loaded from: classes.dex */
public class f implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        i8 i8VarCh;
        Bundle bundle = (Bundle) obj;
        long j16 = bundle.getLong("msgid", 0L);
        String strJ = "";
        String string = bundle.getString("talker", "");
        m2.j("MicroMsg.GetMailMsgTask", "get mail msg %d", Long.valueOf(j16));
        if (j16 != 0 && (i8VarCh = g0.ch(string, j16)) != null) {
            strJ = i8VarCh.j();
        }
        rVar.a(new IPCString(strJ));
    }
}
