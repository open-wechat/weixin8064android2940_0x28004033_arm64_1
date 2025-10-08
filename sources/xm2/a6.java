package xm2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import java.util.HashSet;

/* loaded from: classes14.dex */
public final class a6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderThumbPlayerProxy f424809d;

    /* renamed from: e */
    public final /* synthetic */ int f424810e;

    /* renamed from: f */
    public final /* synthetic */ String f424811f;

    /* renamed from: g */
    public final /* synthetic */ dm.g f424812g;

    /* renamed from: h */
    public final /* synthetic */ b6 f424813h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(FinderThumbPlayerProxy finderThumbPlayerProxy, int i16, String str, dm.g gVar, b6 b6Var) {
        super(0);
        this.f424809d = finderThumbPlayerProxy;
        this.f424810e = i16;
        this.f424811f = str;
        this.f424812g = gVar;
        this.f424813h = b6Var;
    }

    @Override // di5.a
    public Object invoke() {
        FeedData feedData;
        HashSet hashSet = FinderThumbPlayerProxy.R1;
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424809d;
        finderThumbPlayerProxy.g0(null);
        b6 b6Var = this.f424813h;
        int i16 = this.f424810e;
        if (i16 != -10012) {
            dm.g gVar = this.f424812g;
            if (i16 != 0) {
                dl2.w wVar = dl2.w.f214876a;
                ha mediaSource = finderThumbPlayerProxy.getMediaSource();
                long feedId = (mediaSource == null || (feedData = mediaSource.f424940f) == null) ? -1L : feedData.getFeedId();
                String str = this.f424811f;
                String string = b6Var.f424832e.f424939e.e().getString(9);
                if (string == null) {
                    string = "";
                }
                ha haVar = b6Var.f424832e;
                String str2 = haVar.f424935a;
                String str3 = str2 == null ? "" : str2;
                oe2.s4 s4Var = haVar.f424939e;
                dl2.w.h(wVar, feedId, str, string, str3, s4Var.b(), s4Var.g(), s4Var.c(), 0L, 0L, -1, s4Var.e().getInteger(3), "", "", s4Var.d(), false, 16384, null);
                oa downloadCallback = finderThumbPlayerProxy.getDownloadCallback();
                if (downloadCallback != null) {
                    downloadCallback.D(i16, s4Var, gVar);
                }
            } else {
                dl2.w wVar2 = dl2.w.f214876a;
                String str4 = this.f424811f;
                long j16 = gVar.field_fileLength;
                wVar2.n(str4, j16, j16, 3);
                oa downloadCallback2 = finderThumbPlayerProxy.getDownloadCallback();
                if (downloadCallback2 != null) {
                    downloadCallback2.D(i16, b6Var.f424832e.f424939e, gVar);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.onFinish mediaId=" + this.f424811f + " ret=" + i16 + " restart downloader.", null);
            FinderThumbPlayerProxy.d0(finderThumbPlayerProxy, null, 1, null);
        }
        b6Var.b();
        b6Var.c(false);
        return oh5.f0.f319900a;
    }
}
