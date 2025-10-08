package um;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import nt0.kc;

/* loaded from: classes7.dex */
public final class q0 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ w0 f374211d;

    public q0(w0 w0Var) {
        this.f374211d = w0Var;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        if (i16 == -21005) {
            m2.j("MicroMsg.SelectWxChatRoomAddMemberUIC", "ERR_CNDCOM_MEDIA_IS_UPLOADING cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
            return 0;
        }
        w0 w0Var = this.f374211d;
        if (gVar == null || gVar.field_retCode != 0) {
            if (gVar != null) {
                m2.s("MicroMsg.SelectWxChatRoomAddMemberUIC", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                w0Var.L3(gVar.field_retCode, "cdn ret error", "");
                return 0;
            }
            if (i16 == 0) {
                m2.j("MicroMsg.SelectWxChatRoomAddMemberUIC", "on process, cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                return 0;
            }
            m2.s("MicroMsg.SelectWxChatRoomAddMemberUIC", "start error!; cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
            w0Var.L3(0, "cdn start error", "");
            return 0;
        }
        j0 j0Var = (j0) w0Var.f374241v.get(str);
        if (j0Var == null || !j0Var.f374192b) {
            w0Var.f374234o = gVar;
            w0Var.f374231i = false;
        } else {
            w0Var.f374238s = gVar;
            w0Var.f374235p = false;
        }
        kotlin.jvm.internal.o.d(j0Var);
        m2.j("MicroMsg.SelectWxChatRoomAddMemberUIC", "sceneResult.field_retCode == 0 cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s] result:%s", str, Integer.valueOf(i16), fVar, gVar, Boolean.valueOf(w6.h(j0Var.f374191a)));
        w0Var.M3();
        cp3.a aVarA = cp3.a.a();
        long jA = kc.a();
        long j16 = aVarA.f205214f;
        if (jA > j16) {
            aVarA.f205209a.f57454s = jA - j16;
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(inbuf, "inbuf");
        return new byte[0];
    }
}
