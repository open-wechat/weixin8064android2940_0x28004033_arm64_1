package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class oo extends Cdo {

    /* renamed from: h, reason: collision with root package name */
    public final String f98513h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo(xn data) {
        super(R.layout.b3q, data);
        kotlin.jvm.internal.o.g(data, "data");
        this.f98513h = "Finder.FinderMsgFriendObjectRecommendLikeConvert";
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo, c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        TextView textView = (TextView) holder.n(R.id.gai);
        if (textView != null) {
            h12.f.f257991a.k(textView, 12.0f, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0272  */
    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(c75.s0 r26, sf2.g r27, int r28, java.util.List r29) {
        /*
            Method dump skipped, instructions count: 964
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.oo.q(c75.s0, sf2.g, int, java.util.List):void");
    }
}
