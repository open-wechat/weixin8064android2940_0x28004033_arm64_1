package com.tencent.mm.ui.widget.edittext;

import android.content.Context;
import android.os.Bundle;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ViewParent;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import k55.n;

/* loaded from: classes7.dex */
public class PasterEditText extends EditText {

    /* renamed from: d, reason: collision with root package name */
    public final Context f198667d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f198668e;

    /* renamed from: f, reason: collision with root package name */
    public int f198669f;

    /* renamed from: g, reason: collision with root package name */
    public int f198670g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f198671h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f198672i;

    /* renamed from: m, reason: collision with root package name */
    public int f198673m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f198674n;

    /* renamed from: o, reason: collision with root package name */
    public String f198675o;

    /* renamed from: p, reason: collision with root package name */
    public final List f198676p;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f198677q;

    /* renamed from: r, reason: collision with root package name */
    public final List f198678r;

    public PasterEditText(Context context) {
        super(context);
        this.f198668e = false;
        this.f198669f = 0;
        this.f198670g = 0;
        this.f198671h = "";
        this.f198672i = "";
        this.f198673m = 0;
        this.f198674n = false;
        this.f198675o = "";
        this.f198676p = new ArrayList();
        this.f198677q = new LinkedList();
        this.f198678r = Collections.synchronizedList(new LinkedList());
        this.f198667d = context;
        super.addTextChangedListener(new n(this));
    }

    @Override // android.widget.TextView
    public void addTextChangedListener(TextWatcher textWatcher) {
        this.f198677q.add(textWatcher);
    }

    public ViewParent g() {
        return getParent();
    }

    public CharSequence getPasterContent() {
        return this.f198672i;
    }

    public int getPasterLen() {
        return this.f198673m;
    }

    public boolean getSimilarPasteChange() {
        return this.f198674n;
    }

    public String getSimilarPasteSeqStr() {
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < 3; i16++) {
            List list = this.f198676p;
            if (i16 >= list.size()) {
                break;
            }
            if (i16 != 0) {
                sb6.append(",");
            }
            sb6.append(list.get(i16));
        }
        return sb6.toString();
    }

    public void h() {
        requestLayout();
    }

    public int i() {
        return getWidth();
    }

    public boolean j() {
        return requestFocus();
    }

    public Context o() {
        return getContext();
    }

    @Override // android.widget.TextView
    public boolean onPrivateIMECommand(String str, Bundle bundle) {
        return super.onPrivateIMECommand(str, bundle);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i16) {
        if (i16 != 16908322) {
            return i16 == 16908321 ? super.onTextContextMenuItem(i16) : super.onTextContextMenuItem(i16);
        }
        this.f198668e = true;
        return super.onTextContextMenuItem(i16);
    }

    public void p() {
        this.f198674n = false;
        this.f198676p.clear();
        this.f198675o = "";
    }

    @Override // android.widget.TextView
    public void removeTextChangedListener(TextWatcher textWatcher) {
        this.f198677q.remove(textWatcher);
    }

    public PasterEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f198668e = false;
        this.f198669f = 0;
        this.f198670g = 0;
        this.f198671h = "";
        this.f198672i = "";
        this.f198673m = 0;
        this.f198674n = false;
        this.f198675o = "";
        this.f198676p = new ArrayList();
        this.f198677q = new LinkedList();
        this.f198678r = Collections.synchronizedList(new LinkedList());
        this.f198667d = context;
        super.addTextChangedListener(new n(this));
    }

    public PasterEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f198668e = false;
        this.f198669f = 0;
        this.f198670g = 0;
        this.f198671h = "";
        this.f198672i = "";
        this.f198673m = 0;
        this.f198674n = false;
        this.f198675o = "";
        this.f198676p = new ArrayList();
        this.f198677q = new LinkedList();
        this.f198678r = Collections.synchronizedList(new LinkedList());
        super.addTextChangedListener(new n(this));
    }
}
