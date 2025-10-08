package com.tencent.mm.plugin.car_license_plate.ui;

import am1.b;
import am1.e;
import am1.h;
import am1.i;
import am1.k0;
import am1.l;
import am1.p;
import am1.q;
import am1.r;
import am1.s;
import am1.t;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bm1.g;
import com.tencent.mm.R;
import com.tencent.mm.ui.pb;
import com.tencent.mm.ui.y9;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p55.d;
import tw4.a;
import u3.f;
import u3.j;
import wk5.p0;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditUI;", "Lcom/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateBaseActivity;", "<init>", "()V", "plugin-car-license-plate_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes12.dex */
public final class CarLicensePlateEditUI extends CarLicensePlateBaseActivity {

    /* renamed from: m */
    public static final /* synthetic */ int f89239m = 0;

    /* renamed from: f */
    public l f89240f;

    /* renamed from: g */
    public p f89241g;

    /* renamed from: h */
    public View f89242h;

    /* renamed from: i */
    public String f89243i;

    public final boolean K6() {
        String str = this.f89243i;
        return !(str == null || str.length() == 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (K6()) {
            overridePendingTransition(R.anim.e4, R.anim.ed);
        } else {
            overridePendingTransition(R.anim.p, R.anim.dd);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.oj;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        setResult(0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        je.a.b(this, 10);
        je.a.b(this, 1);
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(3);
        }
        Intent intent = getIntent();
        this.f89243i = intent != null ? intent.getStringExtra("INTENT_KEY_DEFAULT_PLATE_TEXT") : null;
        if (K6()) {
            overridePendingTransition(R.anim.ea, R.anim.e6);
        } else {
            overridePendingTransition(R.anim.df, R.anim.p);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        TextView textView;
        super.onPostCreate(bundle);
        y9 controller = getController();
        Object obj = j.f369215a;
        controller.H0(f.a(this, R.color.aaw));
        getController().F0(f.a(this, R.color.BW_97));
        getContentView().setBackgroundColor(f.a(this, R.color.aaw));
        View viewFindViewById = getContentView().findViewById(R.id.b02);
        int i16 = K6() ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditUI", "onPostCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditUI", "onPostCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setOnClickListener(new q(this));
        View viewFindViewById2 = getContentView().findViewById(R.id.azy);
        int i17 = K6() ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditUI", "onPostCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditUI", "onPostCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setOnClickListener(new r(this));
        View viewFindViewById3 = getContentView().findViewById(R.id.b0k);
        o.d(viewFindViewById3);
        this.f89242h = viewFindViewById3;
        viewFindViewById3.setEnabled(false);
        viewFindViewById3.setOnClickListener(new s(this));
        p pVar = new p();
        View viewFindViewById4 = getContentView().findViewById(R.id.b6v);
        o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById4;
        pVar.f4405b = relativeLayout;
        Context context = relativeLayout.getContext();
        o.f(context, "getContext(...)");
        pVar.f4404a = context;
        this.f89241g = pVar;
        LinearLayout linearLayout = (LinearLayout) getContentView().findViewById(R.id.hwg);
        o.d(linearLayout);
        l lVar = new l(this, linearLayout);
        this.f89240f = lVar;
        p pVar2 = this.f89241g;
        if (pVar2 == null) {
            o.o("keyboardController");
            throw null;
        }
        pVar2.f4406c = lVar;
        lVar.f4384c = new t(this);
        String str = this.f89243i;
        if (str == null) {
            str = "";
        }
        pb pbVar = new pb(lVar.f4382a, R.style.du);
        lVar.f4387f = new TextView[8];
        int i18 = 0;
        for (int i19 = 8; i18 < i19; i19 = 8) {
            k0 k0VarA = k0.f4371d.a(i18);
            int iOrdinal = k0VarA.ordinal();
            LinearLayout linearLayout2 = lVar.f4383b;
            if (iOrdinal == 0) {
                textView = (TextView) linearLayout2.findViewById(R.id.bey);
            } else if (iOrdinal != 1) {
                textView = new TextView(pbVar);
                linearLayout2.addView(textView, new ViewGroup.LayoutParams(pbVar.getResources().getDimensionPixelSize(R.dimen.db), pbVar.getResources().getDimensionPixelSize(R.dimen.df)));
            } else {
                textView = (TextView) linearLayout2.findViewById(R.id.bex);
            }
            textView.setSpannableFactory(new b());
            g.a(textView, new am1.c());
            CharSequence range = k0VarA.j();
            o.g(range, "range");
            g.a(textView, new bm1.a(range));
            textView.setEditableFactory(Editable.Factory.getInstance());
            Character chW0 = p0.w0(str, i18);
            String string = chW0 != null ? chW0.toString() : null;
            if (string == null) {
                string = "";
            }
            textView.setText(string, TextView.BufferType.EDITABLE);
            textView.addTextChangedListener(new am1.d(lVar));
            TextView[] textViewArr = lVar.f4387f;
            if (textViewArr == null) {
                o.o("charViews");
                throw null;
            }
            textViewArr[i18] = textView;
            if (i18 == 6) {
                g.a(textView, new e(lVar, i18));
                textView.addTextChangedListener(new am1.g(lVar, i18, textView));
            }
            if (i18 == 7) {
                g.a(textView, new h(lVar));
            }
            textView.setOnClickListener(new i(lVar, i18));
            i18++;
        }
        if (str.length() == 0) {
            lVar.b(0);
        } else {
            lVar.b(a4.a.b(str.length() - 1, 0, 7));
            am1.a aVar = lVar.f4384c;
            if (aVar != null) {
                View view = ((t) aVar).f4424a.f89242h;
                if (view == null) {
                    o.o("finishBtn");
                    throw null;
                }
                view.setEnabled(false);
            }
        }
        CarLicensePlateEditUI$onPostCreate$5$reactiveSizeHelper$1 carLicensePlateEditUI$onPostCreate$5$reactiveSizeHelper$1 = new CarLicensePlateEditUI$onPostCreate$5$reactiveSizeHelper$1(linearLayout, this);
        linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(carLicensePlateEditUI$onPostCreate$5$reactiveSizeHelper$1);
        getLifecycle().a(carLicensePlateEditUI$onPostCreate$5$reactiveSizeHelper$1);
        TextView textView2 = (TextView) getContentView().findViewById(R.id.op6);
        yl1.b bVar = yl1.b.f437633a;
        bVar.getClass();
        textView2.setText((String) yl1.b.f437637e.b(bVar, yl1.b.f437634b[2]));
    }
}
