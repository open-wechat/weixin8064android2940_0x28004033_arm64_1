package d94;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.i2;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vas.VASCommonFragment;
import j45.o0;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public final class i0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public VASCommonFragment f209284d;

    /* renamed from: e, reason: collision with root package name */
    public int f209285e;

    /* renamed from: f, reason: collision with root package name */
    public b0 f209286f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f209287g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f209288h;

    /* renamed from: i, reason: collision with root package name */
    public String f209289i;

    /* renamed from: m, reason: collision with root package name */
    public int f209290m;

    /* renamed from: n, reason: collision with root package name */
    public final String f209291n;

    /* renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f209292o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f209288h = true;
        this.f209289i = "";
        this.f209291n = "TingPlayerDrawerUIC";
        this.f209292o = new CopyOnWriteArrayList();
    }

    public final void B3(Intent intent, int i16, c0 tingPlayerDrawerType) throws Resources.NotFoundException {
        String stringExtra;
        String stringExtra2;
        boolean z16;
        b0 b0Var;
        View view;
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(tingPlayerDrawerType, "tingPlayerDrawerType");
        c0 c0Var = c0.f209260d;
        String str = "";
        if (tingPlayerDrawerType != c0Var ? (stringExtra = intent.getStringExtra("Contact_User")) == null : (stringExtra = intent.getStringExtra("finder_username")) == null) {
            stringExtra = "";
        }
        this.f209289i = stringExtra;
        if (tingPlayerDrawerType != c0Var ? (stringExtra2 = intent.getStringExtra("Contact_Scene_Note")) != null : (stringExtra2 = intent.getStringExtra("key_extra_info")) != null) {
            str = stringExtra2;
        }
        int iHashCode = (this.f209289i + tingPlayerDrawerType + str).hashCode();
        int i17 = this.f209285e;
        int i18 = R.color.f35332c;
        if (i17 == iHashCode) {
            if (tingPlayerDrawerType != c0.f209261e) {
                i18 = R.color.f35335f;
            }
            b0 b0Var2 = this.f209286f;
            Object headerComponent = b0Var2 != null ? b0Var2.getHeaderComponent() : null;
            e94.e eVar = headerComponent instanceof e94.e ? (e94.e) headerComponent : null;
            if (eVar != null) {
                eVar.f(i18);
            }
            b0 b0Var3 = this.f209286f;
            if (b0Var3 != null) {
                b0Var3.j(-b0Var3.edgeAttached, false);
                return;
            }
            return;
        }
        c0 c0Var2 = c0.f209261e;
        int i19 = tingPlayerDrawerType == c0Var2 ? R.color.f35332c : R.color.f35335f;
        b0 b0Var4 = this.f209286f;
        if (b0Var4 == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setId(R.id.o9m);
            frameLayout.setBackgroundColor(frameLayout.getContext().getResources().getColor(R.color.a9e));
            this.f209287g = frameLayout;
            float fN = i16 > 0 ? i16 : (float) (oj.n(1.0f) * 0.7d);
            l lVar = new l();
            lVar.f209296a = fN;
            z16 = true;
            lVar.f209297b = new e94.e(getContext(), i19, 0, 0, false, 28, null);
            FrameLayout frameLayout2 = this.f209287g;
            kotlin.jvm.internal.o.d(frameLayout2);
            lVar.f209298c = new e94.a(frameLayout2);
            ((HashSet) lVar.f209299d).add(new d0(this));
            View viewFindViewById = findViewById(android.R.id.content);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            ViewGroup viewGroup = (ViewGroup) viewFindViewById;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (lVar.f209296a == 0.0f) {
                throw new IllegalStateException("expandHeight should not be zero");
            }
            b0 b0Var5 = new b0(context, lVar);
            viewGroup.removeView(b0Var5);
            viewGroup.addView(b0Var5);
            this.f209286f = b0Var5;
            b0Var5.setOnDrawerDetach(new e0(this));
        } else {
            z16 = true;
            e94.g headerComponent2 = b0Var4.getHeaderComponent();
            e94.e eVar2 = headerComponent2 instanceof e94.e ? (e94.e) headerComponent2 : null;
            if (eVar2 != null) {
                eVar2.f(i19);
            }
            if (i16 > 0 && (b0Var = this.f209286f) != null) {
                b0Var.setExpandHeight(i16);
            }
        }
        intent.putExtra("key_is_auto_report", false);
        intent.putExtra("key_enter_dialog", z16);
        i2 i2VarBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
        FrameLayout frameLayout3 = this.f209287g;
        if (frameLayout3 != null) {
            frameLayout3.removeAllViews();
        }
        VASCommonFragment vASCommonFragmentB = o0.b(tingPlayerDrawerType == c0Var ? "com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI" : "com.tencent.mm.plugin.profile.ui.DialogContactInfoUI", intent, false, 4, null);
        this.f209284d = vASCommonFragmentB;
        vASCommonFragmentB.V(new f0(this));
        b0 b0Var6 = this.f209286f;
        if (b0Var6 != null) {
            b0Var6.setContentReachTop(new g0(tingPlayerDrawerType, this));
        }
        VASCommonFragment vASCommonFragment = this.f209284d;
        kotlin.jvm.internal.o.d(vASCommonFragment);
        i2VarBeginTransaction.k(R.id.o9m, vASCommonFragment, null);
        i2VarBeginTransaction.f();
        this.f209285e = iHashCode;
        if (tingPlayerDrawerType == c0Var2) {
            VASCommonFragment vASCommonFragment2 = this.f209284d;
            AppBarLayout appBarLayout = (vASCommonFragment2 == null || (view = vASCommonFragment2.f197756i) == null) ? null : (AppBarLayout) view.findViewWithTag("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI#AppBarLayout");
            StringBuilder sb6 = new StringBuilder("appBarLayout is null? ");
            sb6.append(appBarLayout == null ? z16 : false);
            m2.j(this.f209291n, sb6.toString(), null);
            if (appBarLayout != null) {
                appBarLayout.a(new h0(this));
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws Resources.NotFoundException {
        b0 b0Var = this.f209286f;
        if (!(b0Var != null ? b0Var.isDrawerOpen : false)) {
            return super.onBackPressed();
        }
        if (b0Var != null) {
            int i16 = TingPlayerDraggableLayout.f164854u;
            b0Var.j(b0Var.edgeAttached, true);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f209286f = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws Resources.NotFoundException {
        if (this.f209288h) {
            this.f209288h = false;
            return;
        }
        b0 b0Var = this.f209286f;
        if (b0Var != null) {
            int i16 = TingPlayerDraggableLayout.f164854u;
            b0Var.j(0, false);
        }
    }
}
