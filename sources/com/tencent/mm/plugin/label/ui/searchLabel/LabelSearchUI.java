package com.tencent.mm.plugin.label.ui.searchLabel;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.k7;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import kz2.r;
import r4.b;
import rz2.c;
import rz2.d;
import rz2.e;
import rz2.f;
import rz2.g;
import rz2.h;
import rz2.i;
import rz2.j;

/* loaded from: classes10.dex */
public class LabelSearchUI extends MMActivity implements w3 {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f134896u = 0;

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f134897e;

    /* renamed from: h, reason: collision with root package name */
    public k7 f134900h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f134901i;

    /* renamed from: n, reason: collision with root package name */
    public Button f134903n;

    /* renamed from: o, reason: collision with root package name */
    public c f134904o;

    /* renamed from: q, reason: collision with root package name */
    public View f134906q;

    /* renamed from: r, reason: collision with root package name */
    public z3 f134907r;

    /* renamed from: t, reason: collision with root package name */
    public TextView f134909t;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f134898f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public int f134899g = -1;

    /* renamed from: m, reason: collision with root package name */
    public boolean f134902m = false;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f134905p = null;

    /* renamed from: s, reason: collision with root package name */
    public boolean f134908s = true;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bnc;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        TextView textView = (TextView) findViewById(R.id.dg6);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(textView, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI", "hideViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(textView, "com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI", "hideViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f134897e = (RecyclerView) findViewById(R.id.hsb);
        TextView textView2 = (TextView) findViewById(R.id.dg6);
        this.f134901i = textView2;
        textView2.setText(R.string.f45868eu);
        this.f134899g = getIntent().getIntExtra("edit_mode_state", -1);
        this.f134905p = r.aa().r1();
        c cVar = new c(getContext());
        this.f134904o = cVar;
        cVar.f351158q = true;
        cVar.f351159r = getIntent().getBooleanExtra("contact_search_label_show_member_count", false);
        this.f134904o.f351160s = getIntent().getBooleanExtra("contact_search_label_enable_choose_empty_label", true);
        this.f134908s = getIntent().getBooleanExtra("contact_search_label_need_toast_after_choose", true);
        String stringExtra = getIntent().getStringExtra("contact_has_choose_label_list");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f134898f.clear();
            this.f134898f.addAll(x8.O1(stringExtra, ","));
            if (!this.f134898f.isEmpty()) {
                this.f134904o.f351151g = this.f134898f;
            }
        }
        this.f134897e.setAdapter(this.f134904o);
        this.f134897e.setLayoutManager(new LinearLayoutManager(this));
        this.f134897e.setHasFixedSize(true);
        this.f134904o.x(this.f134905p);
        k7 k7Var = new k7(true, false);
        this.f134900h = k7Var;
        k7Var.c(true);
        this.f134900h.f197210c = true;
        this.f134906q = findViewById(R.id.f40748d61);
        this.f134900h.q(getResources().getString(R.string.g9m));
        this.f134904o.f351155n = this.f134905p;
        View view = this.f134906q;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k7 k7Var2 = this.f134900h;
        k7Var2.f197222o = new d(this);
        k7Var2.f197216i = new e(this);
        addSearchMenu(true, k7Var2);
        this.f134909t = (TextView) findViewById(R.id.gx7);
        Button button = (Button) findViewById(R.id.jbm);
        this.f134903n = button;
        button.setText(getResources().getString(R.string.f46464wm));
        this.f134909t.setOnClickListener(new f(this));
        this.f134903n.setOnClickListener(new g(this));
        new o55.r(getContext());
        this.f134904o.f351161t = new h(this);
        setBackBtn(new i(this));
        this.f134897e.setVisibility(4);
        ViewGroup.LayoutParams layoutParams = this.f134897e.getLayoutParams();
        if ((this.f134899g == 0) && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            this.f134897e.setLayoutParams(layoutParams);
        }
        if (this.f134904o.getItemCount() == 0) {
            this.f134901i.setSingleLine(false);
            this.f134901i.setPadding(40, 0, 40, 0);
            this.f134901i.setVisibility(0);
        }
        z3 z3Var = new z3(this);
        this.f134907r = z3Var;
        z3Var.f197543b = this;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        ObjectAnimator objectAnimatorOfFloat;
        m2.j("MicroMsg.LabelSearchUI", "onKeyboardHeightChanged, height:%s", Integer.valueOf(i16));
        View view = this.f134906q;
        if (view == null) {
            m2.j("MicroMsg.LabelSearchUI", "moveViewUppos, container: isNull", null);
            return;
        }
        if (i16 > 0) {
            if (view.getTranslationY() != 0.0f) {
                view.setTranslationY(0.0f);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -i16);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), 0.0f);
        }
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new b());
        objectAnimatorOfFloat.addUpdateListener(new j(this));
        objectAnimatorOfFloat.start();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        z3 z3Var = this.f134907r;
        if (z3Var != null) {
            z3Var.d();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        z3 z3Var = this.f134907r;
        if (z3Var == null || !z16) {
            return;
        }
        z3Var.e();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
    }
}
