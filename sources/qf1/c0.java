package qf1;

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
import com.tencent.mm.plugin.audio.view.BizAudioPlayerDraggableLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vas.VASCommonFragment;
import j45.o0;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public final class c0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public VASCommonFragment f336447d;

    /* renamed from: e, reason: collision with root package name */
    public int f336448e;

    /* renamed from: f, reason: collision with root package name */
    public v f336449f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f336450g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f336451h;

    /* renamed from: i, reason: collision with root package name */
    public String f336452i;

    /* renamed from: m, reason: collision with root package name */
    public int f336453m;

    /* renamed from: n, reason: collision with root package name */
    public final String f336454n;

    /* renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f336455o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f336451h = true;
        this.f336452i = "";
        this.f336454n = "MicroMsg.BizAudioPlayerDrawerUIC";
        this.f336455o = new CopyOnWriteArrayList();
    }

    public final void B3(Intent intent, int i16, w tingPlayerDrawerType) throws Resources.NotFoundException {
        String stringExtra;
        String stringExtra2;
        boolean z16;
        v vVar;
        View view;
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(tingPlayerDrawerType, "tingPlayerDrawerType");
        w wVar = w.f336492d;
        String str = "";
        if (tingPlayerDrawerType != wVar ? (stringExtra = intent.getStringExtra("Contact_User")) == null : (stringExtra = intent.getStringExtra("finder_username")) == null) {
            stringExtra = "";
        }
        this.f336452i = stringExtra;
        if (tingPlayerDrawerType != wVar ? (stringExtra2 = intent.getStringExtra("Contact_Scene_Note")) != null : (stringExtra2 = intent.getStringExtra("key_extra_info")) != null) {
            str = stringExtra2;
        }
        int iHashCode = (this.f336452i + tingPlayerDrawerType + str).hashCode();
        int i17 = this.f336448e;
        int i18 = R.color.f35332c;
        if (i17 == iHashCode) {
            if (tingPlayerDrawerType != w.f336493e) {
                i18 = R.color.f35335f;
            }
            v vVar2 = this.f336449f;
            Object headerComponent = vVar2 != null ? vVar2.getHeaderComponent() : null;
            rf1.e eVar = headerComponent instanceof rf1.e ? (rf1.e) headerComponent : null;
            if (eVar != null) {
                eVar.f(i18);
            }
            v vVar3 = this.f336449f;
            if (vVar3 != null) {
                vVar3.j(-vVar3.edgeAttached, false);
                return;
            }
            return;
        }
        w wVar2 = w.f336493e;
        int i19 = tingPlayerDrawerType == wVar2 ? R.color.f35332c : R.color.f35335f;
        v vVar4 = this.f336449f;
        if (vVar4 == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setId(R.id.sfk);
            frameLayout.setBackgroundColor(frameLayout.getContext().getResources().getColor(R.color.a9e));
            this.f336450g = frameLayout;
            float fN = i16 > 0 ? i16 : (float) (oj.n(1.0f) * 0.7d);
            f fVar = new f();
            fVar.f336459a = fN;
            z16 = true;
            fVar.f336460b = new rf1.e(getContext(), i19, 0, 0, false, 28, null);
            FrameLayout frameLayout2 = this.f336450g;
            kotlin.jvm.internal.o.d(frameLayout2);
            fVar.f336461c = new rf1.a(frameLayout2);
            ((HashSet) fVar.f336462d).add(new x(this));
            View viewFindViewById = findViewById(android.R.id.content);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            ViewGroup viewGroup = (ViewGroup) viewFindViewById;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (fVar.f336459a == 0.0f) {
                throw new IllegalStateException("expandHeight should not be zero");
            }
            v vVar5 = new v(context, fVar);
            viewGroup.removeView(vVar5);
            viewGroup.addView(vVar5);
            this.f336449f = vVar5;
            vVar5.setOnDrawerDetach(new y(this));
        } else {
            z16 = true;
            rf1.g headerComponent2 = vVar4.getHeaderComponent();
            rf1.e eVar2 = headerComponent2 instanceof rf1.e ? (rf1.e) headerComponent2 : null;
            if (eVar2 != null) {
                eVar2.f(i19);
            }
            if (i16 > 0 && (vVar = this.f336449f) != null) {
                vVar.setExpandHeight(i16);
            }
        }
        intent.putExtra("key_is_auto_report", false);
        intent.putExtra("key_enter_dialog", z16);
        i2 i2VarBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
        FrameLayout frameLayout3 = this.f336450g;
        if (frameLayout3 != null) {
            frameLayout3.removeAllViews();
        }
        VASCommonFragment vASCommonFragmentB = o0.b(tingPlayerDrawerType == wVar ? "com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI" : "com.tencent.mm.plugin.profile.ui.DialogContactInfoUI", intent, false, 4, null);
        this.f336447d = vASCommonFragmentB;
        vASCommonFragmentB.V(new z(this));
        v vVar6 = this.f336449f;
        if (vVar6 != null) {
            vVar6.setContentReachTop(new a0(tingPlayerDrawerType, this));
        }
        VASCommonFragment vASCommonFragment = this.f336447d;
        kotlin.jvm.internal.o.d(vASCommonFragment);
        i2VarBeginTransaction.k(R.id.sfk, vASCommonFragment, null);
        i2VarBeginTransaction.f();
        this.f336448e = iHashCode;
        if (tingPlayerDrawerType == wVar2) {
            VASCommonFragment vASCommonFragment2 = this.f336447d;
            AppBarLayout appBarLayout = (vASCommonFragment2 == null || (view = vASCommonFragment2.f197756i) == null) ? null : (AppBarLayout) view.findViewWithTag("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI#AppBarLayout");
            StringBuilder sb6 = new StringBuilder("appBarLayout is null? ");
            sb6.append(appBarLayout == null ? z16 : false);
            m2.j(this.f336454n, sb6.toString(), null);
            if (appBarLayout != null) {
                appBarLayout.a(new b0(this));
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws Resources.NotFoundException {
        v vVar = this.f336449f;
        if (!(vVar != null ? vVar.isDrawerOpen : false)) {
            return super.onBackPressed();
        }
        if (vVar != null) {
            int i16 = BizAudioPlayerDraggableLayout.f86974u;
            vVar.j(vVar.edgeAttached, true);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f336449f = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws Resources.NotFoundException {
        if (this.f336451h) {
            this.f336451h = false;
            return;
        }
        v vVar = this.f336449f;
        if (vVar != null) {
            int i16 = BizAudioPlayerDraggableLayout.f86974u;
            vVar.j(0, false);
        }
    }
}
