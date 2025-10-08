package b92;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f13289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ KTVInteractiveWidget f13290e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, KTVInteractiveWidget kTVInteractiveWidget) {
        super(0);
        this.f13289d = context;
        this.f13290e = kTVInteractiveWidget;
    }

    @Override // di5.a
    public Object invoke() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f13289d);
        KTVInteractiveWidget kTVInteractiveWidget = this.f13290e;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.e4m, (ViewGroup) kTVInteractiveWidget, false);
        kTVInteractiveWidget.addView(viewInflate);
        int i16 = R.id.tap;
        ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.tap);
        if (imageView != null) {
            i16 = R.id.u2o;
            TextView textView = (TextView) q5.b.a(viewInflate, R.id.u2o);
            if (textView != null) {
                i16 = R.id.f43853u65;
                WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.f43853u65);
                if (weImageView != null) {
                    return new v72.p((LinearLayout) viewInflate, imageView, textView, weImageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }
}
