package od2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftPreviewView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class g4 extends i4 {

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f318193e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f318194f;

    /* renamed from: g, reason: collision with root package name */
    public final View f318195g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f318196h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f318197i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f318198m;

    /* renamed from: n, reason: collision with root package name */
    public final WeImageView f318199n;

    /* renamed from: o, reason: collision with root package name */
    public final View f318200o;

    /* renamed from: p, reason: collision with root package name */
    public final FinderLiveGiftPreviewView f318201p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f318202q;

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:45:0x01a4
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01d9  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x01af -> B:29:0x01b0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g4(android.view.View r19) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.g4.<init>(android.view.View):void");
    }

    public final void h(String giftId, int i16) {
        kotlin.jvm.internal.o.g(giftId, "giftId");
        com.tencent.mm.sdk.platformtools.m2.j("GiftItemPreview", "start show pag animate", null);
        FinderLiveGiftPreviewView finderLiveGiftPreviewView = this.f318201p;
        ViewGroup.LayoutParams layoutParams = finderLiveGiftPreviewView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.f318265d.getHeight();
        }
        finderLiveGiftPreviewView.b(giftId, i16);
        finderLiveGiftPreviewView.setVisibility(0);
    }
}
