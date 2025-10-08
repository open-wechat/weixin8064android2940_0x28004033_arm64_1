package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.ui.FinderDishesDetailUI;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.finder.feed.m10;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import pp2.l8;
import wq4.kw5;
import wq4.ng2;
import wq4.w85;

/* loaded from: classes2.dex */
public final class b1 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f96213d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f96214e;

    /* renamed from: f, reason: collision with root package name */
    public final int f96215f;

    /* renamed from: g, reason: collision with root package name */
    public ng2 f96216g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f96213d = "Finder.FinderPoiRecommendDishesUIC";
        this.f96214e = new ArrayList();
        this.f96215f = 3;
    }

    public final void B3(View root, l22.c cVar) throws Resources.NotFoundException {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(root, "root");
        if (cVar != null) {
            vc4.c cVar2 = vc4.c.f380935a;
            cVar2.f(root);
            RoundLinearLayout roundLinearLayout = (RoundLinearLayout) root.findViewById(R.id.qn7);
            if (roundLinearLayout != null) {
                float dimension = getContext().getResources().getDimension(R.dimen.f36464bn);
                roundLinearLayout.setCornerRadius(new m10(dimension, dimension, dimension, dimension));
            }
            ImageView imageView = (ImageView) root.findViewById(R.id.qn8);
            TextView textView = (TextView) root.findViewById(R.id.qn_);
            if (textView != null) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity activity = getActivity();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activity, cVar.f295301e));
            }
            if (textView != null) {
                h12.f.f257991a.k(textView, 12.0f, false);
            }
            if (imageView != null) {
                cVar2.f(imageView);
            }
            p1 p1Var = p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new z3(cVar.f295300d, f40.f119622f), p1Var.h(o1.f319036r));
            v0 v0Var = new v0(this, cVar);
            cVarB.getClass();
            cVarB.f247285d = v0Var;
            cVarB.f247291j = new w0(this, cVar);
            cVarB.f247290i = new x0(this, cVar);
            kotlin.jvm.internal.o.d(imageView);
            cVarB.c(imageView);
            imageView.setOnClickListener(new y0(this));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(root, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiRecommendDishesUIC", "bindItem", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/activity/poi/data/FinderPoiDishesData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            root.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(root, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiRecommendDishesUIC", "bindItem", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/activity/poi/data/FinderPoiDishesData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void C3() {
        String strM3;
        String stringExtra;
        if (this.f96216g == null) {
            return;
        }
        kw5 kw5Var = new kw5();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_location");
        String str = "";
        if (byteArrayExtra == null) {
            kw5Var = null;
        } else {
            try {
                kw5Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        ng2 ng2Var = this.f96216g;
        if (ng2Var != null) {
            Intent intent = new Intent();
            if (kw5Var != null) {
                w85 w85Var = (w85) ng2Var.getCustom(4);
                kw5Var.set(5, w85Var != null ? w85Var.getString(2) : null);
            }
            intent.putExtra("key_location", kw5Var != null ? kw5Var.toByteArray() : null);
            w85 w85Var2 = (w85) ng2Var.getCustom(4);
            intent.putExtra("key_topic_id", w85Var2 != null ? Long.valueOf(w85Var2.getLong(3)) : null);
            w85 w85Var3 = (w85) ng2Var.getCustom(4);
            intent.putExtra("key_recommend_dishes_detail_by_pass", w85Var3 != null ? w85Var3.getString(4) : null);
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            u0 u0Var = (u0) zVar.a((AppCompatActivity) context).e(u0.class);
            if (u0Var == null || (strM3 = u0Var.M3()) == null) {
                strM3 = "";
            }
            intent.putExtra("key_sns_feed_id", strM3);
            Intent intent2 = getIntent();
            if (intent2 != null && (stringExtra = intent2.getStringExtra("key_extra_info")) != null) {
                str = stringExtra;
            }
            intent.putExtra("key_extra_info", str);
            Intent intent3 = getIntent();
            Serializable serializableExtra = intent3 != null ? intent3.getSerializableExtra("key_from_type") : null;
            intent.putExtra("key_from_type", serializableExtra instanceof l8 ? (l8) serializableExtra : null);
            intent.putExtra("key_half_screen_mode", getIntent().getSerializableExtra("key_half_screen_mode"));
            Intent intent4 = getIntent();
            intent.putExtra("key_from_object_id", intent4 != null ? intent4.getLongExtra("key_from_object_id", 0L) : 0L);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Activity context2 = getContext();
            j0Var.getClass();
            kotlin.jvm.internal.o.g(context2, "context");
            intent.setClass(context2, FinderDishesDetailUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterRecommendDishesDetailUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterRecommendDishesDetailUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.K3).getValue()).p()).intValue() == 0) {
            View viewFindViewById = findViewById(R.id.f39070du2);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiRecommendDishesUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiRecommendDishesUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.qna);
            if (relativeLayout == null) {
                return;
            }
            relativeLayout.setVisibility(8);
        }
    }
}
