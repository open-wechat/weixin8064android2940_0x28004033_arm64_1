package com.tencent.mm.plugin.finder.gallery;

import android.content.Intent;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import java.util.List;

/* loaded from: classes2.dex */
public final class e0 extends m {

    /* renamed from: c, reason: collision with root package name */
    public BaseFinderFeed f105529c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(a data) {
        super(data);
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public c75.s a(int i16) {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.gallery.FinderGalleryRingToneConfig$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 2) {
                    return new d0(this.this$0);
                }
                if (type == 4 || type == 9) {
                    return new c0(this.this$0);
                }
                j42.k.a("FinderStaggeredConfig", type);
                return new l2();
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public void h(MMActivity activity, int i16, int i17, Intent intent, c curActivity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(curActivity, "curActivity");
        int iOrdinal = curActivity.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                return;
            }
            l(i16, i17, activity, true);
        } else if (!l(i16, i17, activity, false) && i16 == 20000 && i17 == -1) {
            activity.setResult(-1, intent);
            activity.finish();
        }
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public void i(MMActivity activity, int i16, BaseFinderFeed feed, List dataList, com.tencent.mm.protobuf.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        if (feed.getFeedObject().getMediaType() != 4) {
            return;
        }
        this.f105529c = feed;
    }

    public final boolean l(int i16, int i17, MMActivity mMActivity, boolean z16) {
        BaseFinderFeed baseFinderFeed = this.f105529c;
        b0 b0Var = b0.f105516a;
        if (i16 != 10002 || i17 != -1 || baseFinderFeed == null) {
            if (i16 != 10002) {
                return false;
            }
            if (z16) {
                b0Var.g(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L);
                return false;
            }
            b0Var.e(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L);
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("SELECT_OBJECT", baseFinderFeed.getFeedObject().getFeedObject().toByteArray());
        mMActivity.setResult(-1, intent);
        mMActivity.finish();
        if (z16) {
            BaseFinderFeed baseFinderFeed2 = this.f105529c;
            b0Var.f(baseFinderFeed2 != null ? baseFinderFeed2.getItemId() : 0L);
            return true;
        }
        BaseFinderFeed baseFinderFeed3 = this.f105529c;
        b0Var.c(baseFinderFeed3 != null ? baseFinderFeed3.getItemId() : 0L);
        return true;
    }
}
