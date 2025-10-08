package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import oh5.f0;

/* loaded from: classes4.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f20243d;

    /* renamed from: e */
    public final /* synthetic */ String f20244e;

    /* renamed from: f */
    public final /* synthetic */ int f20245f;

    /* renamed from: g */
    public final /* synthetic */ boolean f20246g;

    /* renamed from: h */
    public final /* synthetic */ boolean f20247h;

    /* renamed from: i */
    public final /* synthetic */ int f20248i;

    /* renamed from: m */
    public final /* synthetic */ String f20249m;

    /* renamed from: n */
    public final /* synthetic */ long f20250n;

    /* renamed from: o */
    public final /* synthetic */ int f20251o;

    /* renamed from: p */
    public final /* synthetic */ int f20252p;

    /* renamed from: q */
    public final /* synthetic */ boolean f20253q;

    /* renamed from: r */
    public final /* synthetic */ int f20254r;

    /* renamed from: s */
    public final /* synthetic */ boolean f20255s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, String str2, int i16, boolean z16, boolean z17, int i17, String str3, long j16, int i18, int i19, boolean z18, int i26, boolean z19) {
        super(0);
        this.f20243d = str;
        this.f20244e = str2;
        this.f20245f = i16;
        this.f20246g = z16;
        this.f20247h = z17;
        this.f20248i = i17;
        this.f20249m = str3;
        this.f20250n = j16;
        this.f20251o = i18;
        this.f20252p = i19;
        this.f20253q = z18;
        this.f20254r = i26;
        this.f20255s = z19;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("initStruct >> mediaId: ");
        String str = this.f20243d;
        sb6.append(str);
        sb6.append("\uff0c feedId: ");
        String str2 = this.f20244e;
        sb6.append(str2);
        sb6.append(", wsType: ");
        int i16 = this.f20245f;
        sb6.append(i16);
        sb6.append(", isMine: ");
        boolean z16 = this.f20246g;
        sb6.append(z16);
        sb6.append(", canSwitchSource: ");
        boolean z17 = this.f20247h;
        sb6.append(z17);
        sb6.append(", previewSourceModeResult: ");
        int i17 = this.f20248i;
        sb6.append(i17);
        sb6.append(", previewReqFlag: ");
        sb6.append(this.f20249m);
        sb6.append(", predictStartTimeMS: ");
        long j16 = this.f20250n;
        sb6.append(j16);
        sb6.append(", predictCost: ");
        int i18 = this.f20251o;
        sb6.append(i18);
        sb6.append(", reqFlagReason: ");
        int i19 = this.f20252p;
        sb6.append(i19);
        sb6.append(", ");
        sb6.append(Thread.currentThread().getName());
        m2.j("MicroMsg.SnsVideoDownloadReporter", sb6.toString(), null);
        HashMap map = u.f20289b;
        if (map.containsKey(str)) {
            m2.e("MicroMsg.SnsVideoDownloadReporter", "mediaId is no report " + str, null);
        } else {
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStruct = new MomentsVideoDownloadSourceStruct();
            momentsVideoDownloadSourceStruct.f56343h = 1;
            momentsVideoDownloadSourceStruct.f56342g = z16 ? 1 : 0;
            momentsVideoDownloadSourceStruct.f56339d = momentsVideoDownloadSourceStruct.b("Feed_ItemID", str2, true);
            momentsVideoDownloadSourceStruct.f56340e = momentsVideoDownloadSourceStruct.b("Feed_MediaID", str, true);
            momentsVideoDownloadSourceStruct.f56341f = i16;
            momentsVideoDownloadSourceStruct.f56344i = this.f20253q ? 1 : 0;
            momentsVideoDownloadSourceStruct.f56345j = this.f20254r;
            momentsVideoDownloadSourceStruct.f56346k = this.f20255s ? 1 : 0;
            momentsVideoDownloadSourceStruct.f56347l = z17 ? 1 : 0;
            momentsVideoDownloadSourceStruct.f56348m = i17;
            momentsVideoDownloadSourceStruct.L = j16;
            momentsVideoDownloadSourceStruct.M = i18;
            momentsVideoDownloadSourceStruct.f56358w = i19;
            map.put(str, momentsVideoDownloadSourceStruct);
            m2.j("MicroMsg.SnsVideoDownloadReporter", "initStruct >> add finish " + str, null);
        }
        return f0.f319900a;
    }
}
