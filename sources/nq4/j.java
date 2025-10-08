package nq4;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.KBInvokeWechatStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes14.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f313378a = new j();

    public static void a(j jVar, long j16, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            num = -1;
        }
        if ((i16 & 4) != 0) {
            str = "";
        }
        if ((i16 & 8) != 0) {
            str2 = "";
        }
        if ((i16 & 16) != 0) {
            str3 = "";
        }
        if ((i16 & 32) != 0) {
            str4 = "";
        }
        if ((i16 & 64) != 0) {
            str5 = "";
        }
        if ((i16 & 128) != 0) {
            str6 = "";
        }
        if ((i16 & 256) != 0) {
            str7 = "";
        }
        if ((i16 & 512) != 0) {
            str8 = "";
        }
        jVar.getClass();
        KBInvokeWechatStruct kBInvokeWechatStruct = new KBInvokeWechatStruct();
        kBInvokeWechatStruct.f55699d = j16;
        kBInvokeWechatStruct.f55700e = kBInvokeWechatStruct.b("ContentTitle", str, true);
        kBInvokeWechatStruct.f55701f = kBInvokeWechatStruct.b("AppID", str2, true);
        kBInvokeWechatStruct.f55702g = kBInvokeWechatStruct.b("SongID", str3, true);
        kBInvokeWechatStruct.f55703h = kBInvokeWechatStruct.b("EmojiMd5", str4, true);
        kBInvokeWechatStruct.f55704i = kBInvokeWechatStruct.b("EmojiProductID", str5, true);
        kBInvokeWechatStruct.f55705j = kBInvokeWechatStruct.b("SongName", str6, true);
        kBInvokeWechatStruct.f55706k = kBInvokeWechatStruct.b("ToUsername", str7, true);
        kBInvokeWechatStruct.f55707l = num != null ? num.intValue() : 0L;
        kBInvokeWechatStruct.f55708m = kBInvokeWechatStruct.b("imageUrl", str8, true);
        kBInvokeWechatStruct.k();
        f313378a.b(kBInvokeWechatStruct);
    }

    public final void b(ql3.a aVar) {
        String strN = aVar.n();
        o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.WxImeReport", "report%s %s", Integer.valueOf(aVar.g()), i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
