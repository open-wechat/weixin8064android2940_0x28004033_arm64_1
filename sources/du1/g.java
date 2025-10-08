package du1;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import rg0.j1;
import wq4.cc;
import wq4.dc;

/* loaded from: classes10.dex */
public class g extends n1 implements l0 {

    /* renamed from: d */
    public u0 f216071d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f216072e;

    /* renamed from: f */
    public final int f216073f;

    /* renamed from: g */
    public final int f216074g;

    /* renamed from: h */
    public final List f216075h;

    /* renamed from: i */
    public final String f216076i;

    /* renamed from: m */
    public final String f216077m;

    public g(int i16, int i17, List list, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new cc();
        lVar.f66575b = new dc();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmbackupemojioperate";
        lVar.f66577d = 698;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f216072e = lVar.a();
        this.f216073f = i16;
        this.f216074g = i17;
        this.f216075h = list;
        this.f216076i = str;
        this.f216077m = UUID.randomUUID().toString() + "_" + System.currentTimeMillis();
    }

    public static y2 K(int i16) {
        return i16 == 0 ? y2.USERINFO_EMOJI_DOWNLOAD_VERSION_KEY_NORMAL_STRING : i16 == 1 ? y2.USERINFO_EMOJI_DOWNLOAD_VERSION_KEY_CAPTURE_STRING : y2.USERINFO_EMOJI_DOWNLOAD_VERSION_KEY_DEFAULT_STRING;
    }

    public static void L() {
        if (TextUtils.isEmpty(j1.u().d().v(y2.USERINFO_EMOJI_DOWNLOAD_VERSION_KEY_NORMAL_STRING, null))) {
            m2.j("MicroMsg.emoji.NetSceneBackupEmojiOperate", "no version key for custom emojis, sync now", null);
            new jq.t(0, null).a();
        }
        if (TextUtils.isEmpty(j1.u().d().v(y2.USERINFO_EMOJI_DOWNLOAD_VERSION_KEY_CAPTURE_STRING, null))) {
            m2.j("MicroMsg.emoji.NetSceneBackupEmojiOperate", "no version key for capture emojis, sync now", null);
            new jq.t(1, null).a();
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216071d = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216072e;
        cc ccVar = (cc) oVar.f66620a.f66594a;
        ccVar.f396297e = this.f216074g;
        ccVar.f396296d = new LinkedList(this.f216075h);
        int i16 = this.f216073f;
        ccVar.f396298f = i16;
        ccVar.f396299g = this.f216076i;
        String strV = j1.u().d().v(K(i16), null);
        ccVar.f396300h = strV;
        String str = this.f216077m;
        ccVar.f396301i = str;
        m2.j("MicroMsg.emoji.NetSceneBackupEmojiOperate", "VersionKey: %s, UpdateVersionKey: %s", strV, str);
        LinkedList linkedList = ccVar.f396296d;
        if (linkedList == null || linkedList.size() <= 0) {
            m2.j("MicroMsg.emoji.NetSceneBackupEmojiOperate", "empty md5 list.", null);
        } else {
            m2.j("MicroMsg.emoji.NetSceneBackupEmojiOperate", "do scene delte md5 list size:%s, versionKey: %s, updateVersionKey: %s", Integer.valueOf(ccVar.f396296d.size()), ccVar.f396300h, str);
            for (int i17 = 0; i17 < ccVar.f396296d.size(); i17++) {
                m2.j("MicroMsg.emoji.NetSceneBackupEmojiOperate", "do scene delte md5:%s", ccVar.f396296d.get(i17));
            }
        }
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 698;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.emoji.NetSceneBackupEmojiOperate", "errType:%d, errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i18 == -434) {
            m2.s("MicroMsg.emoji.NetSceneBackupEmojiOperate", "[cpan] batch backup emoji failed. over size.", null);
            j1.u().d().x(y2.USERINFO_EMOJI_BACKUP_OVERSIZE_BOOLEAN, Boolean.TRUE);
            g0.INSTANCE.idkeyStat(164L, 7L, 1L, false);
        }
        int i19 = this.f216073f;
        int i26 = this.f216074g;
        if (i17 == 0 && i18 == 0) {
            j1.u().d().x(y2.USERINFO_EMOJI_BACKUP_OVERSIZE_BOOLEAN, Boolean.FALSE);
            if (i26 == 1 || i26 == 4) {
                g0.INSTANCE.idkeyStat(164L, 5L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(164L, 8L, 1L, false);
            }
            j1.u().d().x(K(i19), this.f216077m);
        } else {
            if (i26 == 1 || i26 == 4) {
                g0.INSTANCE.idkeyStat(164L, 6L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(164L, 9L, 1L, false);
            }
            if (i18 == -2048) {
                new jq.t(i19, null).a();
            }
        }
        this.f216071d.onSceneEnd(i17, i18, str, this);
    }
}
