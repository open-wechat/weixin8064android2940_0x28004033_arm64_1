package md2;

import android.widget.TextView;

/* loaded from: classes.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f304050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(TextView textView) {
        super(0);
        this.f304050d = textView;
    }

    @Override // di5.a
    public Object invoke() {
        j4 j4Var = j4.f304079a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", "[renderLikeLikeRecommendReason] bindLive: load image span complete", null);
        this.f304050d.invalidate();
        return oh5.f0.f319900a;
    }
}
