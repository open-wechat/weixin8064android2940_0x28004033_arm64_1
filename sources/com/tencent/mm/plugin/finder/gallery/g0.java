package com.tencent.mm.plugin.finder.gallery;

import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.List;

/* loaded from: classes2.dex */
public final class g0 extends m {

    /* renamed from: c, reason: collision with root package name */
    public BaseFinderFeed f105532c;

    /* renamed from: d, reason: collision with root package name */
    public int f105533d;

    /* renamed from: e, reason: collision with root package name */
    public FinderObject f105534e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(a data) {
        super(data);
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public c75.s a(int i16) {
        return !k() ? new c75.s() { // from class: com.tencent.mm.plugin.finder.gallery.FinderGallerySnsCoverConfig$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 2) {
                    return new p52.a();
                }
                if (type == 4 || type == 9) {
                    return new p52.a();
                }
                j42.k.a("FinderStaggeredConfig", type);
                return new l2();
            }
        } : new FinderGalleryDefaultConfig$buildItemCoverts$1(this);
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public boolean b() {
        return k();
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public boolean d() {
        return !k();
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public m2 e(int i16) {
        return !k() ? new f0() : new l();
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public RecyclerView.LayoutManager f(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (k()) {
            return super.f(context, i16);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 3);
        gridLayoutManager.setItemPrefetchEnabled(true);
        return gridLayoutManager;
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public int g() {
        return CodecError.CONFIG_SURFACE_NULL;
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public void h(MMActivity activity, int i16, int i17, Intent intent, c curActivity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(curActivity, "curActivity");
        if (intent != null) {
            this.f105533d = intent.getIntExtra("TAB_TYPE", 0);
        }
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("SELECT_OBJECT") : null;
        if (byteArrayExtra != null) {
            FinderObject finderObject = new FinderObject();
            finderObject.parseFrom(byteArrayExtra);
            this.f105534e = finderObject;
        }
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
        this.f105532c = feed;
        Intent intent = new Intent();
        this.f105533d = i16;
        intent.putExtra("SELECT_OBJECT", feed.getFeedObject().getFeedObject().toByteArray());
        ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).aa(activity, intent, CodecError.CONFIG_SURFACE_NULL);
    }

    public final boolean l(int i16, int i17, MMActivity mMActivity, boolean z16) {
        BaseFinderFeed baseFinderFeed = this.f105532c;
        FinderObject feedObject = this.f105534e;
        if (feedObject == null) {
            feedObject = baseFinderFeed != null ? baseFinderFeed.getFeedObject().getFeedObject() : null;
        }
        b0 b0Var = b0.f105516a;
        if (i16 != 10003 || i17 != -1 || feedObject == null) {
            if (i16 != 10003) {
                return false;
            }
            if (z16) {
                b0Var.g(feedObject != null ? feedObject.getId() : 0L);
                return false;
            }
            b0Var.e(feedObject != null ? feedObject.getId() : 0L);
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("SELECT_OBJECT", feedObject.toByteArray());
        intent.putExtra("SELECT_TAB_TYPE", this.f105533d);
        mMActivity.setResult(-1, intent);
        mMActivity.finish();
        if (z16) {
            b0Var.f(feedObject.getId());
            return true;
        }
        b0Var.c(feedObject.getId());
        return true;
    }
}
