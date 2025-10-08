package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class sz extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c00 f103186a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f103187b;

    public sz(c00 c00Var, int i16) {
        this.f103186a = c00Var;
        this.f103187b = i16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            c00 c00Var = this.f103186a;
            List<E> listOfType = c00Var.f103191e.getListOfType(BaseFinderFeed.class);
            int i16 = this.f103187b;
            if (i16 < 0 || i16 >= listOfType.size()) {
                return;
            }
            kl2.b.f291323a.a(c00Var.f103190d, "video_card", 0, ((BaseFinderFeed) listOfType.get(i16)).getFeedObject().getId(), c00Var.f100571n, c00Var.f100572o);
        }
    }
}
