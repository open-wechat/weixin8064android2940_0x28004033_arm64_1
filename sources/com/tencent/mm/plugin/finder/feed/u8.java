package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class u8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f103298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v8 f103299e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f103300f;

    public u8(BaseFinderFeed baseFinderFeed, v8 v8Var, String str) {
        this.f103298d = baseFinderFeed;
        this.f103299e = v8Var;
        this.f103300f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback$refreshMemberView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        boolean zIsReplayVideo = this.f103298d.getFeedObject().isReplayVideo();
        v8 v8Var = this.f103299e;
        l0 l0Var = v8Var.f103031e;
        s8 s8Var = l0Var instanceof s8 ? (s8) l0Var : null;
        int i16 = s8Var != null ? s8Var.G : 0;
        if (i16 == 1 || i16 == 2) {
            if (zIsReplayVideo) {
                intent.putExtra("key_member_inlet_source", 1);
            } else {
                intent.putExtra("key_member_inlet_source", 3);
            }
        } else if (i16 == 3) {
            if (zIsReplayVideo) {
                intent.putExtra("key_member_inlet_source", 2);
            } else {
                intent.putExtra("key_member_inlet_source", 4);
            }
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).zf(v8Var.f103030d, intent, this.f103300f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback$refreshMemberView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
