package com.tencent.mm.plugin.finder.feed.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.tf2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderOriginalRequestUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderOriginalRequestUI extends MMFinderUI implements com.tencent.mm.modelbase.u0 {

    /* renamed from: q, reason: collision with root package name */
    public final String f103694q = "Finder.FinderOriginalRequestUI";

    /* renamed from: r, reason: collision with root package name */
    public WeImageView f103695r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f103696s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f103697t;

    /* renamed from: u, reason: collision with root package name */
    public LinearLayout f103698u;

    /* renamed from: v, reason: collision with root package name */
    public CheckBox f103699v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f103700w;

    /* renamed from: x, reason: collision with root package name */
    public Button f103701x;

    /* renamed from: y, reason: collision with root package name */
    public Dialog f103702y;

    /* renamed from: z, reason: collision with root package name */
    public int f103703z;

    public final Button T6() {
        Button button = this.f103701x;
        if (button != null) {
            return button;
        }
        kotlin.jvm.internal.o.o("button");
        throw null;
    }

    public final WeImageView U6() {
        WeImageView weImageView = this.f103695r;
        if (weImageView != null) {
            return weImageView;
        }
        kotlin.jvm.internal.o.o("iconIv");
        throw null;
    }

    public final void V6() {
        tf2 tf2Var;
        tf2 tf2Var2;
        int i16 = this.f103703z;
        if (i16 == 1) {
            U6().setImageResource(R.raw.icons_filled_done2);
            U6().setIconColor(getResources().getColor(R.color.f35342m));
            TextView textView = this.f103696s;
            if (textView == null) {
                kotlin.jvm.internal.o.o("titleTv");
                throw null;
            }
            textView.setText(getString(R.string.f47847et2));
            TextView textView2 = this.f103697t;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("descTv");
                throw null;
            }
            textView2.setText(R.string.f47846et1);
            LinearLayout linearLayout = this.f103698u;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("readLayout");
                throw null;
            }
            linearLayout.setVisibility(8);
            T6().setClickable(true);
            T6().setEnabled(true);
            T6().setText(R.string.f46412v5);
            T6().setOnClickListener(new of(this));
            return;
        }
        int integer = 0;
        if (i16 == 0) {
            U6().setImageResource(R.raw.finder_original);
            U6().setIconColor(getResources().getColor(R.color.Orange_100));
            TextView textView3 = this.f103696s;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("titleTv");
                throw null;
            }
            textView3.setText(getString(R.string.esx));
            TextView textView4 = this.f103697t;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("descTv");
                throw null;
            }
            textView4.setText(getString(R.string.esw));
            String string = getString(R.string.esu);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = getString(R.string.est, string);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            com.tencent.mm.plugin.finder.assist.m5 m5Var = com.tencent.mm.plugin.finder.assist.m5.f96902a;
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String str = com.tencent.mm.plugin.finder.assist.m5.f96903b;
            TextView textView5 = this.f103700w;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("readContentTv");
                throw null;
            }
            m5Var.f(context, str, string2, string, textView5, this.f103694q);
            LinearLayout linearLayout2 = this.f103698u;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.o.o("readLayout");
                throw null;
            }
            linearLayout2.setVisibility(0);
            T6().setVisibility(0);
            T6().setText(R.string.esv);
            T6().setOnClickListener(new qf(this));
            return;
        }
        U6().setImageResource(R.raw.icons_filled_error);
        U6().setIconColor(getResources().getColor(R.color.Orange_100));
        TextView textView6 = this.f103696s;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        textView6.setText(R.string.et8);
        String string3 = getString(R.string.esu);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        com.tencent.mm.plugin.finder.assist.m5 m5Var2 = com.tencent.mm.plugin.finder.assist.m5.f96902a;
        k12.b bVar = k12.b.f285577e;
        q12.b bVarV2 = k12.a.v2(bVar, false, 1, null);
        if (((bVarV2 == null || (tf2Var2 = bVarV2.field_originalInfo) == null) ? 0 : tf2Var2.getInteger(3)) > 0) {
            AppCompatActivity context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            String str2 = com.tencent.mm.plugin.finder.assist.m5.f96903b;
            String string4 = getString(R.string.et7, string3);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            TextView textView7 = this.f103697t;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("descTv");
                throw null;
            }
            m5Var2.f(context2, str2, string4, string3, textView7, this.f103694q);
        } else {
            AppCompatActivity context3 = getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            String str3 = com.tencent.mm.plugin.finder.assist.m5.f96903b;
            Object[] objArr = new Object[2];
            objArr[0] = string3;
            q12.b bVarV22 = k12.a.v2(bVar, false, 1, null);
            if (bVarV22 != null && (tf2Var = bVarV22.field_originalInfo) != null) {
                integer = tf2Var.getInteger(2);
            }
            objArr[1] = String.valueOf(integer);
            String string5 = getString(R.string.et6, objArr);
            kotlin.jvm.internal.o.f(string5, "getString(...)");
            TextView textView8 = this.f103697t;
            if (textView8 == null) {
                kotlin.jvm.internal.o.o("descTv");
                throw null;
            }
            m5Var2.f(context3, str3, string5, string3, textView8, this.f103694q);
        }
        LinearLayout linearLayout3 = this.f103698u;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.o.o("readLayout");
            throw null;
        }
        linearLayout3.setVisibility(8);
        T6().setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b4r;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.plugin.finder.assist.m5 m5Var = com.tencent.mm.plugin.finder.assist.m5.f96902a;
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        if ((bVarV2 != null ? bVarV2.field_originalEntranceFlag : 0) == 3) {
            this.f103703z = 2;
        }
        setActionbarColor(getResources().getColor(R.color.aaw));
        setMMTitle("");
        setBackBtn(new nf(this));
        View viewFindViewById = findViewById(R.id.f42560km4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f103695r = (WeImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.kml);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f103696s = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f42558km2);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f103697t = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f42557km1);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f103698u = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.f42556km0);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f103699v = (CheckBox) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.kmf);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f103700w = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.b5i);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f103701x = (Button) viewFindViewById7;
        CheckBox checkBox = this.f103699v;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("readCheckBox");
            throw null;
        }
        checkBox.setOnCheckedChangeListener(new lf(this));
        LinearLayout linearLayout = this.f103698u;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("readLayout");
            throw null;
        }
        linearLayout.setOnClickListener(new mf(this));
        V6();
        rg0.j1.d().a(3785, this);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        rg0.j1.d().s(3785, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        Dialog dialog = this.f103702y;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            tw4.u7.makeText(this, R.string.eqz, 0).show();
        } else {
            this.f103703z = 1;
            V6();
        }
    }
}
