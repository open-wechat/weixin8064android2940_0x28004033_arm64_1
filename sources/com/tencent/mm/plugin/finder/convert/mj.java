package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class mj extends ri {

    /* renamed from: q */
    public final oh5.g f98345q;

    /* JADX WARN: Illegal instructions before constructor call */
    public mj(int i16, ql2.b bVar, di5.r rVar, di5.a aVar, int i17, kotlin.jvm.internal.i iVar) {
        int i18 = (i17 & 1) != 0 ? -1 : i16;
        ql2.b itemViewConfig = (i17 & 2) != 0 ? new ql2.b() : bVar;
        di5.r rVar2 = (i17 & 4) != 0 ? null : rVar;
        di5.a aVar2 = (i17 & 8) != 0 ? null : aVar;
        kotlin.jvm.internal.o.g(itemViewConfig, "itemViewConfig");
        super(R.layout.aia, itemViewConfig, i18, rVar2, aVar2);
        this.f98345q = oh5.h.a(jj.f98117d);
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0165  */
    @Override // c75.r
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r28, com.tencent.mm.plugin.finder.model.BaseFinderFeed r29, int r30, int r31, boolean r32, java.util.List r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 992
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.mj.h(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, int, int, boolean, java.util.List):void");
    }

    public final void y(c75.s0 holder, BaseFinderFeed item) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        FinderObjectDesc objectDesc = item.getFeedObject().getFeedObject().getObjectDesc();
        int videoDuration = (objectDesc == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null) ? 0 : finderMedia.getVideoDuration();
        if (videoDuration <= 0) {
            TextView textView = (TextView) holder.n(R.id.dzj);
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView2 = (TextView) holder.n(R.id.dzj);
        if (textView2 != null) {
            textView2.setVisibility(0);
            textView2.setText(com.tencent.mm.plugin.finder.assist.w2.c(videoDuration));
        }
    }
}
