package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import com.tencent.mm.plugin.backup.roambackup.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.k7;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.n;
import ph1.u;
import ph5.h0;
import rd5.t0;
import sh1.d3;
import sh1.g3;
import sh1.i3;
import sh1.k3;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "sh1/c3", "sh1/d3", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class SelectContactUI extends MMActivity {

    /* renamed from: y */
    public static final int[] f87428y = {131072, 131075, 131081};

    /* renamed from: e */
    public RelativeLayout f87429e;

    /* renamed from: f */
    public ListView f87430f;

    /* renamed from: g */
    public TextView f87431g;

    /* renamed from: h */
    public WeImageView f87432h;

    /* renamed from: i */
    public RecyclerView f87433i;

    /* renamed from: m */
    public RecyclerView f87434m;

    /* renamed from: n */
    public LinearLayout f87435n;

    /* renamed from: o */
    public Button f87436o;

    /* renamed from: p */
    public TextView f87437p;

    /* renamed from: q */
    public TextView f87438q;

    /* renamed from: r */
    public LinearLayoutManager f87439r;

    /* renamed from: s */
    public GridLayoutManager f87440s;

    /* renamed from: u */
    public d3 f87442u;

    /* renamed from: v */
    public u f87443v;

    /* renamed from: t */
    public final oh5.g f87441t = oh5.h.a(new k3(this));

    /* renamed from: w */
    public final ArrayList f87444w = new ArrayList();

    /* renamed from: x */
    public long f87445x = 999;

    public static final void K6(final SelectContactUI selectContactUI) {
        ((k7) ((n) selectContactUI.f87441t).getValue()).b();
        ListView listView = selectContactUI.f87430f;
        if (listView == null) {
            o.o("searchResultLv");
            throw null;
        }
        listView.setVisibility(8);
        RelativeLayout relativeLayout = selectContactUI.f87429e;
        if (relativeLayout == null) {
            o.o("mainContentRl");
            throw null;
        }
        relativeLayout.setVisibility(0);
        selectContactUI.removeAllOptionMenu();
        selectContactUI.getController().y0(selectContactUI.getString(R.string.mvh), new Runnable() { // from class: sh1.e3
            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = SelectContactUI.f87428y;
                this.f356207d.L6();
            }
        });
        selectContactUI.setMMTitle(R.string.mzg);
    }

    public final void L6() {
        finish();
        overridePendingTransition(R.anim.q, R.anim.dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxn;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtnVisible(false);
        getController().y0(getString(R.string.mvh), new Runnable() { // from class: sh1.h3
            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = SelectContactUI.f87428y;
                this.f356250d.L6();
            }
        });
        setNavigationbarColor(getColor(R.color.af_));
        setMMTitle(R.string.mzg);
        String stringExtra = getIntent().getStringExtra("contactAdapterClass");
        if (stringExtra == null) {
            m2.e("MicroMsg.SelectContactUI", "Adapter class must not be null", null);
            L6();
            return;
        }
        long longExtra = getIntent().getLongExtra("reportPageId", 999L);
        this.f87445x = longExtra;
        if (longExtra == 999) {
            m2.e("MicroMsg.SelectContactUI", "Fail to get report page id from intent", null);
        }
        z1.b(z1.f87555a, this.f87445x, 1L, null, 4, null);
        View viewFindViewById = findViewById(R.id.s4g);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87429e = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.s4k);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87430f = (ListView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.s4p);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f87431g = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.s4n);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f87432h = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.s4h);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f87433i = (RecyclerView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.s4c);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f87434m = (RecyclerView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.s4b);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f87435n = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.s4f);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f87436o = (Button) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.s4e);
        o.f(viewFindViewById9, "findViewById(...)");
        this.f87437p = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.s4l);
        o.f(viewFindViewById10, "findViewById(...)");
        this.f87438q = (TextView) viewFindViewById10;
        ((LinearLayout) findViewById(R.id.s4j)).setOnClickListener(new i3(this));
        ((LinearLayout) findViewById(R.id.s4m)).setOnClickListener(new View.OnClickListener() { // from class: sh1.j3
            @Override // android.view.View.OnClickListener
            public final void onClick(View p06) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(p06);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                kotlin.jvm.internal.o.g(p06, "p0");
                int[] iArr = SelectContactUI.f87428y;
                SelectContactUI selectContactUI = this.f356275d;
                View viewInflate = LayoutInflater.from(selectContactUI.getContext()).inflate(R.layout.dvv, (ViewGroup) null);
                PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -2);
                ListView listView = (ListView) viewInflate.findViewById(R.id.s73);
                ph1.u uVar = selectContactUI.f87443v;
                kotlin.jvm.internal.o.d(uVar);
                listView.setAdapter((ListAdapter) uVar.getSortTypeAdapter());
                listView.setOnItemClickListener(new u3(selectContactUI, popupWindow));
                View viewFindViewById11 = selectContactUI.findViewById(R.id.s4i);
                popupWindow.setOutsideTouchable(true);
                popupWindow.setFocusable(true);
                popupWindow.setOnDismissListener(new w3(viewFindViewById11, selectContactUI));
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById11, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI", "showSortPopWindow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById11.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById11, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI", "showSortPopWindow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                kw4.a.b(viewFindViewById11, 0.0f, 0L, null, 7, null);
                WeImageView weImageView = selectContactUI.f87432h;
                if (weImageView == null) {
                    kotlin.jvm.internal.o.o("sortTypeIv");
                    throw null;
                }
                weImageView.setImageResource(R.raw.arrow_up);
                popupWindow.setAnimationStyle(R.style.yd);
                popupWindow.showAsDropDown(p06);
                ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        RecyclerView recyclerView = this.f87433i;
        if (recyclerView == null) {
            o.o("contactRv");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f87439r = new LinearLayoutManager(this, 0, false);
        ((WindowManager) getSystemService("window")).getDefaultDisplay().getRealSize(new Point());
        this.f87440s = new GridLayoutManager(this, Math.max((int) (r3.x / ((2 * getResources().getDimension(R.dimen.akx)) + getResources().getDimension(R.dimen.akw))), 1));
        RecyclerView recyclerView2 = this.f87434m;
        if (recyclerView2 == null) {
            o.o("avatarRv");
            throw null;
        }
        LinearLayoutManager linearLayoutManager = this.f87439r;
        if (linearLayoutManager == null) {
            o.o("avatarLayoutManagerLinear");
            throw null;
        }
        recyclerView2.setLayoutManager(linearLayoutManager);
        r3 r3VarG = r3.g(this, getString(R.string.mwe), false, 3, null);
        String[] stringArrayExtra = getIntent().getStringArrayExtra("already_select_contact");
        if (stringArrayExtra != null) {
            h0.v(this.f87444w, stringArrayExtra);
        }
        Intent intent = getIntent();
        o.f(intent, "getIntent(...)");
        ((t0) t0.f344539d).p(new g3(this, stringExtra, intent, r3VarG));
    }
}
