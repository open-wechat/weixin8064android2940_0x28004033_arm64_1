package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;
import android.graphics.Rect;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class v4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f117401e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f117402f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f117403g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImageView f117404h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Rect f117405i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(FinderProfileFeedUIC finderProfileFeedUIC, BaseFinderFeed baseFinderFeed, int i16, long j16, ImageView imageView, Rect rect) {
        super(2);
        this.f117400d = finderProfileFeedUIC;
        this.f117401e = baseFinderFeed;
        this.f117402f = i16;
        this.f117403g = j16;
        this.f117404h = imageView;
        this.f117405i = rect;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent intent = (Intent) obj2;
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117400d;
        BaseFinderFeed baseFinderFeed = this.f117401e;
        int i16 = this.f117402f;
        long j16 = this.f117403g;
        Intent intent2 = intent == null ? new Intent() : intent;
        ImageView thumbView = this.f117404h;
        kotlin.jvm.internal.o.f(thumbView, "$thumbView");
        finderProfileFeedUIC.enterFinderLiveVisitorUI(baseFinderFeed, i16, zBooleanValue, j16, intent2, thumbView, this.f117405i);
        return oh5.f0.f319900a;
    }
}
