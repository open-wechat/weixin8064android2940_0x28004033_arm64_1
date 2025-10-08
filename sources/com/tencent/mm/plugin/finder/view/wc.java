package com.tencent.mm.plugin.finder.view;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class wc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f125253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorFansRightView f125254e;

    public wc(String str, FinderLiveVisitorFansRightView finderLiveVisitorFansRightView) {
        this.f125253d = str;
        this.f125254e = finderLiveVisitorFansRightView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderLiveVisitorFansRightView$updateAnnouncement$2$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Jc((yc2.p0) mVarC, yc2.y3.f434718u, null, null, 6, null);
        Intent intent = new Intent();
        String str = this.f125253d;
        intent.putExtra("nowUrl", str);
        intent.putExtra("thumbUrl", str);
        intent.putExtra("urlList", new String[]{str});
        intent.putExtra("isFromWebView", false);
        intent.putExtra("ShowIndicator", false);
        intent.putExtra("BottomSheetStyle", 0);
        intent.putExtra("shouldShowScanQrCodeMenu", true);
        oq4.l.j(this.f125254e.getContext(), "subapp", ".ui.gallery.GestureGalleryUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderLiveVisitorFansRightView$updateAnnouncement$2$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
