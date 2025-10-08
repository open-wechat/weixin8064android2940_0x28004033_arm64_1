package kq;

import bq.z;
import bv4.n0;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import nt0.w1;

/* loaded from: classes10.dex */
public final class f implements bq.w {

    /* renamed from: a */
    public final /* synthetic */ h f293512a;

    /* renamed from: b */
    public final /* synthetic */ long f293513b;

    public f(h hVar, long j16) {
        this.f293512a = hVar;
        this.f293513b = j16;
    }

    public void a(int i16, String str, String str2) {
        boolean z16;
        h hVar = this.f293512a;
        m2.j(hVar.f293517g, "uploadCallback: " + i16 + ", " + str, null);
        boolean z17 = x8.f182599a;
        hVar.f293519i = System.currentTimeMillis() - this.f293513b;
        if (i16 == 0) {
            EmojiInfo emojiInfo = hVar.f293516f;
            EmojiCaptureReporter.b(20, hVar.f293518h, 0L, 0L, 0L, 0L, hVar.f293519i, 0, 0, emojiInfo.field_captureScene);
            g0.INSTANCE.c(10431, 7, emojiInfo.getMd5(), emojiInfo.field_designerID, emojiInfo.field_groupId, 0, 0, Integer.valueOf(emojiInfo.field_size), w1.s(), emojiInfo.field_activityid);
            if (!hVar.f293520m || z.b()) {
                hVar.b(pj0.u.f327774f);
                e.f293510a.a(hVar.f293518h, true, str);
                return;
            } else {
                m2.s(hVar.f293517g, "upload wxam but not decode, load gif", null);
                new xp.l(emojiInfo, new xp.m(emojiInfo, new g(hVar, str)));
                return;
            }
        }
        EmojiInfo emojiInfo2 = hVar.f293516f;
        emojiInfo2.getClass();
        emojiInfo2.field_captureStatus = 4;
        int i17 = emojiInfo2.field_captureScene;
        long j16 = hVar.f293518h;
        switch (i16) {
            case 1:
                z16 = true;
                EmojiCaptureReporter.f(j16, 1, i17);
                emojiInfo2.field_captureUploadErrCode = 5;
                break;
            case 2:
                z16 = true;
                EmojiCaptureReporter.f(j16, 2, i17);
                emojiInfo2.field_captureUploadErrCode = 8;
                break;
            case 3:
            default:
                z16 = true;
                EmojiCaptureReporter.f(j16, 3, i17);
                emojiInfo2.field_captureUploadErrCode = 6;
                break;
            case 4:
                z16 = true;
                EmojiCaptureReporter.f(j16, 5, i17);
                emojiInfo2.field_captureUploadErrCode = 4;
                break;
            case 5:
                EmojiCaptureReporter.f(j16, 7, i17);
                z16 = true;
                emojiInfo2.field_captureUploadErrCode = 1;
                break;
            case 6:
                EmojiCaptureReporter.f(j16, 8, i17);
                emojiInfo2.field_captureUploadErrCode = 2;
                z16 = true;
                break;
            case 7:
                EmojiCaptureReporter.f(j16, 9, i17);
                emojiInfo2.field_captureUploadErrCode = 3;
                z16 = true;
                break;
            case 8:
                EmojiCaptureReporter.f(j16, 6, i17);
                emojiInfo2.field_captureUploadErrCode = 9;
                z16 = true;
                break;
            case 9:
                EmojiCaptureReporter.f(j16, 10, i17);
                emojiInfo2.field_captureUploadErrCode = 10;
                z16 = true;
                break;
            case 10:
                EmojiCaptureReporter.f(j16, 4, i17);
                emojiInfo2.field_captureUploadErrCode = 7;
                z16 = true;
                break;
            case 11:
                EmojiCaptureReporter.f(j16, 3, i17);
                emojiInfo2.field_captureUploadErrCode = 10;
                z16 = true;
                break;
        }
        bq.t.g().m(z16);
        ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().F3(emojiInfo2);
        e.f293510a.a(j16, false, null);
        hVar.b(pj0.u.f327775g);
    }
}
