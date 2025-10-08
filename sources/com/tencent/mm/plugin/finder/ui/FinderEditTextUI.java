package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.widget.edit.FinderEditFooter;
import com.tencent.mm.plugin.finder.widget.edit.FinderEditTextView;
import com.tencent.mm.ui.widget.MMEditText;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderEditTextUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderEditTextUI extends MMFinderUI {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f120878t = 0;

    /* renamed from: q, reason: collision with root package name */
    public FinderEditTextView f120879q;

    /* renamed from: r, reason: collision with root package name */
    public FinderEditFooter f120880r;

    /* renamed from: s, reason: collision with root package name */
    public final String f120881s = "Finder.FinderEditTextUI";

    public final void T6() {
        FinderEditTextView finderEditTextView = this.f120879q;
        if (finderEditTextView == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(finderEditTextView.getText().toString())) {
            finish();
        } else {
            tw4.e1.l(this, R.string.f9e, 0, R.string.f9j, R.string.f9i, true, new z4(this), new a5(this), R.color.f35460cg);
        }
    }

    public final void U6(int i16) {
        int i17 = FinderEditFooter.f128744o;
        if (i16 == 101) {
            FinderEditTextView finderEditTextView = this.f120879q;
            if (finderEditTextView == null) {
                kotlin.jvm.internal.o.o("editView");
                throw null;
            }
            finderEditTextView.setTextGravity(8388611);
        } else if (i16 == 102) {
            FinderEditTextView finderEditTextView2 = this.f120879q;
            if (finderEditTextView2 == null) {
                kotlin.jvm.internal.o.o("editView");
                throw null;
            }
            finderEditTextView2.setTextGravity(1);
        }
        getIntent().putExtra("saveAlign", i16);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ag_;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        addTextOptionMenu(1, getString(R.string.f46473ww), new b5(this), null, com.tencent.mm.ui.xa.GREEN);
        View viewFindViewById = findViewById(R.id.d76);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f120879q = (FinderEditTextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f40748d61);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f120880r = (FinderEditFooter) viewFindViewById2;
        FinderEditTextView finderEditTextView = this.f120879q;
        if (finderEditTextView == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        finderEditTextView.setTextMaxLines(10);
        FinderEditTextView finderEditTextView2 = this.f120879q;
        if (finderEditTextView2 == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        finderEditTextView2.setTextCursorDrawable(R.drawable.afr);
        FinderEditTextView finderEditTextView3 = this.f120879q;
        if (finderEditTextView3 == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        finderEditTextView3.setTextGravity(8388611);
        FinderEditTextView finderEditTextView4 = this.f120879q;
        if (finderEditTextView4 == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        finderEditTextView4.setTextInputType(147457);
        FinderEditTextView finderEditTextView5 = this.f120879q;
        if (finderEditTextView5 == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        String string = getString(R.string.f47874ex2);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        finderEditTextView5.setTextHint(string);
        FinderEditTextView finderEditTextView6 = this.f120879q;
        if (finderEditTextView6 == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        MMEditText mMEditText = finderEditTextView6.f128752e;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
        mMEditText.requestFocus();
        String stringExtra = getIntent().getStringExtra("saveText");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            FinderEditTextView finderEditTextView7 = this.f120879q;
            if (finderEditTextView7 == null) {
                kotlin.jvm.internal.o.o("editView");
                throw null;
            }
            kotlin.jvm.internal.o.d(stringExtra);
            MMEditText mMEditText2 = finderEditTextView7.f128752e;
            if (mMEditText2 == null) {
                kotlin.jvm.internal.o.o("editText");
                throw null;
            }
            mMEditText2.m(stringExtra);
        }
        int intExtra = getIntent().getIntExtra("saveAlign", -1);
        if (intExtra > 0) {
            U6(intExtra);
        }
        showVKB();
        FinderEditFooter finderEditFooter = this.f120880r;
        if (finderEditFooter == null) {
            kotlin.jvm.internal.o.o("editFooter");
            throw null;
        }
        finderEditFooter.setAlignModeChangeListener(new c5(this));
        FinderEditFooter finderEditFooter2 = this.f120880r;
        if (finderEditFooter2 == null) {
            kotlin.jvm.internal.o.o("editFooter");
            throw null;
        }
        finderEditFooter2.setSmileyTextOperationListener(new d5(this));
        setBackBtn(new e5(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        T6();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        initView();
    }
}
