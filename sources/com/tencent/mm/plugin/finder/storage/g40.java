package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class g40 extends jd0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f119700a;

    public g40(int i16, String authorFinderUsername) {
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        this.f119700a = authorFinderUsername;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(final di5.l lVar) {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.storage.FinderMemberPreviewCollectionConfig$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                c75.r rVar;
                if (type == com.tencent.mm.plugin.finder.playlist.e.class.hashCode()) {
                    return new com.tencent.mm.plugin.finder.convert.vm(this.this$0.f119700a);
                }
                di5.l lVar2 = lVar;
                return (lVar2 == null || (rVar = (c75.r) lVar2.invoke(Integer.valueOf(type))) == null) ? new com.tencent.mm.plugin.finder.convert.l2() : rVar;
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.m2 c() {
        return new yn2.b(new ColorDrawable(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.f35330a)), (int) com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.f36457bh));
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new FinderLinearLayoutManager(context);
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.v2 e(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        return null;
    }
}
