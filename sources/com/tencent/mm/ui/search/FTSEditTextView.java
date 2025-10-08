package com.tencent.mm.ui.search;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import q35.a;
import q35.b;
import q35.c;
import q35.e;
import q35.f;
import q35.g;
import q35.h;
import q35.i;
import q35.j;
import q35.k;
import q35.l;
import q35.m;
import q35.n;
import q35.w;
import qy1.d;

/* loaded from: classes13.dex */
public class FTSEditTextView extends LinearLayout {
    public static final /* synthetic */ int I = 0;
    public final int A;
    public k B;
    public boolean C;
    public final View.OnClickListener D;
    public m E;
    public final ArrayList F;
    public n G;
    public final View.OnFocusChangeListener H;

    /* renamed from: d */
    public WeImageView f196597d;

    /* renamed from: e */
    public View f196598e;

    /* renamed from: f */
    public ImageButton f196599f;

    /* renamed from: g */
    public EditText f196600g;

    /* renamed from: h */
    public List f196601h;

    /* renamed from: i */
    public TextView f196602i;

    /* renamed from: m */
    public TextView f196603m;

    /* renamed from: n */
    public TextView f196604n;

    /* renamed from: o */
    public LinearLayout f196605o;

    /* renamed from: p */
    public String f196606p;

    /* renamed from: q */
    public String f196607q;

    /* renamed from: r */
    public View f196608r;

    /* renamed from: s */
    public boolean f196609s;

    /* renamed from: t */
    public boolean f196610t;

    /* renamed from: u */
    public boolean f196611u;

    /* renamed from: v */
    public boolean f196612v;

    /* renamed from: w */
    public int f196613w;

    /* renamed from: x */
    public String f196614x;

    /* renamed from: y */
    public TextView f196615y;

    /* renamed from: z */
    public View f196616z;

    public FTSEditTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f196609s = true;
        this.f196610t = false;
        this.f196611u = false;
        this.f196612v = false;
        this.f196613w = 0;
        this.f196614x = "";
        this.A = 2;
        this.D = new i(this);
        this.F = new ArrayList();
        this.G = n.UserInput;
        this.H = new a(this);
        j(attributeSet);
    }

    public static void a(FTSEditTextView fTSEditTextView) {
        String inEditTextQuery = fTSEditTextView.getInEditTextQuery();
        String totalQuery = fTSEditTextView.getTotalQuery();
        m mVar = fTSEditTextView.E;
        if (mVar != null) {
            mVar.p2(totalQuery, inEditTextQuery, fTSEditTextView.f196601h, fTSEditTextView.G);
        }
        if (inEditTextQuery.length() == 0) {
            if (x8.K0(fTSEditTextView.f196606p)) {
                fTSEditTextView.f196600g.setHint(fTSEditTextView.f196607q);
            } else {
                fTSEditTextView.f196600g.setHint(fTSEditTextView.f196606p);
            }
        }
        Iterator it = fTSEditTextView.F.iterator();
        while (it.hasNext()) {
            ((l) it.next()).p2(totalQuery, inEditTextQuery, fTSEditTextView.f196601h, fTSEditTextView.G);
        }
    }

    public static int getSearchInputType() {
        return d.g().i("clicfg_websearch_input_type", 0, true, true);
    }

    public boolean b() {
        return false;
    }

    public final void c() {
        LinearLayout linearLayout = this.f196605o;
        EditText editText = getEditText();
        if (linearLayout == null || editText == null || editText.isFocused()) {
            return;
        }
        if (editText.getPaint().measureText(editText.getText().toString()) > ((float) (editText.getWidth() - is4.a.b(getContext(), 4)))) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
    }

    public void d() {
        this.f196600g.clearFocus();
    }

    public void e() {
        this.G = n.ClearText;
        if (this.f196609s) {
            ((ArrayList) this.f196601h).clear();
        }
        this.f196600g.setText("");
        if (x8.K0(this.f196606p)) {
            this.f196600g.setHint(this.f196607q);
        } else {
            this.f196600g.setHint(this.f196606p);
        }
        this.f196599f.setVisibility(8);
        v();
        this.G = n.UserInput;
    }

    public void f() {
        if (this.f196611u) {
            this.f196599f.setVisibility(0);
        } else {
            this.f196599f.setVisibility(8);
        }
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.FTS.FTSEditTextView", "hideClearBtn\uff0c forceEditToBeTextView = %s. forceShowClearBtn = %s", new c4(), Boolean.valueOf(this.f196611u));
    }

    public void g() {
        this.f196597d.setVisibility(8);
    }

    public ImageButton getClearBtn() {
        return this.f196599f;
    }

    public EditText getEditText() {
        return this.f196600g;
    }

    public int getHighlightColor() {
        return this.f196600g.getHighlightColor();
    }

    public View getIconMargin() {
        return this.f196598e;
    }

    public WeImageView getIconView() {
        return this.f196597d;
    }

    public String getInEditTextQuery() {
        return this.f196600g.getText().toString().trim();
    }

    public int getLimitInputLength() {
        return 100;
    }

    public String getRecommendSearchHint() {
        return this.f196606p;
    }

    public View getSearchDone() {
        return this.f196615y;
    }

    public View getSearchInputBackground() {
        return this.f196616z;
    }

    public List<w> getTagList() {
        return this.f196601h;
    }

    public View getTagPanel() {
        return this.f196608r;
    }

    public n getTextChangeStatus() {
        return this.G;
    }

    public String getTotalQuery() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = ((ArrayList) this.f196601h).iterator();
        while (it.hasNext()) {
            stringBuffer.append(((w) it.next()).Y0());
            stringBuffer.append(" ");
        }
        stringBuffer.append(this.f196600g.getText().toString());
        return stringBuffer.toString().trim();
    }

    public void h() {
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f196600g.getWindowToken(), 0);
    }

    public void i(int i16) {
        if (i16 == this.A) {
            LayoutInflater.from(getContext()).inflate(R.layout.bc3, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.bc4, (ViewGroup) this, true);
        }
    }

    public void j(AttributeSet attributeSet) {
        int i16;
        ImageButton imageButton;
        this.f196613w = getSearchInputType();
        if (getContext() instanceof Activity) {
            this.C = ((Activity) getContext()).getIntent().getBooleanExtra("fts_need_sos_edittext_tobe_touch_only", false);
        }
        int[] iArr = hh0.a.f261577g;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, iArr);
            i16 = typedArrayObtainStyledAttributes.getInt(4, 0);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            i16 = 0;
        }
        i(i16);
        this.f196608r = findViewById(R.id.nx3);
        this.f196597d = (WeImageView) findViewById(R.id.h5n);
        this.f196600g = (EditText) findViewById(R.id.d98);
        this.f196599f = (ImageButton) findViewById(R.id.bxn);
        this.f196602i = (TextView) findViewById(R.id.nvv);
        this.f196603m = (TextView) findViewById(R.id.nvz);
        this.f196604n = (TextView) findViewById(R.id.nw3);
        this.f196605o = (LinearLayout) findViewById(R.id.rfy);
        this.f196616z = findViewById(R.id.mek);
        this.f196598e = findViewById(R.id.h79);
        this.f196615y = (TextView) findViewById(R.id.mdx);
        LinearLayout linearLayout = this.f196605o;
        if (linearLayout != null && i16 == 3) {
            linearLayout.setBackgroundResource(R.drawable.ud);
        }
        this.f196600g.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, iArr);
            int i17 = typedArrayObtainStyledAttributes2.getInt(0, 0);
            if (i17 != 0) {
                this.f196600g.setHintTextColor(i17);
            }
            int i18 = typedArrayObtainStyledAttributes2.getInt(3, 0);
            if (i18 != 0) {
                this.f196600g.setTextColor(i18);
            }
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
            if (resourceId != 0 && (imageButton = this.f196599f) != null) {
                imageButton.setImageResource(resourceId);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        TextView textView = this.f196615y;
        if (textView != null) {
            textView.setTextSize(0, is4.a.f(getContext(), R.dimen.gz) * is4.a.m(getContext()));
        }
        this.f196601h = new ArrayList();
        this.f196600g.setOnKeyListener(new b(this));
        this.f196600g.addTextChangedListener(new c(this));
        this.f196600g.setOnFocusChangeListener(this.H);
        this.f196600g.setOnEditorActionListener(new q35.d(this));
        EditText editText = this.f196600g;
        if (editText instanceof MMEditText) {
            ((MMEditText) editText).setSizeChangeListener(new e(this));
        } else {
            m2.e("MicroMsg.FTS.FTSEditTextView", "init: editText is not MMEditText", null);
        }
        WeImageView weImageView = this.f196597d;
        if (weImageView != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) weImageView.getLayoutParams();
            if (b()) {
                layoutParams.width = (int) (getResources().getDimension(R.dimen.cz) * is4.a.q(getContext()));
                layoutParams.height = (int) (getResources().getDimension(R.dimen.cz) * is4.a.q(getContext()));
                layoutParams.rightMargin = 0;
            } else {
                layoutParams.width = (int) (getResources().getDimension(R.dimen.cs) * is4.a.m(getContext()));
                layoutParams.height = (int) (getResources().getDimension(R.dimen.cs) * is4.a.m(getContext()));
                layoutParams.rightMargin = (int) getResources().getDimension(R.dimen.dv);
            }
            this.f196597d.setLayoutParams(layoutParams);
        }
        TextView textView2 = this.f196602i;
        View.OnClickListener onClickListener = this.D;
        textView2.setOnClickListener(onClickListener);
        this.f196603m.setOnClickListener(onClickListener);
        this.f196604n.setOnClickListener(onClickListener);
        this.f196599f.setOnClickListener(new f(this));
        a45.f fVarB = a45.f.b(this.f196600g);
        int limitInputLength = getLimitInputLength();
        fVarB.f1004f = 0;
        fVarB.f1003e = limitInputLength;
        fVarB.f1005g = o3.MODE_CHINESE_AS_1;
        fVarB.d(null);
        if (oj.C() || (this instanceof FTSEditTextViewNightMode)) {
            this.f196599f.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        }
        this.f196599f.setContentDescription(getResources().getString(R.string.ftn));
        if (getSearchDone() != null) {
            getSearchDone().setOnClickListener(new g(this));
        }
    }

    public boolean k() {
        return this.f196600g.hasFocus();
    }

    public void l(boolean z16) {
        LinearLayout linearLayout = this.f196605o;
        EditText editText = this.f196600g;
        if (editText == null) {
            return;
        }
        if (linearLayout == null) {
            if (z16) {
                editText.setEllipsize(null);
                return;
            }
            editText.setEllipsize(TextUtils.TruncateAt.END);
            Selection.setSelection(this.f196600g.getText(), 0);
            this.f196600g.clearFocus();
            return;
        }
        if (z16) {
            linearLayout.setVisibility(8);
            ImageButton clearBtn = getClearBtn();
            if (clearBtn != null) {
                clearBtn.setPadding(is4.a.b(getContext(), 4), clearBtn.getPaddingTop(), clearBtn.getPaddingRight(), clearBtn.getPaddingBottom());
                return;
            }
            return;
        }
        editText.setEllipsize(null);
        Selection.setSelection(this.f196600g.getText(), 0);
        this.f196600g.clearFocus();
        c();
        ImageButton clearBtn2 = getClearBtn();
        if (clearBtn2 != null) {
            clearBtn2.setPadding(0, clearBtn2.getPaddingTop(), clearBtn2.getPaddingRight(), clearBtn2.getPaddingBottom());
        }
    }

    public void m() {
        this.f196600g.requestFocus();
    }

    public void n(String str, List list) {
        o(str, list, n.UserInput, false, false);
    }

    public void o(String str, List list, n nVar, boolean z16, boolean z17) {
        boolean z18 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String strTrim = str.trim();
        if (strTrim.length() > getLimitInputLength()) {
            strTrim = strTrim.substring(0, getLimitInputLength()).replace("\n", " ");
        }
        this.f196601h.clear();
        if (list != null) {
            this.f196601h.addAll(list);
        }
        m2.j("MicroMsg.FTS.FTSEditTextView", "setText: %s %d", strTrim, Integer.valueOf(this.f196601h.size()));
        this.G = n.SetText;
        this.f196600g.setText(strTrim);
        if (z16) {
            Selection.setSelection(this.f196600g.getText(), 0);
            this.f196600g.clearFocus();
        } else {
            Selection.setSelection(this.f196600g.getText(), this.f196600g.getText().length());
        }
        v();
        this.G = nVar;
        if (x8.K0(strTrim)) {
            return;
        }
        u(z17);
    }

    public void p(String str, List list, boolean z16) {
        o(str, list, n.UserInput, z16, false);
    }

    public void q() {
        m2.j("MicroMsg.FTS.FTSEditTextView", "showClearBtn\uff0c forceEditToBeTextView = " + this.f196610t, null);
        if (this.f196610t) {
            this.f196599f.setVisibility(8);
        } else {
            this.f196599f.setVisibility(0);
        }
    }

    public void r() {
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this.f196600g, 0);
    }

    public void s() {
        postDelayed(new h(this), 128L);
    }

    public void setActionSearchDoneListener(k kVar) {
        this.B = kVar;
    }

    public void setCanDeleteTag(boolean z16) {
        this.f196609s = z16;
    }

    public void setClearBtnIconColor(int i16) {
        ImageButton imageButton = this.f196599f;
        if (imageButton == null || !(imageButton instanceof WeImageButton)) {
            return;
        }
        ((WeImageButton) imageButton).setIconColor(i16);
    }

    public void setClearBtnVisable(int i16) {
        ImageButton imageButton = this.f196599f;
        if (imageButton != null) {
            imageButton.setVisibility(i16);
        }
    }

    public void setEditTextDrawableLeft(int i16) throws Resources.NotFoundException {
        if (i16 == -1) {
            this.f196600g.setCompoundDrawablesRelative(null, null, null, null);
            return;
        }
        Drawable drawable = getContext().getResources().getDrawable(i16);
        drawable.setBounds(0, 0, is4.a.b(getContext(), 15), is4.a.b(getContext(), 15));
        this.f196600g.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setForceDisable(boolean z16) {
        this.f196610t = z16;
    }

    public void setForceHideSearchIconBtn(boolean z16) {
        this.f196612v = z16;
    }

    public void setForceShowClearBtn(boolean z16) {
        this.f196611u = z16;
    }

    public void setFtsEditTextListener(m mVar) {
        this.E = mVar;
    }

    public void setHint(String str) {
        if (x8.K0(this.f196606p)) {
            this.f196600g.setHint(str);
        } else {
            this.f196600g.setHint(this.f196606p);
        }
        this.f196607q = str;
    }

    public void setHintColor(int i16) {
        this.f196600g.setHintTextColor(i16);
    }

    public void setIconMarginVisable(int i16) {
        View view = this.f196598e;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/search/FTSEditTextView", "setIconMarginVisable", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/search/FTSEditTextView", "setIconMarginVisable", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void setRecommendSearchHint(String str) {
        this.f196600g.setHint(str);
        this.f196606p = str;
    }

    public void setSearchIconGone(int i16) {
        if (getSearchDone() != null) {
            View searchDone = getSearchDone();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(searchDone, arrayList.toArray(), "com/tencent/mm/ui/search/FTSEditTextView", "setSearchIconGone", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            searchDone.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(searchDone, "com/tencent/mm/ui/search/FTSEditTextView", "setSearchIconGone", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void setSearchIconVisable(int i16) {
        WeImageView weImageView = this.f196597d;
        if (weImageView != null) {
            weImageView.setVisibility(8);
        }
    }

    public void setTextColor(int i16) {
        this.f196600g.setTextColor(i16);
    }

    public void t(boolean z16) {
        m2.j("MicroMsg.FTS.FTSEditTextView", "updateActionDonePos, getSosEditTextView().getSearchBarCancelTextContainer().getVisibility() = " + z16, null);
        if (getSearchDone() != null) {
            if (z16) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getSearchDone().getLayoutParams();
                marginLayoutParams.rightMargin = 0;
                getSearchDone().setLayoutParams(marginLayoutParams);
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) getSearchDone().getLayoutParams();
                marginLayoutParams2.rightMargin = (int) getResources().getDimension(R.dimen.cn);
                getSearchDone().setLayoutParams(marginLayoutParams2);
            }
        }
    }

    public void u(boolean z16) {
        this.f196600g.setKeyListener(null);
        l(z16);
        this.f196600g.setOnFocusChangeListener(new j(this));
    }

    public final void v() {
        m2.j("MicroMsg.FTS.FTSEditTextView", "updateTagView %s", Integer.valueOf(this.f196601h.size()));
        is4.a.h(getContext(), R.dimen.ia);
        if (this.f196601h.size() >= 1) {
            this.f196602i.setVisibility(0);
            this.f196602i.setText(z05.d.a(getContext(), ((w) this.f196601h.get(0)).Y0()));
        } else {
            this.f196602i.setVisibility(8);
        }
        if (this.f196601h.size() >= 2) {
            this.f196603m.setVisibility(0);
            this.f196603m.setText(z05.d.a(getContext(), ((w) this.f196601h.get(1)).Y0()));
        } else {
            this.f196603m.setVisibility(8);
        }
        if (this.f196601h.size() < 3) {
            this.f196604n.setVisibility(8);
        } else {
            this.f196604n.setVisibility(0);
            this.f196604n.setText(z05.d.a(getContext(), ((w) this.f196601h.get(2)).Y0()));
        }
    }

    public FTSEditTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f196609s = true;
        this.f196610t = false;
        this.f196611u = false;
        this.f196612v = false;
        this.f196613w = 0;
        this.f196614x = "";
        this.A = 2;
        this.D = new i(this);
        this.F = new ArrayList();
        this.G = n.UserInput;
        this.H = new a(this);
        j(attributeSet);
    }
}
