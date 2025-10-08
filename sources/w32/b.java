package w32;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import cl2.z;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.q04;

/* loaded from: classes2.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f388781d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f388782e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f388783f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q04 f388784g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f388785h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ImageView imageView, BaseFinderFeed baseFinderFeed, f fVar, q04 q04Var, View view) {
        super(1);
        this.f388781d = imageView;
        this.f388782e = baseFinderFeed;
        this.f388783f = fVar;
        this.f388784g = q04Var;
        this.f388785h = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ImageView imageView = this.f388781d;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        BaseFinderFeed baseFinderFeed = this.f388782e;
        int iA = baseFinderFeed.getFeedObject().isLiveFeed() ? (int) (this.f388783f.f388797h * iIntValue) : z.a(z.g(this.f388784g, true), iIntValue, baseFinderFeed.getFeedObject().isLiveFeed());
        if (iA > 0) {
            layoutParams.width = iIntValue;
            layoutParams.height = iA;
            imageView.setLayoutParams(layoutParams);
            View view = this.f388785h;
            view.getLayoutParams().width = layoutParams.width;
            view.getLayoutParams().height = layoutParams.height;
        }
        return f0.f319900a;
    }
}
