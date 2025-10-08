package com.tencent.mm.plugin.profile.ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import bv4.n0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.g;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.jvm.internal.o;
import lq1.v;
import tw4.a;
import vj.d9;
import yf3.qa;
import yi1.e;

@a(3)
/* loaded from: classes7.dex */
public class DialogContactInfoUI extends ContactInfoUI implements d9 {
    public int V;
    public boolean W = true;
    public boolean X = false;

    @Override // vj.d9
    /* renamed from: J3 */
    public boolean getF103741s() {
        return this.X;
    }

    @Override // com.tencent.mm.plugin.profile.ui.ContactInfoUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.df, R.anim.dd);
    }

    @Override // com.tencent.mm.plugin.profile.ui.ContactInfoUI, com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ViewGroup viewGroup;
        overridePendingTransition(R.anim.df, R.anim.dd);
        super.onCreate(bundle);
        if (!isFragmentMode()) {
            int iK = is4.a.k(a3.f181960a);
            ViewGroup viewGroup2 = (ViewGroup) findViewById(android.R.id.content);
            ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
            layoutParams.height = (iK / 4) * 3;
            viewGroup2.setLayoutParams(layoutParams);
            Window window = getWindow();
            e eVar = e.f437041a;
            eVar.g(window.getDecorView(), is4.a.b(a3.f181960a, 12), true, false);
            window.setBackgroundDrawableResource(R.color.a9e);
            window.getDecorView().setBackgroundColor(is4.a.d(this, R.color.a9e));
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            attributes.gravity = 80;
            window.setAttributes(attributes);
            getWindow().setLayout(-1, -2);
            setFinishOnTouchOutside(true);
            AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.am8);
            if (appBarLayout != null) {
                appBarLayout.a(new g() { // from class: yf3.f7$$a
                    @Override // com.google.android.material.appbar.e
                    public final void a(AppBarLayout appBarLayout2, int i16) {
                        this.f435540a.V = i16;
                    }
                });
                qa qaVar = new qa(this, new di5.a() { // from class: yf3.f7$$b
                    @Override // di5.a
                    public final Object invoke() {
                        return Boolean.valueOf(this.f435541d.V == 0);
                    }
                });
                Activity activity = qaVar.f435861g;
                if (activity == null) {
                    o.o("mActivity");
                    throw null;
                }
                View decorView = activity.getWindow().getDecorView();
                o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup3 = (ViewGroup) decorView;
                qaVar.f435859e = viewGroup3;
                View childAt = viewGroup3.getChildAt(0);
                qaVar.f435860f = childAt;
                ViewGroup viewGroup4 = qaVar.f435859e;
                if (viewGroup4 == null) {
                    o.o("mDecorView");
                    throw null;
                }
                viewGroup4.removeView(childAt);
                qaVar.addView(qaVar.f435860f);
                ViewGroup viewGroup5 = qaVar.f435859e;
                if (viewGroup5 == null) {
                    o.o("mDecorView");
                    throw null;
                }
                viewGroup5.addView(qaVar);
                eVar.g(qaVar.f435860f, is4.a.b(a3.f181960a, 12), true, false);
                int iK2 = is4.a.k(a3.f181960a);
                qaVar.f435864m = iK2;
                qaVar.f435863i = iK2 * 0.3f;
                eVar.g(qaVar, is4.a.b(a3.f181960a, 12), true, false);
            }
        }
        WeImageView weImageView = getController().f199222J;
        if (weImageView != null) {
            weImageView.clearColorFilter();
        }
        WeImageView weImageView2 = getController().f199222J;
        if (weImageView2 != null) {
            weImageView2.setEnableColorFilter(false);
        }
        getController().Q0(is4.a.i(this, oj.C() ? R.drawable.bdg : R.drawable.bdh));
        WeImageView weImageView3 = getController().f199222J;
        if (weImageView3 != null) {
            weImageView3.clearColorFilter();
        }
        WeImageView weImageView4 = getController().f199222J;
        if (weImageView4 != null) {
            weImageView4.setEnableColorFilter(false);
        }
        this.W = getIntent().getBooleanExtra("biz_dialog_show_header_bar", true);
        AppBarLayout appBarLayout2 = (AppBarLayout) findViewById(R.id.am8);
        if (appBarLayout2 != null) {
            appBarLayout2.setTag("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI#AppBarLayout");
        }
        View viewFindViewById = findViewById(R.id.amc);
        if (viewFindViewById != null && this.W) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/DialogContactInfoUI", "setTagToDragBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/DialogContactInfoUI", "setTagToDragBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = findViewById(R.id.amf);
            View viewFindViewById3 = findViewById(R.id.ame);
            viewFindViewById.setTag("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI#DragBarContainer");
            viewFindViewById2.setTag("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI#DragBarLine");
            viewFindViewById3.setTag("com.tencent.mm.plugin.profile.ui.DialogContactInfoUI#DragBarArrow");
        }
        int iB = is4.a.b(this, 64);
        if (isFragmentMode() && (viewGroup = (ViewGroup) findViewById(R.id.hvf)) != null) {
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            layoutParams2.height = iB;
            viewGroup.setLayoutParams(layoutParams2);
        }
        getController().s0(is4.a.b(this, 64), true);
        boolean booleanExtra = getIntent().getBooleanExtra("key_enter_dialog", false);
        this.X = booleanExtra;
        if (booleanExtra) {
            ((kq1.a) ((v) n0.c(v.class))).Kd(this, 46100);
        }
    }
}
