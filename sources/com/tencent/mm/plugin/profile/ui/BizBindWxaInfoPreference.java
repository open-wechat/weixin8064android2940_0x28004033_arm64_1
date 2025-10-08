package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaEntryInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import vj.o;
import wt0.d0;
import wt0.q0;
import yf3.x;
import yf3.y;

/* loaded from: classes7.dex */
public class BizBindWxaInfoPreference extends Preference {
    public static final DisplayMetrics Y = a3.f181960a.getResources().getDisplayMetrics();
    public static final int Z = a.b(a3.f181960a, 15);

    /* renamed from: p0, reason: collision with root package name */
    public static final int f144904p0 = a3.f181964e.getDimensionPixelSize(R.dimen.f36706i8);
    public volatile boolean K;
    public volatile boolean L;
    public List M;
    public o N;
    public View P;
    public ImageView Q;
    public TextView R;
    public TextView S;
    public LinearLayout T;
    public ViewGroup U;
    public View V;
    public View.OnClickListener W;
    public View.OnClickListener X;

    public BizBindWxaInfoPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.W = new x(this);
        this.X = new y(this);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        this.P = view.findViewById(R.id.g6m);
        this.Q = (ImageView) view.findViewById(R.id.h5w);
        this.R = (TextView) view.findViewById(R.id.obg);
        this.S = (TextView) view.findViewById(R.id.cjg);
        this.V = view.findViewById(R.id.jqk);
        this.T = (LinearLayout) view.findViewById(R.id.cg9);
        this.U = (ViewGroup) view.findViewById(R.id.f41820hh5);
        this.K = true;
        this.L = this.M != null;
        W();
        super.F(view);
    }

    public void T(o oVar, List list) {
        this.L = true;
        this.N = oVar;
        List list2 = this.M;
        if (list2 == null) {
            this.M = new LinkedList();
        } else {
            list2.clear();
        }
        if (list != null && !list.isEmpty()) {
            this.M.addAll(list);
        }
        W();
    }

    public final void V(WxaAttributes$WxaEntryInfo wxaAttributes$WxaEntryInfo, ImageView imageView, TextView textView) {
        if (wxaAttributes$WxaEntryInfo == null) {
            return;
        }
        String str = wxaAttributes$WxaEntryInfo.f73008d;
        if (imageView != null) {
            imageView.setTag(str);
            d0.f417016a.b(imageView, wxaAttributes$WxaEntryInfo.f73011g, wt0.a.h(), q0.f417042d);
        }
        if (textView != null) {
            String str2 = wxaAttributes$WxaEntryInfo.f73009e;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            textView.setText(str2);
        }
    }

    public final void W() {
        if (this.K && this.M != null && this.L) {
            this.L = false;
            WxaAttributes$WxaEntryInfo wxaAttributes$WxaEntryInfo = !this.M.isEmpty() ? (WxaAttributes$WxaEntryInfo) this.M.get(0) : null;
            if (wxaAttributes$WxaEntryInfo != null) {
                V(wxaAttributes$WxaEntryInfo, this.Q, this.R);
            }
            this.S.setText(this.f186180d.getString(R.string.bbo, Integer.valueOf(this.M.size())));
            LinearLayout linearLayout = this.T;
            List list = this.M;
            linearLayout.removeAllViews();
            if (!list.isEmpty()) {
                int size = list.size();
                int measuredWidth = this.U.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = Y.widthPixels;
                }
                int paddingLeft = (measuredWidth - this.U.getPaddingLeft()) - this.U.getPaddingRight();
                int i16 = f144904p0;
                int i17 = Z;
                int i18 = i16 + i17;
                int measuredWidth2 = paddingLeft / i18;
                if (measuredWidth2 > size) {
                    View view = this.V;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference", "attachItemToContainer", "(Landroid/widget/LinearLayout;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference", "attachItemToContainer", "(Landroid/widget/LinearLayout;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    View view2 = this.V;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference", "attachItemToContainer", "(Landroid/widget/LinearLayout;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference", "attachItemToContainer", "(Landroid/widget/LinearLayout;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    measuredWidth2 = (paddingLeft - this.V.getMeasuredWidth()) / i18;
                }
                int iMin = Math.min(measuredWidth2, size);
                if (iMin > 1) {
                    for (int i19 = 0; i19 < iMin; i19++) {
                        WxaAttributes$WxaEntryInfo wxaAttributes$WxaEntryInfo2 = (WxaAttributes$WxaEntryInfo) list.get(i19);
                        ImageView imageView = new ImageView(this.f186180d);
                        imageView.setLayoutParams(new ViewGroup.LayoutParams(i18, i16));
                        imageView.setPadding(0, 0, i17, 0);
                        this.T.addView(imageView);
                        V(wxaAttributes$WxaEntryInfo2, imageView, null);
                    }
                }
                m2.j("MicroMsg.BizBindWxaInfoPreference", "attachItemToContainer(size : %s)", Integer.valueOf(list.size()));
            }
            if (this.M.size() == 1) {
                View view3 = this.P;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference", "tryToRefresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference", "tryToRefresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.U.setTag(((WxaAttributes$WxaEntryInfo) this.M.get(0)).f73008d);
                this.U.setOnClickListener(this.W);
                return;
            }
            View view4 = this.P;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference", "tryToRefresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference", "tryToRefresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.U.setTag(null);
            this.U.setOnClickListener(this.X);
        }
    }

    public BizBindWxaInfoPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.W = new x(this);
        this.X = new y(this);
    }

    public BizBindWxaInfoPreference(Context context) {
        super(context);
        this.W = new x(this);
        this.X = new y(this);
    }
}
