package my3;

import com.tencent.mm.plugin.sns.config.RCSnsCmtBrowseEmoticonInternal;
import com.tencent.mm.plugin.sns.config.RCSnsCmtBrowseEmoticonWechat;
import com.tencent.mm.plugin.sns.config.RCSnsCmtBrowseImgInternal;
import com.tencent.mm.plugin.sns.config.RCSnsCmtBrowseImgWechat;
import com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonInternal;
import com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonWechat;
import com.tencent.mm.plugin.sns.config.RCSnsCmtSendImgInternal;
import com.tencent.mm.plugin.sns.config.RCSnsCmtSendImgWechat;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.b2;
import qy1.d;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f307780a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f307781b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f307782c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f307783d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f307784e;

    /* renamed from: f, reason: collision with root package name */
    public static long f307785f;

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("canBrowseCmtImgOrEmoticon", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
        boolean z16 = true;
        if (!b()) {
            SnsMethodCalculate.markStartTimeMs("canBrowseCmtImg", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
            boolean z17 = f307783d || f307784e;
            SnsMethodCalculate.markEndTimeMs("canBrowseCmtImg", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
            if (!z17) {
                z16 = false;
            }
        }
        SnsMethodCalculate.markEndTimeMs("canBrowseCmtImgOrEmoticon", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
        return z16;
    }

    public final boolean b() {
        SnsMethodCalculate.markStartTimeMs("canBrowseEmoticon", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
        c();
        boolean z16 = f307781b || f307782c;
        SnsMethodCalculate.markEndTimeMs("canBrowseEmoticon", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
        return z16;
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("checkUpdateConfig", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f307785f >= 600000) {
            boolean zX = b2.X();
            f307785f = jCurrentTimeMillis;
            f307781b = d.g().c(zX ? new RCSnsCmtSendEmoticonWechat() : new RCSnsCmtSendEmoticonInternal()) == 1;
            f307782c = d.g().c(zX ? new RCSnsCmtBrowseEmoticonWechat() : new RCSnsCmtBrowseEmoticonInternal()) == 1;
            f307783d = d.g().c(zX ? new RCSnsCmtSendImgWechat() : new RCSnsCmtSendImgInternal()) == 1;
            f307784e = d.g().c(zX ? new RCSnsCmtBrowseImgWechat() : new RCSnsCmtBrowseImgInternal()) == 1;
            m2.j("MicroMsg.SnsCmtEmoticonConfig", "checkUpdateConfig is time to update canSendEmoticon: " + f307781b + " canBrowseEmoticon: " + f307782c + " canSendCmtImg: " + f307783d + " canBrowseCmtImg: " + f307784e, null);
        }
        SnsMethodCalculate.markEndTimeMs("checkUpdateConfig", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
    }
}
