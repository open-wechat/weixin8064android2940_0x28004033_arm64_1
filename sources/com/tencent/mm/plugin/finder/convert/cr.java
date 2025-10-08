package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class cr implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97560d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ er f97561e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeImageView f97562f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f97563g;

    public cr(BaseFinderFeed baseFinderFeed, er erVar, WeImageView weImageView, View view) {
        this.f97560d = baseFinderFeed;
        this.f97561e = erVar;
        this.f97562f = weImageView;
        this.f97563g = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert$onBindViewHolder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseFinderFeed baseFinderFeed = this.f97560d;
        int mentionListSelected = baseFinderFeed.getFeedObject().getMentionListSelected();
        View view2 = this.f97563g;
        WeImageView weImageView = this.f97562f;
        er erVar = this.f97561e;
        if (mentionListSelected == 3) {
            erVar.y(true, weImageView, view2);
            baseFinderFeed.getFeedObject().setMentionListSelected(2);
        } else {
            erVar.y(false, weImageView, view2);
            baseFinderFeed.getFeedObject().setMentionListSelected(3);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert$onBindViewHolder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
