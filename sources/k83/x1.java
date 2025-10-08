package k83;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class x1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f287670a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f287671b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f287672c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f287673d;

    /* renamed from: e, reason: collision with root package name */
    public final View f287674e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f287675f;

    /* renamed from: g, reason: collision with root package name */
    public final View f287676g;

    public x1(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f287670a = rootView;
        float fB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
        View viewFindViewById = rootView.findViewById(R.id.jw7);
        this.f287674e = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setClipToOutline(true);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setOutlineProvider(new f5(fB));
        }
        View viewFindViewById2 = rootView.findViewById(R.id.pm8);
        this.f287676g = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setClipToOutline(true);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOutlineProvider(new f5(fB));
        }
        this.f287671b = (TextView) rootView.findViewById(R.id.jxh);
        this.f287672c = (TextView) rootView.findViewById(R.id.jxi);
        Context context = rootView.getContext();
        this.f287673d = context;
        WeImageView weImageView = (WeImageView) rootView.findViewById(R.id.jwi);
        this.f287675f = weImageView;
        if (weImageView != null) {
            weImageView.setImageDrawable(gk.e(context, R.raw.icon_filled_voice_call, Color.parseColor("#07C160")));
        }
        if (weImageView != null) {
            weImageView.setIconColor(Color.parseColor("#07C160"));
        }
        if (weImageView == null) {
            return;
        }
        weImageView.setVisibility(0);
    }
}
