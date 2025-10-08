package com.tencent.mm.emojisearch.ui;

import a45.f;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Selection;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import oq.a;
import oq.b;
import oq.c;
import oq.d;
import oq.e;
import oq.g;

/* loaded from: classes13.dex */
public class EmojiSearchEditTextView extends LinearLayout {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f61844o = 0;

    /* renamed from: d, reason: collision with root package name */
    public WeImageView f61845d;

    /* renamed from: e, reason: collision with root package name */
    public ImageButton f61846e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f61847f;

    /* renamed from: g, reason: collision with root package name */
    public String f61848g;

    /* renamed from: h, reason: collision with root package name */
    public View f61849h;

    /* renamed from: i, reason: collision with root package name */
    public String f61850i;

    /* renamed from: m, reason: collision with root package name */
    public g f61851m;

    /* renamed from: n, reason: collision with root package name */
    public final View.OnFocusChangeListener f61852n;

    public EmojiSearchEditTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f61850i = "";
        this.f61851m = g.UserInput;
        this.f61852n = new e(this);
        a();
    }

    public void a() {
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(getLayoutById(), (ViewGroup) this, true);
        this.f61849h = findViewById(R.id.f43409nx3);
        this.f61845d = (WeImageView) findViewById(R.id.h5n);
        this.f61847f = (EditText) findViewById(R.id.d98);
        this.f61846e = (ImageButton) findViewById(R.id.bxn);
        this.f61847f.setOnKeyListener(new a(this));
        this.f61847f.addTextChangedListener(new b(this));
        this.f61847f.setOnFocusChangeListener(this.f61852n);
        this.f61847f.setOnEditorActionListener(new c(this));
        this.f61846e.setOnClickListener(new d(this));
        f fVarB = f.b(this.f61847f);
        fVarB.f1004f = 0;
        fVarB.f1003e = 100;
        fVarB.d(null);
        if (oj.C()) {
            this.f61846e.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        }
    }

    public ImageButton getClearBtn() {
        return this.f61846e;
    }

    public EditText getEditText() {
        return this.f61847f;
    }

    public int getHighlightColor() {
        return this.f61847f.getHighlightColor();
    }

    public WeImageView getIconView() {
        return this.f61845d;
    }

    public String getInEditTextQuery() {
        return this.f61847f.getText().toString().trim();
    }

    public int getLayoutById() {
        return R.layout.a7e;
    }

    public View getTagPanel() {
        return this.f61849h;
    }

    public g getTextChangeStatus() {
        return this.f61851m;
    }

    public String getTotalQuery() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f61847f.getText().toString());
        return stringBuffer.toString().trim();
    }

    public void setEditTextDrawableLeft(int i16) throws Resources.NotFoundException {
        if (i16 == -1) {
            this.f61847f.setCompoundDrawablesRelative(null, null, null, null);
            return;
        }
        Drawable drawable = getContext().getResources().getDrawable(i16);
        drawable.setBounds(0, 0, is4.a.b(getContext(), 15), is4.a.b(getContext(), 15));
        this.f61847f.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setEmojiSearchEditTextListener(oq.f fVar) {
    }

    public void setHint(String str) {
        this.f61847f.setHint(str);
        this.f61848g = str;
    }

    public void setText(SpannableString spannableString) {
        g gVar = g.UserInput;
        m2.j("MicroMsg.EmojiSearch", "setText: %s", spannableString);
        this.f61851m = g.SetText;
        this.f61847f.setText(spannableString);
        Selection.setSelection(this.f61847f.getText(), this.f61847f.getText().length());
        this.f61851m = gVar;
    }

    public EmojiSearchEditTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f61850i = "";
        this.f61851m = g.UserInput;
        this.f61852n = new e(this);
        a();
    }

    public void setText(String str) {
        g gVar = g.UserInput;
        m2.j("MicroMsg.EmojiSearch", "setText: %s", str);
        this.f61851m = g.SetText;
        this.f61847f.setText(str);
        Selection.setSelection(this.f61847f.getText(), this.f61847f.getText().length());
        this.f61851m = gVar;
    }
}
