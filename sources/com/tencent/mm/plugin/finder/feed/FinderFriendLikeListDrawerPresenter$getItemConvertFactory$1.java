package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import kotlin.Metadata;
import wq4.ew2;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/feed/FinderFriendLikeListDrawerPresenter$getItemConvertFactory$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFriendLikeListDrawerPresenter$getItemConvertFactory$1 implements c75.s {
    final /* synthetic */ kb this$0;

    public FinderFriendLikeListDrawerPresenter$getItemConvertFactory$1(kb kbVar) {
        this.this$0 = kbVar;
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) {
        FinderObject feedObject;
        FinderItem finderItem = this.this$0.f101036f;
        long id6 = finderItem != null ? finderItem.getId() : 0L;
        FinderItem finderItem2 = this.this$0.f101036f;
        String objectNonceId = (finderItem2 == null || (feedObject = finderItem2.getFeedObject()) == null) ? null : feedObject.getObjectNonceId();
        com.tencent.mm.plugin.finder.convert.u7 u7Var = new com.tencent.mm.plugin.finder.convert.u7(this.this$0.f101036f);
        ew2 ew2Var = new ew2();
        kb kbVar = this.this$0;
        ew2Var.set(0, Long.valueOf(id6));
        ew2Var.set(1, objectNonceId);
        ew2Var.set(2, 2);
        Context context = kbVar.f101034d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        ew2Var.set(3, jzVar != null ? jzVar.J3() : null);
        return u7Var;
    }
}
