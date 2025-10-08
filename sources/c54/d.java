package c54;

import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import g64.g;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import nt0.kc;
import y44.n;

/* loaded from: classes9.dex */
public final class d extends l0 {

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f19701g = {l0.getCreateSQLs(n.F, "TextStatusSessionInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f19702d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f19703e;

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f19704f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i0 db6) {
        super(db6, n.F, "TextStatusSessionInfo", g.f236391r);
        o.g(db6, "db");
        e0 e0Var = n.F;
        this.f19702d = db6;
        this.f19703e = new ConcurrentHashMap();
        this.f19704f = new ConcurrentHashMap();
    }

    public final void G0(String sessionId, String talker, int i16, int i17, int i18, int i19, String senderUserName) {
        o.g(sessionId, "sessionId");
        o.g(talker, "talker");
        o.g(senderUserName, "senderUserName");
        n nVar = new n();
        nVar.field_sessionId = sessionId;
        nVar.field_talker = talker;
        nVar.field_type = i16;
        nVar.field_updateTime = kc.c();
        nVar.field_selfUsername = tf1.a.a();
        nVar.field_actionPermission = i17;
        nVar.field_rejectMsg = i18;
        nVar.field_disableSendMsg = i19;
        nVar.field_senderUserName = senderUserName;
        SystemClock.uptimeMillis();
        boolean zReplace = replace(nVar, false);
        if (zReplace) {
            this.f19703e.remove(nVar.field_talker + '_' + nVar.field_senderUserName);
            this.f19704f.remove(sessionId);
            doNotify(nVar.field_sessionId);
        }
        m2.j("MicroMsg.TextStatus.TextStatusSessionInfoStorage", "[replaceSessionInfo]  ret=" + zReplace + ", sessionId=" + sessionId + ", talker=" + talker + ", actionPermission=" + i17 + ", type=" + i16, null);
    }

    public final n x0(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (str == null || str.length() == 0) {
            return new n();
        }
        ConcurrentHashMap concurrentHashMap = this.f19704f;
        n nVar = (n) concurrentHashMap.get(str);
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n();
        Cursor cursorJ = this.f19702d.j("select * , rowid from TextStatusSessionInfo where sessionId = '" + str + "' ", null);
        try {
            if (cursorJ.moveToFirst()) {
                nVar2.convertFrom(cursorJ);
            }
            ai5.b.a(cursorJ, null);
            if (nVar2.systemRowid > 0) {
                concurrentHashMap.put(str, nVar2);
                ConcurrentHashMap concurrentHashMap2 = this.f19703e;
                String field_talker = nVar2.field_talker;
                o.f(field_talker, "field_talker");
                String field_senderUserName = nVar2.field_senderUserName;
                o.f(field_senderUserName, "field_senderUserName");
                concurrentHashMap2.put(field_talker + '_' + field_senderUserName, nVar2);
            }
            return nVar2;
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(cursorJ, th6);
                throw th7;
            }
        }
    }
}
