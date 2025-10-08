package ep4;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.lan_cs.SmartServer$Java2C;
import com.tencent.mm.lan_cs.SmartServer$ServerFileInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import ep4.i;
import hu0.c3;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes7.dex */
public final class i implements dh0.e {

    /* renamed from: a, reason: collision with root package name */
    public static final i f223020a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f223021b = false;

    /* renamed from: c, reason: collision with root package name */
    public static String f223022c = "";

    static {
        final b0 b0Var = b0.f50648d;
        new IListener<LogoutEvent>(b0Var) { // from class: com.tencent.mm.pluginsdk.model.file.FileSmartServerMgr$logoutListener$1
            {
                this.__eventId = 276997888;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LogoutEvent event = (LogoutEvent) iEvent;
                o.g(event, "event");
                m2.j("MicroMsg.FileSmartServerMgr", "LogoutEvent " + event.f51831g.f213154a, null);
                i iVar = i.f223020a;
                SmartServer$Java2C.stopSmartServer();
                f0 f0Var = f0.f319900a;
                i.f223021b = false;
                m2.j("MicroMsg.FileSmartServerMgr", "stop result:" + f0Var, null);
                return false;
            }
        }.alive();
    }

    public final String a(i8 i8Var, com.tencent.mm.pluginsdk.model.app.d dVar) {
        if (i8Var == null || dVar == null) {
            m2.e("MicroMsg.FileSmartServerMgr", "msgInfo is null, or attachInfo is null", null);
            return null;
        }
        e();
        SmartServer$ServerFileInfo smartServer$ServerFileInfo = new SmartServer$ServerFileInfo();
        c3.Ka().getClass();
        smartServer$ServerFileInfo.cryptKey = CdnLogic.createAeskey();
        i iVar = f223020a;
        smartServer$ServerFileInfo.cgi = iVar.b(i8Var);
        smartServer$ServerFileInfo.filePath = w6.i(dVar.field_fileFullPath, false);
        smartServer$ServerFileInfo.idleTimeoutMs = (int) iVar.c();
        smartServer$ServerFileInfo.totalSendTimeoutMs = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_file_lan_send_total_send_timeout_ms, -1);
        smartServer$ServerFileInfo.betweenRequestTimeoutMs = (int) ((oy1.e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_file_lan_send_between_request_timeout_ms, 60000L);
        SmartServer$Java2C.addFileInfo(smartServer$ServerFileInfo);
        String cgi = smartServer$ServerFileInfo.cgi;
        o.f(cgi, "cgi");
        String cryptKey = smartServer$ServerFileInfo.cryptKey;
        o.f(cryptKey, "cryptKey");
        String strD = d(cgi, cryptKey);
        m2.j("MicroMsg.FileSmartServerMgr", "addFileInfo msgInfo:" + i8Var.getMsgId() + " filePath:" + dVar.field_fileFullPath + " url:" + strD + " aesKey:" + x8.G1(smartServer$ServerFileInfo.cryptKey), null);
        return strD;
    }

    public final String b(i8 msgInfo) {
        o.g(msgInfo, "msgInfo");
        if (!f223021b) {
            return "";
        }
        return "/lan_" + msgInfo.V0() + '_' + rg0.m.g() + '_' + msgInfo.getMsgId() + '_' + msgInfo.getCreateTime();
    }

    public final long c() {
        return ((oy1.e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_file_lan_send_idle_timeout_ms, 60000L);
    }

    public final String d(String cgi, String aesKey) {
        o.g(cgi, "cgi");
        o.g(aesKey, "aesKey");
        return f223022c + cgi + ';' + aesKey;
    }

    public final void e() {
        f0 f0Var;
        String string;
        if (f223021b) {
            m2.j("MicroMsg.FileSmartServerMgr", "start no", null);
            return;
        }
        f223021b = false;
        dh0.f.f211486a = this;
        Object[] objArrStartSmartServer = SmartServer$Java2C.startSmartServer();
        if (objArrStartSmartServer != null) {
            Object obj = objArrStartSmartServer[0];
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            boolean z16 = num != null && num.intValue() > 0;
            f223021b = z16;
            if (z16) {
                try {
                    string = a3.f181960a.getString(R.string.cf_, objArrStartSmartServer[1].toString(), objArrStartSmartServer[2].toString());
                    o.d(string);
                } catch (Exception e16) {
                    m2.e("MicroMsg.FileSmartServerMgr", "start " + e16.getClass().getSimpleName() + ' ' + e16.getMessage(), null);
                }
            } else {
                string = "";
            }
            f223022c = string;
            m2.j("MicroMsg.FileSmartServerMgr", "start startServer:" + f223021b + " serverUrl:" + f223022c, null);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.FileSmartServerMgr", "start result is null", null);
        }
        ql3.f.INSTANCE.idkeyStat(1680L, f223021b ? 0L : 1L, 1L, false);
    }
}
