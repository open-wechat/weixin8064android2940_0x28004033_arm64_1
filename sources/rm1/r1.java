package rm1;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.widget.MemberCardTopCropImageView;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.oj;

/* loaded from: classes4.dex */
public final class r1 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public int f347074d;

    /* renamed from: e, reason: collision with root package name */
    public int f347075e;

    /* renamed from: f, reason: collision with root package name */
    public CdnImageView f347076f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f347077g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f347078h;

    /* renamed from: i, reason: collision with root package name */
    public MemberCardTopCropImageView f347079i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f347080m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f347081n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(View itemView, int i16) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        if (i16 == 0) {
            View viewFindViewById = itemView.findViewById(R.id.bag);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            this.f347077g = (TextView) viewFindViewById;
            return;
        }
        if (i16 == 1) {
            View viewFindViewById2 = itemView.findViewById(R.id.byp);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            this.f347076f = (CdnImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.byr);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            this.f347077g = (TextView) viewFindViewById3;
            oj.o0(k().getPaint(), 0.8f);
            View viewFindViewById4 = itemView.findViewById(R.id.byo);
            kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
            this.f347078h = (TextView) viewFindViewById4;
            j().setUseSdcardCache(true);
            return;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                return;
            }
            View viewFindViewById5 = itemView.findViewById(R.id.byr);
            kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
            this.f347077g = (TextView) viewFindViewById5;
            oj.o0(k().getPaint(), 0.8f);
            View viewFindViewById6 = itemView.findViewById(R.id.byo);
            kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
            this.f347078h = (TextView) viewFindViewById6;
            return;
        }
        View viewFindViewById7 = itemView.findViewById(R.id.cno);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f347076f = (CdnImageView) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.cnq);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f347077g = (TextView) viewFindViewById8;
        oj.o0(k().getPaint(), 0.8f);
        View viewFindViewById9 = itemView.findViewById(R.id.cnn);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f347078h = (TextView) viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(R.id.cnl);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f347079i = (MemberCardTopCropImageView) viewFindViewById10;
        View viewFindViewById11 = itemView.findViewById(R.id.cnm);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f347081n = (ImageView) viewFindViewById11;
        View viewFindViewById12 = itemView.findViewById(R.id.cnp);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f347080m = (LinearLayout) viewFindViewById12;
        j().setUseSdcardCache(true);
    }

    public final MemberCardTopCropImageView h() {
        MemberCardTopCropImageView memberCardTopCropImageView = this.f347079i;
        if (memberCardTopCropImageView != null) {
            return memberCardTopCropImageView;
        }
        kotlin.jvm.internal.o.o("bgIv");
        throw null;
    }

    public final TextView i() {
        TextView textView = this.f347078h;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("descTv");
        throw null;
    }

    public final CdnImageView j() {
        CdnImageView cdnImageView = this.f347076f;
        if (cdnImageView != null) {
            return cdnImageView;
        }
        kotlin.jvm.internal.o.o("logoIv");
        throw null;
    }

    public final TextView k() {
        TextView textView = this.f347077g;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("titleTv");
        throw null;
    }
}
