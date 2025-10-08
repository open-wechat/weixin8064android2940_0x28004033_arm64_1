package sm1;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.widget.CardTagTextView;
import com.tencent.mm.plugin.card.widget.MemberCardTopCropImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import wq4.ar;

/* loaded from: classes4.dex */
public final class i extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public int f357358d;

    /* renamed from: e, reason: collision with root package name */
    public int f357359e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f357360f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f357361g;

    /* renamed from: h, reason: collision with root package name */
    public final LinearLayout f357362h;

    /* renamed from: i, reason: collision with root package name */
    public final LinearLayout f357363i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f357364m;

    /* renamed from: n, reason: collision with root package name */
    public final MemberCardTopCropImageView f357365n;

    /* renamed from: o, reason: collision with root package name */
    public final ImageView f357366o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(View itemView, int i16) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        if (i16 == 0) {
            View viewFindViewById = itemView.findViewById(R.id.bag);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            this.f357360f = (TextView) viewFindViewById;
            return;
        }
        if (i16 != 1) {
            if (i16 == 2 || i16 == 3 || i16 == 4) {
                View viewFindViewById2 = itemView.findViewById(R.id.bvx);
                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                this.f357360f = (TextView) viewFindViewById2;
                View viewFindViewById3 = itemView.findViewById(R.id.bvr);
                kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
                this.f357361g = (TextView) viewFindViewById3;
                View viewFindViewById4 = itemView.findViewById(R.id.bvv);
                kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
                this.f357362h = (LinearLayout) viewFindViewById4;
                View viewFindViewById5 = itemView.findViewById(R.id.buy);
                kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
                this.f357363i = (LinearLayout) viewFindViewById5;
                View viewFindViewById6 = itemView.findViewById(R.id.bvq);
                kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
                this.f357365n = (MemberCardTopCropImageView) viewFindViewById6;
                View viewFindViewById7 = itemView.findViewById(R.id.bvp);
                kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
                this.f357366o = (ImageView) viewFindViewById7;
                View viewFindViewById8 = itemView.findViewById(R.id.bvs);
                kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
                this.f357364m = (ImageView) viewFindViewById8;
                return;
            }
            if (i16 != 5) {
                return;
            }
        }
        View viewFindViewById9 = itemView.findViewById(R.id.bvx);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f357360f = (TextView) viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(R.id.bvr);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f357361g = (TextView) viewFindViewById10;
        View viewFindViewById11 = itemView.findViewById(R.id.bvv);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f357362h = (LinearLayout) viewFindViewById11;
        View viewFindViewById12 = itemView.findViewById(R.id.buy);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f357363i = (LinearLayout) viewFindViewById12;
        View viewFindViewById13 = itemView.findViewById(R.id.bvs);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f357364m = (ImageView) viewFindViewById13;
    }

    public final void h(List list, LinearLayout linearLayout) {
        if (list == null || list.isEmpty()) {
            return;
        }
        linearLayout.setVisibility(0);
        Context context = a3.f181960a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ar arVar = (ar) it.next();
            CardTagTextView cardTagTextView = new CardTagTextView(context);
            cardTagTextView.setMinHeight(is4.a.b(context, 18));
            cardTagTextView.setMinWidth(is4.a.b(context, 56));
            int iB = is4.a.b(context, 8);
            int iB2 = is4.a.b(context, 4);
            cardTagTextView.setPadding(iB, iB2, iB, iB2);
            cardTagTextView.setText(arVar.f395021d);
            cardTagTextView.setTextSize(1, 10.0f);
            if (x8.K0(arVar.f395022e)) {
                cardTagTextView.setTextColor(-1);
            } else {
                cardTagTextView.setTextColor(Color.parseColor(arVar.f395022e));
            }
            if (x8.K0(arVar.f395023f)) {
                cardTagTextView.setFillColor(um1.a0.a(-16777216, 26));
            } else {
                cardTagTextView.setFillColor(um1.a0.b(arVar.f395023f, arVar.f395026i));
            }
            linearLayout.addView(cardTagTextView);
        }
    }

    public final void i(String str, List list, LinearLayout linearLayout, int i16) {
        if (str == null || str.length() == 0) {
            if (list == null || list.isEmpty()) {
                return;
            }
        }
        linearLayout.setVisibility(0);
        Context context = a3.f181960a;
        if (context != null) {
            h hVar = new h(context, i16);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = ((ar) it.next()).f395021d;
                    if (str2 != null) {
                        TextView textView = (TextView) hVar.invoke();
                        textView.setText(str2);
                        textView.setTextSize(1, 12.0f);
                        linearLayout.addView(textView);
                    }
                }
            }
            if (str != null) {
                TextView textView2 = (TextView) hVar.invoke();
                textView2.setText(str);
                textView2.setTextSize(1, 10.0f);
                linearLayout.addView(textView2);
            }
        }
    }
}
