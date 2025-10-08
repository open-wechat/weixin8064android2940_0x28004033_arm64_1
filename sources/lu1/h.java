package lu1;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import kotlin.jvm.internal.o;
import s65.x;

/* loaded from: classes10.dex */
public final class h extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final FrameLayout f300601d;

    /* renamed from: e, reason: collision with root package name */
    public final MMAnimateView f300602e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f300603f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f300604g;

    /* renamed from: h, reason: collision with root package name */
    public final Drawable f300605h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, View itemView) {
        super(itemView);
        o.g(context, "context");
        o.g(itemView, "itemView");
        FrameLayout frameLayout = (FrameLayout) itemView.findViewById(R.id.f40808de5);
        this.f300601d = frameLayout;
        this.f300602e = (MMAnimateView) itemView.findViewById(R.id.d_q);
        this.f300603f = (TextView) itemView.findViewById(R.id.d_o);
        this.f300604g = (TextView) itemView.findViewById(R.id.d_p);
        int iD = is4.a.d(context, R.color.BW_100);
        int iD2 = is4.a.d(context, R.color.BW_0_Alpha_0_0_5);
        float fA = x.a(context, 8.0f);
        Drawable drawableB = ru1.e.f349658a.b(iD, iD2, fA, fA, fA, fA);
        this.f300605h = drawableB;
        itemView.setClickable(true);
        itemView.setBackground(drawableB);
        frameLayout.setOutlineProvider(new g(context));
        frameLayout.setClipToOutline(true);
    }
}
