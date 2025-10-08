package oh3;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.Downloads;

/* loaded from: classes7.dex */
public class p1 extends k1 {

    /* renamed from: g */
    public final dm.j f319790g;

    public p1() {
        super(1, Downloads.MAX_RETYR_AFTER);
        this.f319790g = new o1(this);
    }

    public final void c(mh3.y yVar, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgCDNService", "summersafecdn doJob, md5:%s, mediaId:%s, jobType[%d], jobStatus[%s]", yVar.field_dataId, yVar.field_mediaId, Integer.valueOf(yVar.field_type), Integer.valueOf(yVar.field_status));
        if (-1 == yVar.field_status) {
            return;
        }
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_RecordMsgCDNService";
        dm.j jVar = this.f319790g;
        lVar.f214949f = jVar;
        lVar.field_mediaId = yVar.field_mediaId;
        if (2 == yVar.field_type) {
            lVar.f214948e = true;
            lVar.field_priority = 1;
            lVar.field_needStorage = false;
            lVar.field_totalLen = yVar.field_totalLen;
            lVar.field_aesKey = yVar.field_cdnKey;
            lVar.field_fileId = yVar.field_cdnUrl;
            lVar.f214949f = jVar;
            lVar.field_fullpath = yVar.field_path;
            lVar.field_fileType = yVar.field_fileType;
            lVar.field_talker = yVar.field_toUser;
            lVar.field_force_aeskeycdn = false;
            lVar.field_trysafecdn = true;
            lVar.field_enable_hitcheck = z16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgCDNService", "[record] summersafecdn doJob TYPE_UPLOAD addSendTask field_force_aeskeycdn:%b, type[%d], aesKey[%s], fileId[%s], force_aeskeycdn[%b] trysafecdn[%b] enable_hitcheck[%b], mediaId:%s", false, Integer.valueOf(lVar.field_fileType), lVar.field_aesKey, lVar.field_fileId, Boolean.valueOf(lVar.field_force_aeskeycdn), Boolean.valueOf(lVar.field_trysafecdn), Boolean.valueOf(lVar.field_enable_hitcheck), lVar.field_mediaId);
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
            return;
        }
        lVar.f214948e = false;
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_totalLen = yVar.field_totalLen;
        lVar.field_aesKey = yVar.field_cdnKey;
        lVar.field_fileId = yVar.field_cdnUrl;
        lVar.f214949f = jVar;
        lVar.field_fullpath = yVar.field_path + ".temp";
        lVar.field_fileType = yVar.field_fileType;
        if (!x8.K0(yVar.field_tpdataurl)) {
            lVar.field_fileType = 19;
            lVar.field_authKey = yVar.field_tpauthkey;
            lVar.field_aesKey = yVar.field_tpaeskey;
            lVar.f214975z = yVar.field_tpdataurl;
            lVar.field_fileId = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgCDNService", "[record] summersafecdn doJob TYPE_DOWNLOAD addSendTask field_force_aeskeycdn:%b, type[%d], aesKey[%s], fileId[%s], force_aeskeycdn[%b] trysafecdn[%b] enable_hitcheck[%b], mediaId:%s", Boolean.valueOf(lVar.field_force_aeskeycdn), Integer.valueOf(lVar.field_fileType), lVar.field_aesKey, lVar.field_fileId, Boolean.valueOf(lVar.field_force_aeskeycdn), Boolean.valueOf(lVar.field_trysafecdn), Boolean.valueOf(lVar.field_enable_hitcheck), lVar.field_mediaId);
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(lVar);
    }
}
