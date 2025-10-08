package xp;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class d implements i {

    /* renamed from: a, reason: collision with root package name */
    public j f425751a;

    /* renamed from: b, reason: collision with root package name */
    public di5.l f425752b;

    /* renamed from: c, reason: collision with root package name */
    public long f425753c;

    /* renamed from: d, reason: collision with root package name */
    public int f425754d;

    /* renamed from: e, reason: collision with root package name */
    public int f425755e;

    /* renamed from: f, reason: collision with root package name */
    public final c f425756f = new c(this);

    @Override // xp.i
    public void a(j fetcherConfig, di5.l lVar) {
        o.g(fetcherConfig, "fetcherConfig");
        this.f425751a = fetcherConfig;
        this.f425752b = lVar;
        String str = fetcherConfig.f425765c;
        r6 r6VarR = new r6(str).r();
        if (r6VarR != null) {
            r6VarR.H();
        }
        this.f425754d = fetcherConfig.f425767e == 2 ? CdnLogic.kMediaTypeEmojiWXAM : CdnLogic.kMediaTypeEmojiNormal;
        boolean z16 = x8.f182599a;
        this.f425753c = System.currentTimeMillis();
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.queueTimeoutSeconds = 60;
        c2CDownloadRequest.transforTimeoutSeconds = 60;
        c2CDownloadRequest.taskStartTime = this.f425753c;
        c2CDownloadRequest.fileType = this.f425754d;
        StringBuilder sb6 = new StringBuilder("downemoji_");
        EmojiInfo emojiInfo = fetcherConfig.f425763a;
        sb6.append(emojiInfo.getMd5());
        c2CDownloadRequest.fileKey = sb6.toString();
        String str2 = fetcherConfig.f425764b;
        c2CDownloadRequest.url = str2;
        c2CDownloadRequest.setSavePath(str);
        this.f425755e = CdnLogic.startHttpsDownload(c2CDownloadRequest, this.f425756f);
        m2.j("MicroMsg.EmojiCdnHttpsFetcher", "fetch: start " + emojiInfo.getMd5() + ' ' + this.f425755e + ", url:" + str2 + ", path:" + str + " [" + w6.i(str, true) + ']', null);
        nt1.f.a(20L, 1L);
        j jVar = this.f425751a;
        if (jVar != null) {
            int i16 = jVar.f425767e;
            if (i16 == 0) {
                nt1.f.a(1L, 1L);
            } else if (i16 == 1) {
                nt1.f.a(6L, 1L);
            } else if (i16 == 2) {
                nt1.f.a(10L, 1L);
            }
        }
        if (this.f425755e != 0) {
            di5.l lVar2 = this.f425752b;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.FALSE);
            }
            b(false);
        }
    }

    public final void b(boolean z16) {
        j jVar = this.f425751a;
        if (jVar != null) {
            if (z16) {
                nt1.f.a(21L, 1L);
                nt1.f.a(2L, 1L);
                return;
            }
            nt1.f.a(22L, 1L);
            nt1.f.a(3L, 1L);
            EmojiInfo emojiInfo = jVar.f425763a;
            int i16 = jVar.f425767e;
            if (i16 == 0) {
                nt1.f.b(emojiInfo.getMd5(), 4, 1, 1, emojiInfo.field_groupId, 1, emojiInfo.field_designerID);
            } else if (i16 == 1) {
                nt1.f.b(emojiInfo.getMd5(), 2, 1, 1, emojiInfo.field_groupId, 1, emojiInfo.field_designerID);
            } else {
                if (i16 != 2) {
                    return;
                }
                nt1.f.b(emojiInfo.getMd5(), 4, 1, 1, emojiInfo.field_groupId, 1, emojiInfo.field_designerID);
            }
        }
    }
}
