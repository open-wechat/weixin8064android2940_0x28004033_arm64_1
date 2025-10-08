package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f97680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f97681e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f97682f;

    public e4(String str, FinderJumpInfo finderJumpInfo, di5.l lVar) {
        this.f97680d = str;
        this.f97681e = finderJumpInfo;
        this.f97682f = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$setFollowPatBtn$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedCommentConvert", "onItemClick click comment ref " + this.f97680d + ", jumpInfo=" + j42.b0.d(this.f97681e), null);
        kotlin.jvm.internal.o.d(view);
        this.f97682f.invoke(view);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$setFollowPatBtn$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
