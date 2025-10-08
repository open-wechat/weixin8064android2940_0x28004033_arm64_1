package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.Resources;
import android.os.IBinder;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import is4.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import tw4.a7;
import tw4.b7;
import tw4.i6;
import tw4.j6;
import tw4.k6;
import tw4.l6;
import tw4.m6;
import tw4.n6;
import tw4.o6;
import tw4.s6;
import tw4.t6;
import tw4.x6;
import tw4.z6;
import z05.d;

/* loaded from: classes3.dex */
public class MMTagPanel extends FlowLayout {
    public final LinkedList A;
    public final LinkedList B;
    public t6 C;
    public int D;
    public View E;
    public MMEditText F;
    public int G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public final View.OnClickListener f185981J;
    public boolean K;
    public a7 L;

    /* renamed from: i */
    public boolean f185982i;

    /* renamed from: m */
    public boolean f185983m;

    /* renamed from: n */
    public boolean f185984n;

    /* renamed from: o */
    public boolean f185985o;

    /* renamed from: p */
    public boolean f185986p;

    /* renamed from: q */
    public boolean f185987q;

    /* renamed from: r */
    public int f185988r;

    /* renamed from: s */
    public int f185989s;

    /* renamed from: t */
    public int f185990t;

    /* renamed from: u */
    public int f185991u;

    /* renamed from: v */
    public int f185992v;

    /* renamed from: w */
    public int f185993w;

    /* renamed from: x */
    public int f185994x;

    /* renamed from: y */
    public int f185995y;

    /* renamed from: z */
    public b7 f185996z;

    public MMTagPanel(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185982i = false;
        this.f185983m = true;
        this.f185984n = false;
        this.f185985o = true;
        this.f185986p = false;
        this.f185987q = false;
        this.f185988r = R.drawable.cfw;
        this.f185989s = 0;
        this.f185990t = R.drawable.b51;
        this.f185991u = R.color.a0c;
        this.f185992v = R.drawable.b4t;
        this.f185993w = R.color.aaq;
        this.f185994x = R.drawable.b4w;
        this.f185995y = R.color.ab0;
        this.f185996z = null;
        this.A = new LinkedList();
        this.B = new LinkedList();
        this.H = false;
        this.I = false;
        this.f185981J = new s6(this);
        this.K = true;
        l();
    }

    public static b7 b(MMTagPanel mMTagPanel, String str) {
        mMTagPanel.getClass();
        if (x8.K0(str)) {
            m2.s("MicroMsg.MMTagPanel", "want to get tag info, but it is null or empty", null);
            return null;
        }
        Iterator it = mMTagPanel.A.iterator();
        while (it.hasNext()) {
            b7 b7Var = (b7) it.next();
            if (str.equals(b7Var.f367583a)) {
                return b7Var;
            }
        }
        m2.s("MicroMsg.MMTagPanel", "want to get tag %s, but it not exsited!", str);
        return null;
    }

    public String c(EditText editText, Editable editable, String str, TextWatcher textWatcher) {
        return str;
    }

    public void d(String str, boolean z16) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.MMTagPanel", "want to add tag, but it is null or empty", null);
            return;
        }
        String strTrim = str.trim();
        p(strTrim);
        LinkedList linkedList = this.A;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            if (strTrim.equals(((b7) it.next()).f367583a)) {
                m2.s("MicroMsg.MMTagPanel", "want to add tag %s, but it exsited!", strTrim);
                return;
            }
        }
        b7 b7VarI = i();
        t(b7VarI, strTrim, z16);
        linkedList.add(b7VarI);
        if (this.f185984n) {
            addView(b7VarI.f367584b, getChildCount() - 1);
        } else {
            addView(b7VarI.f367584b);
        }
        h();
    }

    public void e() {
        LinkedList linkedList = this.A;
        linkedList.clear();
        removeAllViews();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            n((b7) it.next());
        }
    }

    public void f() {
        InputMethodManager inputMethodManager;
        IBinder windowToken;
        MMEditText mMEditText = this.F;
        if (mMEditText == null || !mMEditText.isFocused() || (inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method")) == null || (windowToken = this.F.getWindowToken()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        this.F.clearFocus();
    }

    public void g() {
        MMEditText mMEditText = this.F;
        if (mMEditText != null) {
            mMEditText.setText("");
        }
    }

    public String getEditText() {
        MMEditText mMEditText = this.F;
        return mMEditText != null ? mMEditText.getText().toString() : "";
    }

    public EditText getEditTextView() {
        return this.F;
    }

    public int getEditViewLayoutId() {
        return R.layout.c1l;
    }

    public String getEdittextText() {
        return (!this.f185984n || x8.J0(this.F.getText())) ? "" : this.F.getText().toString();
    }

    public ArrayList<String> getSelectTagList() {
        TextView textView;
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            b7 b7Var = (b7) it.next();
            if (b7Var != null && !x8.K0(b7Var.f367583a) && (textView = b7Var.f367584b) != null && ((Integer) textView.getTag()).intValue() == 1) {
                arrayList.add(b7Var.f367583a);
            }
        }
        return arrayList;
    }

    public int getTagCount() {
        return this.A.size();
    }

    public ArrayList<String> getTagList() {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            b7 b7Var = (b7) it.next();
            if (!x8.K0(b7Var.f367583a)) {
                arrayList.add(b7Var.f367583a);
            }
        }
        return arrayList;
    }

    public Set<String> getTagSet() {
        TreeSet treeSet = new TreeSet();
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            b7 b7Var = (b7) it.next();
            if (!x8.K0(b7Var.f367583a)) {
                treeSet.add(b7Var.f367583a);
            }
        }
        return treeSet;
    }

    public void h() {
        MMEditText mMEditText = this.F;
        if (mMEditText != null) {
            mMEditText.isFocused();
            this.F.setCursorVisible(true);
        }
        b7 b7Var = this.f185996z;
        if (b7Var == null) {
            return;
        }
        TextView textView = b7Var.f367584b;
        u(textView, ((Integer) textView.getTag()).intValue() == 1, false);
        this.f185996z = null;
    }

    public b7 i() {
        LinkedList linkedList = this.B;
        if (!linkedList.isEmpty()) {
            return (b7) linkedList.removeFirst();
        }
        b7 b7Var = new b7();
        b7Var.f367584b = j();
        return b7Var;
    }

    public TextView j() {
        TextView textView = new TextView(getContext());
        textView.setBackgroundResource(this.f185990t);
        textView.setTextColor(getResources().getColor(this.f185991u));
        textView.setTag(0);
        textView.setGravity(17);
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, this.f185988r, 0);
        textView.setOnClickListener(this.f185983m ? this.f185981J : null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        return textView;
    }

    public void k(boolean z16) {
        if (z16 == this.f185984n) {
            return;
        }
        this.f185984n = z16;
        removeView(this.E);
        if (this.f185984n) {
            addView(this.E);
            f();
        }
    }

    public final void l() {
        this.D = getContext().getResources().getDimensionPixelSize(R.dimen.h2);
        View viewInflate = LayoutInflater.from(getContext()).inflate(getEditViewLayoutId(), (ViewGroup) null);
        this.E = viewInflate;
        MMEditText mMEditText = (MMEditText) viewInflate.findViewById(R.id.d98);
        this.F = mMEditText;
        mMEditText.setOnKeyListener(new i6(this));
        this.F.addTextChangedListener(new j6(this));
        this.F.setOnFocusChangeListener(new k6(this));
        this.F.setOnClickListener(new l6(this));
        this.F.setOnEditorActionListener(new m6(this));
        z6 z6Var = new z6(this);
        this.F.setFilters(new InputFilter[]{z6Var, new x6(this)});
        f();
        setOnClickListener(new n6(this));
        setOnTouchListener(new o6(this, z6Var));
    }

    public void m() {
    }

    public void n(b7 b7Var) {
        b7Var.f367584b.setOnClickListener(null);
        LinkedList linkedList = this.B;
        if (linkedList.size() >= 16) {
            return;
        }
        linkedList.add(b7Var);
    }

    public void o() {
        LinkedList linkedList = this.A;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            b7 b7Var = (b7) it.next();
            removeView(b7Var.f367584b);
            n(b7Var);
        }
        linkedList.clear();
        h();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.K) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public void p(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.MMTagPanel", "want to remove tag, but it is null or empty", null);
            return;
        }
        LinkedList linkedList = this.A;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            b7 b7Var = (b7) it.next();
            if (str.equals(b7Var.f367583a)) {
                linkedList.remove(b7Var);
                removeView(b7Var.f367584b);
                n(b7Var);
                h();
                return;
            }
        }
        m2.s("MicroMsg.MMTagPanel", "want to remove tag %s, but it not exsited!", str);
    }

    public void q() {
        MMEditText mMEditText = this.F;
        if (mMEditText == null || mMEditText.isFocused()) {
            return;
        }
        this.F.requestFocus();
    }

    public void r(Collection collection, List list) {
        e();
        if (this.f185984n) {
            addView(this.E);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            d(str, collection == null ? false : collection.contains(str));
        }
    }

    public void s(String str, boolean z16) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.MMTagPanel", "want to update tag status, but it is null or empty", null);
            return;
        }
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            b7 b7Var = (b7) it.next();
            if (str.equals(b7Var.f367583a)) {
                t(b7Var, str, z16);
                h();
                return;
            }
        }
        m2.s("MicroMsg.MMTagPanel", "want to update tag %s status, but it not exsited!", str);
    }

    public void setCallBack(t6 t6Var) {
        this.C = t6Var;
    }

    public void setEditHint(String str) {
        MMEditText mMEditText = this.F;
        if (mMEditText != null) {
            mMEditText.setHint(str);
        }
    }

    public void setEditTextColor(int i16) {
        MMEditText mMEditText = this.F;
        if (mMEditText != null) {
            mMEditText.setTextColor(i16);
        }
    }

    public void setEditTextEnable(boolean z16) {
        MMEditText mMEditText = this.F;
        if (mMEditText != null) {
            mMEditText.setEnabled(z16);
        }
    }

    public void setEditTextEnableEdit(boolean z16) {
        MMEditText mMEditText = this.F;
        if (mMEditText != null) {
            mMEditText.setCursorVisible(z16);
            this.F.setFocusable(z16);
            this.F.setFocusableInTouchMode(z16);
        }
    }

    public void setEditTextHit(boolean z16) {
        MMEditText mMEditText = this.F;
        if (mMEditText != null) {
            if (z16) {
                mMEditText.setHint(R.string.da);
            } else {
                mMEditText.setHint("");
            }
        }
    }

    public void setEditTextOnClickListener(View.OnClickListener onClickListener) {
        MMEditText mMEditText = this.F;
        if (mMEditText != null) {
            mMEditText.setClickable(true);
            this.F.setOnClickListener(onClickListener);
        }
    }

    public void setEditTextSize(float f16) {
        MMEditText mMEditText = this.F;
        if (mMEditText != null) {
            mMEditText.setTextSize(0, f16);
        }
    }

    public void setEdittextMaxSize(int i16) {
        this.G = i16;
        MMEditText mMEditText = this.F;
        if (mMEditText != null) {
            mMEditText.setMaxEms(i16);
        }
    }

    public void setHintTextSize(int i16) {
        this.D = i16;
    }

    public void setIsAllowEnterCharacter(boolean z16) {
        this.H = z16;
    }

    public void setPanelClickable(boolean z16) {
        this.K = z16;
    }

    public void setTagEditTextBG(int i16) throws Resources.NotFoundException {
        this.f185989s = i16;
        if (this.F != null) {
            a.b(getContext(), 6);
            getResources().getDimensionPixelSize(R.dimen.i_);
            this.F.setBackgroundResource(this.f185989s);
        }
    }

    public void setTagHighlineBG(int i16) {
        this.f185994x = i16;
    }

    public void setTagNormalBG(int i16) {
        this.f185990t = i16;
    }

    public void setTagNormalTextColorRes(int i16) {
        this.f185991u = i16;
    }

    public void setTagSelectedBG(int i16) {
        this.f185992v = i16;
    }

    public void setTagSelectedTextColorRes(int i16) {
        this.f185993w = i16;
    }

    public void setTagTipsDrawable(int i16) {
        this.f185988r = i16;
    }

    public void setTaghighlineTextColorRes(int i16) {
        this.f185995y = i16;
    }

    public void setTagsSelected(ArrayList<String> arrayList) {
        if (arrayList == null) {
            m2.s("MicroMsg.MMTagPanel", "want to update tags status, but tags list is null", null);
            return;
        }
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            b7 b7Var = (b7) it.next();
            String str = b7Var.f367583a;
            t(b7Var, str, arrayList.contains(str));
        }
    }

    public void setUnUseBackground(boolean z16) {
        this.I = z16;
    }

    public void t(b7 b7Var, String str, boolean z16) {
        b7Var.f367583a = str;
        b7Var.f367584b.setText(d.a(getContext(), str));
        b7Var.f367584b.setOnClickListener(this.f185983m ? this.f185981J : null);
        u(b7Var.f367584b, z16, false);
    }

    public void u(TextView textView, boolean z16, boolean z17) {
        textView.setTextSize(0, this.D * a.q(getContext()));
        if (z17) {
            textView.setBackgroundResource(this.f185994x);
            textView.setTextColor(getResources().getColor(this.f185995y));
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, this.f185988r, 0);
            textView.setContentDescription(getContext().getResources().getString(R.string.bop, textView.getText()));
            return;
        }
        if (z16) {
            textView.setTag(1);
            textView.setBackgroundResource(this.f185992v);
            textView.setTextColor(getResources().getColor(this.f185993w));
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            textView.setContentDescription(((Object) textView.getText()) + getContext().getResources().getString(R.string.cbd) + getContext().getResources().getString(R.string.d_));
            return;
        }
        textView.setTag(0);
        textView.setBackgroundResource(this.f185990t);
        textView.setTextColor(getResources().getColor(this.f185991u));
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        textView.setContentDescription(((Object) textView.getText()) + getContext().getResources().getString(R.string.cbd) + getContext().getResources().getString(R.string.db));
    }

    public MMTagPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185982i = false;
        this.f185983m = true;
        this.f185984n = false;
        this.f185985o = true;
        this.f185986p = false;
        this.f185987q = false;
        this.f185988r = R.drawable.cfw;
        this.f185989s = 0;
        this.f185990t = R.drawable.b51;
        this.f185991u = R.color.a0c;
        this.f185992v = R.drawable.b4t;
        this.f185993w = R.color.aaq;
        this.f185994x = R.drawable.b4w;
        this.f185995y = R.color.ab0;
        this.f185996z = null;
        this.A = new LinkedList();
        this.B = new LinkedList();
        this.H = false;
        this.I = false;
        this.f185981J = new s6(this);
        this.K = true;
        l();
    }
}
