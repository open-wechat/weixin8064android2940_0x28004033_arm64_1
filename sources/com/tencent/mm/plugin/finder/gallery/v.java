package com.tencent.mm.plugin.finder.gallery;

import android.content.Intent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import java.util.List;

/* loaded from: classes2.dex */
public final class v extends m {

    /* renamed from: c, reason: collision with root package name */
    public BaseFinderFeed f105579c;

    /* renamed from: d, reason: collision with root package name */
    public FinderObject f105580d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a data) {
        super(data);
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public boolean d() {
        return !k();
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public int g() {
        return 10006;
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public void h(MMActivity activity, int i16, int i17, Intent intent, c curActivity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(curActivity, "curActivity");
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("SELECT_OBJECT") : null;
        if (byteArrayExtra != null) {
            FinderObject finderObject = new FinderObject();
            finderObject.parseFrom(byteArrayExtra);
            this.f105580d = finderObject;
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
    public void i(MMActivity activity, int i16, BaseFinderFeed feed, List dataList, com.tencent.mm.protobuf.g gVar, boolean z16) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f105579c = feed;
        Intent intent = new Intent();
        intent.putExtra("SELECT_OBJECT", feed.getFeedObject().getFeedObject().toByteArray());
        intent.setClassName(activity, "com.tencent.mm.plugin.masssend.ui.MassSendSelectPreviewFinderActivity");
        activity.startActivityForResult(intent, 10006);
    }

    public final boolean l(int i16, int i17, MMActivity mMActivity, boolean z16) {
        BaseFinderFeed baseFinderFeed = this.f105579c;
        FinderObject feedObject = this.f105580d;
        if (feedObject == null) {
            feedObject = baseFinderFeed != null ? baseFinderFeed.getFeedObject().getFeedObject() : null;
        }
        if (i16 != 10006 || i17 != -1 || feedObject == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("SELECT_OBJECT", feedObject.toByteArray());
        mMActivity.setResult(-1, intent);
        mMActivity.finish();
        return true;
    }
}
