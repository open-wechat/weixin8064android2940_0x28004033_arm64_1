package ow2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import gl.i5;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class k extends l0 {

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f322754g = {l0.getCreateSQLs(e.f322745t, "GameLifeSessionInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f322755d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f322756e;

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f322757f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(i0 db6) {
        super(db6, e.f322745t, "GameLifeSessionInfo", i5.f250071i);
        o.g(db6, "db");
        e0 e0Var = e.f322745t;
        this.f322755d = db6;
        this.f322756e = new ConcurrentHashMap();
        this.f322757f = new ConcurrentHashMap();
    }

    public final void G0(String sessionId, String selfUsername, String talker, ew2.c cVar) {
        o.g(sessionId, "sessionId");
        o.g(selfUsername, "selfUsername");
        o.g(talker, "talker");
        e eVar = new e();
        eVar.field_sessionId = sessionId;
        eVar.field_talker = talker;
        eVar.field_selfUserName = selfUsername;
        eVar.field_extInfo = cVar;
        StringBuilder sb6 = new StringBuilder("[replaceSessionInfo] sessionId=");
        sb6.append(sessionId);
        sb6.append(", talker=");
        sb6.append(talker);
        sb6.append(", selfUsername=");
        sb6.append(eVar.field_selfUserName);
        sb6.append(" extInfo:");
        ew2.c cVar2 = eVar.field_extInfo;
        sb6.append(cVar2 != null ? Long.valueOf(cVar2.f224370e) : null);
        sb6.append('/');
        ew2.c cVar3 = eVar.field_extInfo;
        sb6.append(cVar3 != null ? Long.valueOf(cVar3.f224369d) : null);
        m2.j("GameLife.GameLifeSessionInfoStorage", sb6.toString(), null);
        this.f322757f.put(sessionId, eVar);
        this.f322756e.put(O0(selfUsername, talker), eVar);
        replace(eVar);
    }

    public final String O0(String str, String str2) {
        return str + '_' + str2;
    }

    public final e x0(String str) {
        if (str == null || str.length() == 0) {
            return new e();
        }
        ConcurrentHashMap concurrentHashMap = this.f322757f;
        e eVar = (e) concurrentHashMap.get(str);
        if (eVar != null) {
            return eVar;
        }
        Cursor cursorJ = this.f322755d.j("select * , rowid from GameLifeSessionInfo where sessionId = '" + str + "' ", null);
        e eVar2 = new e();
        eVar2.field_sessionId = str;
        if (cursorJ != null) {
            if (cursorJ.moveToFirst()) {
                eVar2.convertFrom(cursorJ);
            }
            cursorJ.close();
        }
        if (eVar2.systemRowid > 0) {
            concurrentHashMap.put(str, eVar2);
            ConcurrentHashMap concurrentHashMap2 = this.f322756e;
            String field_selfUserName = eVar2.field_selfUserName;
            o.f(field_selfUserName, "field_selfUserName");
            String field_talker = eVar2.field_talker;
            o.f(field_talker, "field_talker");
            concurrentHashMap2.put(O0(field_selfUserName, field_talker), eVar2);
        }
        return eVar2;
    }
}
