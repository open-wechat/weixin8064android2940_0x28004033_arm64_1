package com.tencent.mm.plugin.car_license_plate.ui;

import am1.p1;
import am1.r0;
import am1.t0;
import am1.v0;
import am1.w0;
import am1.x0;
import am1.y0;
import am1.z0;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.plugin.car_license_plate.api.entity.MMCarLicensePlateInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.TouchableLayout;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import u3.f;
import u3.j;
import zl1.g;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI;", "Lcom/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateBaseActivity;", "<init>", "()V", "am1/r0", "am1/s0", "am1/t0", "am1/u0", "plugin-car-license-plate_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CarLicensePlateListUI extends CarLicensePlateBaseActivity {

    /* renamed from: f, reason: collision with root package name */
    public CarLicensePlateListViewContract$ViewModel f89246f;

    /* renamed from: g, reason: collision with root package name */
    public z0 f89247g;

    /* renamed from: h, reason: collision with root package name */
    public MRecyclerView f89248h;

    /* renamed from: i, reason: collision with root package name */
    public r0 f89249i;

    /* renamed from: m, reason: collision with root package name */
    public View f89250m;

    /* renamed from: n, reason: collision with root package name */
    public View f89251n;

    /* renamed from: o, reason: collision with root package name */
    public final y0 f89252o = new y0(this);

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        CarLicensePlateListViewContract$ViewModel carLicensePlateListViewContract$ViewModel = this.f89246f;
        if (carLicensePlateListViewContract$ViewModel != null) {
            Intent intent = new Intent();
            MMCarLicensePlateInfo mMCarLicensePlateInfo = carLicensePlateListViewContract$ViewModel.f89253d;
            intent.putExtra("RESULT_KEY_UPDATED_LIST", mMCarLicensePlateInfo != null ? mMCarLicensePlateInfo.f89234d : null);
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        setMMTitle(getString(R.string.f46765ar2));
        Object obj = j.f369215a;
        setActionbarColor(f.a(this, R.color.aaw));
        setBackBtn(new v0(this), R.raw.actionbar_icon_dark_back);
        setBackBtnColorFilter(R.color.f35439bx);
        getContentView().setBackgroundColor(f.a(this, R.color.aaw));
        getController().F0(f.a(this, R.color.aaw));
        getIntent().setExtrasClassLoader(CarLicensePlateListViewContract$ViewModel.class.getClassLoader());
        this.f89246f = (CarLicensePlateListViewContract$ViewModel) getIntent().getParcelableExtra("INTENT_KEY_VIEW_MODEL");
        p1 p1Var = new p1(g.f446025f);
        this.f89247g = p1Var;
        y0 y0Var = this.f89252o;
        y0Var.getClass();
        final CarLicensePlateListUI carLicensePlateListUI = y0Var.f4436a;
        View contentView = carLicensePlateListUI.getContentView();
        o.e(contentView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) contentView;
        LayoutInflater.from(carLicensePlateListUI).inflate(R.layout.f44367ok, viewGroup, true);
        View viewFindViewById = viewGroup.findViewById(R.id.b6w);
        o.f(viewFindViewById, "findViewById(...)");
        carLicensePlateListUI.f89250m = viewFindViewById;
        viewFindViewById.findViewById(R.id.azw).setOnClickListener(new w0(carLicensePlateListUI));
        LayoutInflater.from(carLicensePlateListUI).inflate(R.layout.f44370on, viewGroup, true);
        View viewFindViewById2 = viewGroup.findViewById(R.id.b6x);
        o.f(viewFindViewById2, "findViewById(...)");
        carLicensePlateListUI.f89251n = viewFindViewById2;
        CarPlateListRecyclerViewBase carPlateListRecyclerViewBase = new CarPlateListRecyclerViewBase(carLicensePlateListUI);
        viewGroup.addView(carPlateListRecyclerViewBase, new ViewGroup.LayoutParams(-1, -1));
        carPlateListRecyclerViewBase.setLayoutManager(new LinearLayoutManager(carLicensePlateListUI) { // from class: com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListUI$viewCallback$1$init$1$2$1
            {
                super(carLicensePlateListUI, 1, false);
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
                try {
                    return super.scrollVerticallyBy(i16, w2Var, e3Var);
                } catch (IndexOutOfBoundsException unused) {
                    return 0;
                }
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean supportsPredictiveItemAnimations() {
                return false;
            }
        });
        carPlateListRecyclerViewBase.setPadding(0, carPlateListRecyclerViewBase.getResources().getDimensionPixelSize(R.dimen.f36490c9), 0, 0);
        View viewInflate = LayoutInflater.from(carLicensePlateListUI).inflate(R.layout.f44368ol, (ViewGroup) carPlateListRecyclerViewBase, false);
        viewInflate.setOnClickListener(new x0(carLicensePlateListUI));
        carPlateListRecyclerViewBase.addFooterView(viewInflate);
        carLicensePlateListUI.f89248h = carPlateListRecyclerViewBase;
        carPlateListRecyclerViewBase.setItemAnimator(new t0(carLicensePlateListUI));
        r0 r0Var = new r0(carLicensePlateListUI);
        r0Var.setHasStableIds(true);
        carLicensePlateListUI.f89249i = r0Var;
        MRecyclerView mRecyclerView = carLicensePlateListUI.f89248h;
        if (mRecyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        mRecyclerView.setAdapter(r0Var);
        View view = carLicensePlateListUI.f89250m;
        if (view == null) {
            o.o("emptyView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MRecyclerView mRecyclerView2 = carLicensePlateListUI.f89248h;
        if (mRecyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        mRecyclerView2.setVisibility(8);
        p1Var.f4411b = y0Var;
        CarLicensePlateListViewContract$ViewModel carLicensePlateListViewContract$ViewModel = this.f89246f;
        if (carLicensePlateListViewContract$ViewModel != null) {
            z0 z0Var = this.f89247g;
            if (z0Var == null) {
                o.o("presenter");
                throw null;
            }
            ((p1) z0Var).c(carLicensePlateListViewContract$ViewModel);
        } else {
            z0 z0Var2 = this.f89247g;
            if (z0Var2 == null) {
                o.o("presenter");
                throw null;
            }
            ((p1) z0Var2).c(new CarLicensePlateListViewContract$ViewModel(null, false, null, false));
        }
        z0 z0Var3 = this.f89247g;
        if (z0Var3 == null) {
            o.o("presenter");
            throw null;
        }
        this.f89246f = ((p1) z0Var3).b();
        StringBuilder sb6 = new StringBuilder("onPostCreate, viewModel.callbackAfterCreated:");
        CarLicensePlateListViewContract$ViewModel carLicensePlateListViewContract$ViewModel2 = this.f89246f;
        sb6.append(carLicensePlateListViewContract$ViewModel2 != null && carLicensePlateListViewContract$ViewModel2.f89254e);
        m2.j("MicroMsg.CarLicensePlateListUI", sb6.toString(), null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public View provideCustomActivityContentView() {
        return new TouchableLayout(this);
    }
}
