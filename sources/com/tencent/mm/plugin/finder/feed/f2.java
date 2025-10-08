package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class f2 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l2 f100839a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f100840b;

    public f2(l2 l2Var, int i16) {
        this.f100839a = l2Var;
        this.f100840b = i16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            l2 l2Var = this.f100839a;
            List listC3 = l2Var.f102684e.C3(BaseFinderFeed.class);
            int i16 = this.f100840b;
            if (i16 >= 0) {
                ArrayList arrayList = (ArrayList) listC3;
                if (i16 < arrayList.size()) {
                    FinderItem feedObject = ((BaseFinderFeed) arrayList.get(i16)).getFeedObject();
                    kl2.b bVar = kl2.b.f291323a;
                    MMActivity mMActivity = l2Var.f102683d;
                    long id6 = feedObject.getId();
                    l2Var.getClass();
                    bVar.a(mMActivity, "video_card", 0, id6, 0L, l2Var.f101391m);
                }
            }
        }
    }
}
