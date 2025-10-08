package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104738d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        super(1);
        this.f104738d = finderAlbumTimelineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderAlbumTimelineUI.I;
        FinderAlbumTimelineUI finderAlbumTimelineUI = this.f104738d;
        View f200111x = finderAlbumTimelineUI.g7().l().getF200111x();
        TextView textView = f200111x != null ? (TextView) f200111x.findViewById(R.id.ili) : null;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View f200111x2 = finderAlbumTimelineUI.g7().l().getF200111x();
        View viewFindViewById = f200111x2 != null ? f200111x2.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            View view = viewFindViewById;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderAlbumTimelineUI$initOnCreate$3$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderAlbumTimelineUI$initOnCreate$3$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
