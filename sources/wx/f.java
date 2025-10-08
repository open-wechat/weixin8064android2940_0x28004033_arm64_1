package wx;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class f extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f417807e = {l0.getCreateSQLs(e.f417806x, "EcsGiftMsgRecord")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f417808d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i0 db6) {
        super(db6, e.f417806x, "EcsGiftMsgRecord", null);
        o.g(db6, "db");
        e0 e0Var = e.f417806x;
        this.f417808d = db6;
    }

    public final boolean G0(String giftMsgId, long j16, String talker, boolean z16, String appMsgSign) {
        o.g(giftMsgId, "giftMsgId");
        o.g(talker, "talker");
        o.g(appMsgSign, "appMsgSign");
        e eVar = new e();
        eVar.field_giftMsgId = giftMsgId;
        eVar.field_msgLocalId = j16;
        eVar.field_talkerUserName = talker;
        eVar.field_hasMsgClicked = z16;
        eVar.field_appMsgSign = appMsgSign;
        boolean zInsert = insert(eVar);
        m2.j("MicroMsg.EcsGiftMsgRecordStorage", "insert giftMsgId:" + giftMsgId + " msgLocalId:" + j16 + " talker: " + talker + ", appMsgSign: " + appMsgSign + ", ret:" + zInsert, null);
        return zInsert;
    }

    public final boolean O0(String giftMsgId) {
        o.g(giftMsgId, "giftMsgId");
        e eVar = new e();
        eVar.field_giftMsgId = giftMsgId;
        boolean z16 = get(eVar, new String[0]);
        m2.j("MicroMsg.EcsGiftMsgRecordStorage", "recordExist giftMsgId:" + giftMsgId + " had:" + z16, null);
        return z16;
    }

    public final boolean R0(String giftMsgId, boolean z16) {
        o.g(giftMsgId, "giftMsgId");
        String str = "UPDATE EcsGiftMsgRecord SET hasMsgClicked=" + (z16 ? 1 : 0) + " WHERE giftMsgId='" + giftMsgId + '\'';
        boolean zExecSQL = execSQL("EcsGiftMsgRecord", str);
        m2.j("MicroMsg.EcsGiftMsgRecordStorage", "updateHasMsgClicked giftMsgId:" + giftMsgId + " hasMsgClicked:" + z16 + " ret:" + zExecSQL + " sql:" + str, null);
        return zExecSQL;
    }

    public final e x0(String giftMsgId) {
        o.g(giftMsgId, "giftMsgId");
        e eVar = new e();
        eVar.field_giftMsgId = giftMsgId;
        get(eVar, new String[0]);
        return eVar;
    }
}
