package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.jp1;

/* loaded from: classes.dex */
public final class ie extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f98007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98008e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.f1 f98009f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xe f98010g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(View view, c75.s0 s0Var, sf2.f1 f1Var, xe xeVar) {
        super(2);
        this.f98007d = view;
        this.f98008e = s0Var;
        this.f98009f = f1Var;
        this.f98010g = xeVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        View view;
        if (((Boolean) obj).booleanValue()) {
            jp1 liveInfo = this.f98009f.getFeedObject().getLiveInfo();
            if ((liveInfo != null ? liveInfo.getInteger(2) : 2) == 1 && !this.f98010g.M1(this.f98009f) && (view = this.f98007d) != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert$convertMedia$1$1", "invoke", "(ZLcom/tencent/mm/plugin/finder/video/FinderVideoLayout$PlayInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert$convertMedia$1$1", "invoke", "(ZLcom/tencent/mm/plugin/finder/video/FinderVideoLayout$PlayInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ImageView imageView = (ImageView) this.f98008e.n(R.id.eqi);
            if (imageView != null) {
                imageView.animate().cancel();
                imageView.setVisibility(0);
            }
        } else {
            View view2 = this.f98007d;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert$convertMedia$1$1", "invoke", "(ZLcom/tencent/mm/plugin/finder/video/FinderVideoLayout$PlayInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert$convertMedia$1$1", "invoke", "(ZLcom/tencent/mm/plugin/finder/video/FinderVideoLayout$PlayInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ImageView imageView2 = (ImageView) this.f98008e.n(R.id.eqi);
            if (imageView2 != null && imageView2.getVisibility() != 8) {
                Object tag = imageView2.getTag();
                Boolean bool = Boolean.TRUE;
                if (!kotlin.jvm.internal.o.b(tag, bool)) {
                    if (((Number) ((o32.g) ((oh5.n) x52.c2.f420110g).getValue()).p()).intValue() == 1) {
                        imageView2.setAlpha(0.0f);
                    } else {
                        imageView2.setAlpha(1.0f);
                        imageView2.animate().cancel();
                        imageView2.setTag(bool);
                        imageView2.animate().setStartDelay(300L).setDuration(300L).alpha(0.0f).setListener(new he(imageView2)).start();
                    }
                }
            }
            ImageView imageView3 = (ImageView) this.f98008e.n(R.id.o77);
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        xe xeVar = this.f98010g;
        Context context = this.f98008e.l().getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Window window = activity != null ? activity.getWindow() : null;
        jp1 liveInfo2 = this.f98009f.getFeedObject().getLiveInfo();
        boolean z16 = xeVar.f99249p0;
        qd2.a aVar = qd2.a.f335566a;
        if (z16) {
            StringBuilder sb6 = new StringBuilder("tryToLockScreenRecord window:");
            sb6.append(window != null ? window.hashCode() : 0);
            sb6.append(",liveInfo:");
            sb6.append(aVar.y(liveInfo2));
            sb6.append(", have lock!");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", sb6.toString(), null);
        } else {
            xeVar.f99249p0 = ((Number) ((o32.g) ((oh5.n) x52.nl.W3).getValue()).p()).intValue() == 1 && ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(liveInfo2);
            StringBuilder sb7 = new StringBuilder("tryToLockScreenRecord:");
            sb7.append(xeVar.f99249p0);
            sb7.append(",window:");
            sb7.append(window != null ? window.hashCode() : 0);
            sb7.append(",liveInfo:");
            sb7.append(aVar.y(liveInfo2));
            sb7.append('!');
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", sb7.toString(), null);
            if (xeVar.f99249p0 && window != null) {
                window.setFlags(8192, 8192);
            }
        }
        return oh5.f0.f319900a;
    }
}
