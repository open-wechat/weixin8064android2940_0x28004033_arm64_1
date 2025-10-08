package xq2;

import android.app.Activity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mega_video.MegaVideoFeedInfo;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MegaVideoFeedInfo f426996d;

    /* renamed from: e */
    public final /* synthetic */ String f426997e;

    /* renamed from: f */
    public final /* synthetic */ p f426998f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MegaVideoFeedInfo megaVideoFeedInfo, String str, p pVar) {
        super(0);
        this.f426996d = megaVideoFeedInfo;
        this.f426997e = str;
        this.f426998f = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem finderItemA = sq2.i.a(this.f426996d);
        if (finderItemA == null) {
            m2.s("MicroMsg.LVFinderPlugin", "reportBulletComment finderItem is null", null);
        } else {
            String str = this.f426997e;
            Long lH = wk5.h0.h(str);
            if (lH == null) {
                m2.s("MicroMsg.LVFinderPlugin", "reportBulletComment bulletId[" + str + "] is null", null);
            } else {
                Activity activity = this.f426998f.f427036f;
                if (activity != null) {
                    c52.b.f19625a.e(activity, finderItemA.getId(), lH.longValue());
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
