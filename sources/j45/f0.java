package j45;

import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import com.tencent.mm.ui.y9;
import g4.p0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class f0 extends y9 {

    /* renamed from: x0, reason: collision with root package name */
    public MenuInflater f276812x0;

    /* renamed from: y0, reason: collision with root package name */
    public final /* synthetic */ VASCommonFragment f276813y0;

    public f0(VASCommonFragment vASCommonFragment) {
        this.f276813y0 = vASCommonFragment;
    }

    @Override // com.tencent.mm.ui.y9
    public ot4.b B() {
        return new ot4.b("");
    }

    @Override // com.tencent.mm.ui.y9
    public int C() {
        return this.f276813y0.getLayoutId();
    }

    @Override // com.tencent.mm.ui.y9
    public View D() {
        ViewGroup viewGroup;
        VASCommonFragment vASCommonFragment = this.f276813y0;
        View viewInflate = LayoutInflater.from(vASCommonFragment.f197740p).inflate(R.layout.bbk, (ViewGroup) null);
        VASActivity vASActivity = vASCommonFragment.f197740p;
        androidx.appcompat.app.b mActionBar = vASActivity != null ? vASActivity.getMActionBar() : null;
        e eVar = mActionBar instanceof e ? (e) mActionBar : null;
        if (eVar != null && (viewGroup = eVar.f276809b) != null) {
            FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.hvf);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            ViewParent parent = frameLayout.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) parent;
            int iIndexOfChild = viewGroup2.indexOfChild(frameLayout);
            viewGroup2.removeView(frameLayout);
            viewGroup2.addView(viewGroup, iIndexOfChild, layoutParams);
        }
        FrameLayout frameLayout2 = (FrameLayout) viewInflate.findViewById(R.id.hw_);
        FrameLayout frameLayout3 = (FrameLayout) viewInflate.findViewById(R.id.hwa);
        f fVar = VASActivity.Companion;
        VASActivity vASActivity2 = vASCommonFragment.f197740p;
        String name = vASActivity2 != null ? vASActivity2.getClass().getName() : null;
        if (name == null) {
            name = "";
        }
        fVar.getClass();
        if (VASActivity.vasController.a(name)) {
            ViewGroup.LayoutParams layoutParams2 = frameLayout3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = 0;
                frameLayout3.setLayoutParams(marginLayoutParams);
            }
        }
        vASCommonFragment.M = frameLayout2;
        vASCommonFragment.N = frameLayout3;
        frameLayout2.addView(LayoutInflater.from(vASCommonFragment.f197740p).inflate(vASCommonFragment.getLayoutId(), (ViewGroup) null));
        vASCommonFragment.postponeEnterTransition();
        p0.a(viewInflate, new c0(vASCommonFragment));
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.y9
    public void F0(int i16) {
        super.F0(i16);
        p55.j jVar = this.f199263u;
        if (jVar != null) {
            jVar.setEnd2StartBgColorByNavigationBar(i16);
        }
        View view = this.f276813y0.f197747w;
        if (view != null) {
            view.setBackgroundColor(i16);
        }
    }

    @Override // com.tencent.mm.ui.y9
    public void J() {
        VASCommonFragment vASCommonFragment = this.f276813y0;
        View view = vASCommonFragment.f197746v;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/vas/VASCommonFragment", "hideStatusBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/vas/VASCommonFragment", "hideStatusBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        vASCommonFragment.L = true;
    }

    @Override // com.tencent.mm.ui.y9
    public void N0() throws NoSuchFieldException, SecurityException {
        VASCommonFragment vASCommonFragment = this.f276813y0;
        l0.r rVar = new l0.r(vASCommonFragment.f197740p);
        if (this.f276812x0 == null) {
            androidx.appcompat.app.b bVarG = G();
            if (bVarG != null) {
                this.f276812x0 = new k0.j(bVarG.m());
            } else {
                this.f276812x0 = new k0.j(vASCommonFragment.getActivity());
            }
        }
        MenuInflater menuInflater = this.f276812x0;
        kotlin.jvm.internal.o.d(menuInflater);
        vASCommonFragment.onCreateOptionsMenu(rVar, menuInflater);
        vASCommonFragment.onPrepareOptionsMenu(rVar);
        super.h0(rVar);
    }

    @Override // com.tencent.mm.ui.y9
    public void O0(boolean z16) {
        VASActivity vASActivity = this.f276813y0.f197740p;
        boolean z17 = false;
        if (vASActivity != null && vASActivity.getDisableCommonAreaControl()) {
            z17 = true;
        }
        if (z17) {
            return;
        }
        super.O0(z16);
    }

    @Override // com.tencent.mm.ui.y9
    public boolean W() {
        return true;
    }

    @Override // com.tencent.mm.ui.y9
    public boolean e0() {
        this.f276813y0.getClass();
        return false;
    }

    @Override // com.tencent.mm.ui.y9
    public void f(int i16, int i17, int i18, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        super.f(i16, i17, i18, onMenuItemClickListener);
    }

    @Override // com.tencent.mm.ui.y9
    public void g(int i16, String str, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        super.g(i16, str, i17, onMenuItemClickListener);
    }

    @Override // com.tencent.mm.ui.y9
    public void g0() {
        this.f276813y0.getClass();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean h0(Menu menu) {
        return super.h0(menu);
    }

    @Override // com.tencent.mm.ui.y9
    public void j0() {
        this.f276813y0.getClass();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean l0(Menu menu) {
        super.l0(menu);
        return true;
    }

    @Override // com.tencent.mm.ui.y9
    public void m(View view) {
        this.f276813y0.getClass();
    }

    @Override // com.tencent.mm.ui.y9
    public View n0() {
        VASActivity vASActivity = this.f276813y0.f197740p;
        if (vASActivity != null) {
            return vASActivity.provideCustomActivityContentView();
        }
        return null;
    }

    @Override // com.tencent.mm.ui.y9
    public void q0(int i16) {
        VASCommonFragment vASCommonFragment = this.f276813y0;
        VASActivity vASActivity = vASCommonFragment.f197740p;
        boolean z16 = false;
        if (vASActivity != null && vASActivity.getDisableCommonAreaControl()) {
            z16 = true;
        }
        if (!z16) {
            super.q0(i16);
        } else if (this.F != null) {
            this.N = i16;
            this.O = true;
            this.Q = gk.g(i16);
            this.F.w(new ColorDrawable(this.N));
            P0();
        }
        p55.j jVar = this.f199263u;
        if (jVar != null) {
            jVar.setStart2EndBgColorByActionBar(i16);
        }
        View view = vASCommonFragment.f197745u;
        if (view != null) {
            view.setBackgroundColor(i16);
        }
        View view2 = vASCommonFragment.f197746v;
        if (view2 != null) {
            view2.setBackgroundColor(i16);
        }
    }

    @Override // com.tencent.mm.ui.y9
    public boolean s() {
        return false;
    }

    @Override // com.tencent.mm.ui.y9
    public String v() {
        VASCommonFragment vASCommonFragment = this.f276813y0;
        VASActivity vASActivity = vASCommonFragment.f197740p;
        String name = vASActivity != null ? vASActivity.getClass().getName() : null;
        return name == null ? vASCommonFragment.getClass().getName() : name;
    }

    @Override // com.tencent.mm.ui.y9
    public View w() {
        View view = this.f199229d;
        return view == null ? new View(this.f276813y0.getActivity()) : view;
    }

    @Override // com.tencent.mm.ui.y9
    public AppCompatActivity x() {
        return this.f276813y0.f197740p;
    }

    @Override // com.tencent.mm.ui.y9
    public int y() {
        VASCommonFragment vASCommonFragment = this.f276813y0;
        VASActivity vASActivity = vASCommonFragment.f197740p;
        int i_getCustomBounceId = vASActivity != null ? vASActivity._getCustomBounceId() : -1;
        if (i_getCustomBounceId != -1) {
            return i_getCustomBounceId;
        }
        vASCommonFragment.getClass();
        return R.id.hw_;
    }
}
