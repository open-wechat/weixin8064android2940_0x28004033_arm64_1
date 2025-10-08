package qw4;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.voip.widget.MMCheckBox;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.h2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class i extends h2 implements DialogInterface {

    /* renamed from: d, reason: collision with root package name */
    public final int f340721d;

    /* renamed from: e, reason: collision with root package name */
    public int f340722e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f340723f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f340724g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f340725h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f340726i;

    /* renamed from: m, reason: collision with root package name */
    public Button f340727m;

    /* renamed from: n, reason: collision with root package name */
    public ViewGroup f340728n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f340729o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f340730p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f340731q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f340732r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f340733s;

    /* renamed from: t, reason: collision with root package name */
    public final List f340734t;

    /* renamed from: u, reason: collision with root package name */
    public g f340735u;

    /* renamed from: v, reason: collision with root package name */
    public final CompoundButton.OnCheckedChangeListener f340736v;

    public i(Context context, int i16, String str) {
        super(context, R.style.f50142rs);
        ArrayList arrayList = new ArrayList();
        this.f340734t = arrayList;
        d dVar = new d(this);
        this.f340736v = new e(this);
        this.f340721d = i16;
        this.f340722e = 0;
        if (!x8.K0(str)) {
            this.f340723f = ((y5) bv4.n0.c(y5.class)).Z1(str, 0) || ((y5) bv4.n0.c(y5.class)).Z1(str, 1) || ((y5) bv4.n0.c(y5.class)).Z1(str, 2);
        }
        LinearLayout linearLayout = (LinearLayout) ad.b(context).inflate(R.layout.f44528sz, (ViewGroup) null);
        this.f340724g = linearLayout;
        ImageView imageView = (ImageView) linearLayout.findViewById(R.id.bhw);
        this.f340725h = imageView;
        imageView.setColorFilter(context.getResources().getColor(R.color.f35332c));
        ImageView imageView2 = (ImageView) this.f340724g.findViewById(R.id.bhv);
        this.f340726i = imageView2;
        imageView2.setColorFilter(context.getResources().getColor(R.color.f35332c));
        setCanceledOnTouchOutside(true);
        if (i16 != 0) {
            ((ViewStub) this.f340724g.findViewById(R.id.f40320bi5)).inflate();
            this.f340731q = (TextView) this.f340724g.findViewById(R.id.f40319bi4);
            this.f340732r = (TextView) this.f340724g.findViewById(R.id.f40317bi2);
            this.f340733s = (TextView) this.f340724g.findViewById(R.id.f40318bi3);
            if (this.f340723f) {
                this.f340731q.setOnClickListener(dVar);
            } else {
                this.f340731q.setVisibility(8);
            }
            this.f340732r.setOnClickListener(dVar);
            this.f340733s.setOnClickListener(dVar);
            return;
        }
        ((ViewStub) this.f340724g.findViewById(R.id.f40316bi1)).inflate();
        this.f340727m = (Button) this.f340724g.findViewById(R.id.bi7);
        this.f340728n = (ViewGroup) this.f340724g.findViewById(R.id.f40315bi0);
        this.f340729o = (TextView) this.f340724g.findViewById(R.id.bhx);
        this.f340730p = (TextView) this.f340724g.findViewById(R.id.bhy);
        this.f340727m.setOnClickListener(dVar);
        this.f340729o.setOnClickListener(dVar);
        this.f340730p.setOnClickListener(dVar);
        ArrayList arrayList2 = new ArrayList();
        Context context2 = this.f340724g.getContext();
        arrayList2.add(new h(this, 1, context2.getString(R.string.b0s), false));
        arrayList2.add(new h(this, 2, context2.getString(R.string.b0r), false));
        arrayList2.add(new h(this, 3, context2.getString(R.string.b0t), false));
        if (arrayList2.isEmpty()) {
            m2.j("MicroMsg.AppBrandNoticeMoreDialog", "has no reason data", null);
            return;
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        Context context3 = this.f340724g.getContext();
        LinearLayout linearLayout2 = new LinearLayout(context3);
        int i17 = 0;
        while (i17 < arrayList2.size() / 3) {
            linearLayout2.setOrientation(0);
            for (int i18 = 0; i18 < 3; i18++) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, context3.getResources().getDimensionPixelOffset(R.dimen.f36706i8));
                MMCheckBox mMCheckBoxD = d(context3, (h) arrayList2.get((i17 * 3) + i18));
                if (i18 != 0) {
                    layoutParams.leftMargin = context3.getResources().getDimensionPixelOffset(R.dimen.f36490c9);
                }
                linearLayout2.addView(mMCheckBoxD, layoutParams);
            }
            i17++;
        }
        this.f340728n.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(context3);
        int i19 = 0;
        while (true) {
            int i26 = i17 * 3;
            if (i19 >= arrayList2.size() - i26) {
                this.f340728n.addView(linearLayout3);
                return;
            }
            h hVar = (h) arrayList2.get(i26 + i19);
            linearLayout3.setOrientation(0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, context3.getResources().getDimensionPixelOffset(R.dimen.f36706i8));
            MMCheckBox mMCheckBoxD2 = d(context3, hVar);
            if (i19 != 0) {
                layoutParams2.leftMargin = context3.getResources().getDimensionPixelOffset(R.dimen.f36490c9);
            }
            linearLayout3.addView(mMCheckBoxD2, layoutParams2);
            i19++;
        }
    }

    public final MMCheckBox d(Context context, h hVar) {
        MMCheckBox mMCheckBox = new MMCheckBox(new ContextThemeWrapper(context, R.style.f49458t), null, R.style.f49458t);
        mMCheckBox.setText(hVar.f340719b);
        mMCheckBox.setTag(hVar);
        mMCheckBox.setTextSize(0, is4.a.h(context, R.dimen.f36736j4));
        mMCheckBox.setOnCheckedChangeListener(this.f340736v);
        return mMCheckBox;
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            x3.h(new f(this));
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.AppBrandNoticeMoreDialog", c4.b(true), null);
        } else {
            try {
                super.dismiss();
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandNoticeMoreDialog", "dismiss exception, e = " + e16.getMessage(), null);
            }
        }
    }

    public void e(View view) throws Resources.NotFoundException {
        int iF;
        Context context = view.getContext();
        Point pointH = oj.h(context);
        if (this.f340721d == 0) {
            iF = is4.a.f(context, R.dimen.f37027rj) + is4.a.f(context, R.dimen.f37023rf) + is4.a.f(context, R.dimen.f37022re);
        } else {
            iF = is4.a.f(context, R.dimen.f37030rm) + is4.a.f(context, R.dimen.f37023rf) + is4.a.f(context, R.dimen.f37022re);
            if (!this.f340723f) {
                iF -= is4.a.f(context, R.dimen.f37032ro);
            }
        }
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 8388661;
            attributes.verticalMargin = 0.0f;
            attributes.horizontalMargin = 0.0f;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            attributes.x = (((pointH.x - iArr[0]) - (view.getMeasuredWidth() / 2)) - is4.a.f(context, R.dimen.f37021rd)) - (is4.a.f(context, R.dimen.f37023rf) / 2);
            int iQ = oj.q(context);
            int iF2 = is4.a.f(context, R.dimen.f37029rl);
            int iF3 = is4.a.f(context, R.dimen.f37024rg);
            if ((((iArr[1] + view.getMeasuredHeight()) + iF) + iF2) - iF3 > pointH.y - oj.j(context)) {
                attributes.y = (((iArr[1] - iQ) - iF) - iF2) + iF3;
                this.f340725h.setVisibility(8);
                this.f340726i.setVisibility(0);
            } else {
                attributes.y = (((iArr[1] - iQ) + view.getMeasuredHeight()) + iF2) - iF3;
                this.f340725h.setVisibility(0);
                this.f340726i.setVisibility(8);
            }
            window.setAttributes(attributes);
        }
        try {
            super.show();
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandNoticeMoreDialog", e16, "", new Object[0]);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f340724g);
    }
}
