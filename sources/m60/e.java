package m60;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import dl.s2;
import ed3.h;

/* loaded from: classes.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
        s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
        if (s2Var.f214046a != 96) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(s2Var.f214047b);
        s2 s2Var2 = checkResUpdateCacheFileEvent.f51400g;
        m2.j("MicroMsg.PluginNotification", " ringtone update coming. subtype: %d, file path: %s, file version: %d", numValueOf, s2Var2.f214048c, Integer.valueOf(s2Var2.f214049d));
        int i16 = s2Var2.f214047b;
        if (i16 != 1) {
            m2.e("MicroMsg.PluginNotification", "sub type can't be handled!, subtype:%d", Integer.valueOf(i16));
            return false;
        }
        z7 z7VarA = z7.a(s2Var2.f214048c);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            m2.e("MicroMsg.PluginNotification", "file not exits :%s", s2Var2.f214048c);
            return false;
        }
        String strQ = w6.q(s2Var2.f214048c);
        if (TextUtils.isEmpty(strQ)) {
            m2.e("MicroMsg.PluginNotification", "current_file_md5 is empty", null);
            return false;
        }
        if (!strQ.equals(s2Var2.f214051f)) {
            m2.e("MicroMsg.PluginNotification", "md5 is diff, current md5:%s, original md5:%s", strQ, s2Var2.f214051f);
            return false;
        }
        m2.j("MicroMsg.PluginNotification", "md5 is same, current md5:%s, original md5:%s", strQ, s2Var2.f214051f);
        h.aa(s2Var2.f214048c);
        return true;
    }
}
