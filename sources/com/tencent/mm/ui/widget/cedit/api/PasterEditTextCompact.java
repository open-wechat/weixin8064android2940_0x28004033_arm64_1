package com.tencent.mm.ui.widget.cedit.api;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.cedit.edit.CustomEditText;
import d55.m;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes12.dex */
public class PasterEditTextCompact extends CustomEditText {

    /* renamed from: o2, reason: collision with root package name */
    public final Context f198170o2;

    /* renamed from: p2, reason: collision with root package name */
    public boolean f198171p2;

    /* renamed from: q2, reason: collision with root package name */
    public int f198172q2;

    /* renamed from: r2, reason: collision with root package name */
    public int f198173r2;

    /* renamed from: s2, reason: collision with root package name */
    public CharSequence f198174s2;

    /* renamed from: t2, reason: collision with root package name */
    public CharSequence f198175t2;

    /* renamed from: u2, reason: collision with root package name */
    public int f198176u2;

    /* renamed from: v2, reason: collision with root package name */
    public boolean f198177v2;

    /* renamed from: w2, reason: collision with root package name */
    public String f198178w2;

    /* renamed from: x2, reason: collision with root package name */
    public final List f198179x2;

    /* renamed from: y2, reason: collision with root package name */
    public final LinkedList f198180y2;

    /* renamed from: z2, reason: collision with root package name */
    public final LinkedList f198181z2;

    public PasterEditTextCompact(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f198171p2 = false;
        this.f198172q2 = 0;
        this.f198173r2 = 0;
        this.f198174s2 = "";
        this.f198175t2 = "";
        this.f198176u2 = 0;
        this.f198177v2 = false;
        this.f198178w2 = "";
        this.f198179x2 = new ArrayList();
        this.f198180y2 = new LinkedList();
        this.f198181z2 = new LinkedList();
        this.f198170o2 = context;
        m mVar = new m(this);
        if (this.f198189J == null) {
            this.f198189J = new ArrayList();
        }
        this.f198189J.add(mVar);
    }

    public void addTextChangedListener(TextWatcher textWatcher) {
        this.f198180y2.add(textWatcher);
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView
    public boolean b0(int i16) {
        if (i16 != 16908322) {
            return i16 == 16908321 ? super.b0(i16) : super.b0(i16);
        }
        this.f198171p2 = true;
        return super.b0(i16);
    }

    public CharSequence getPasterContent() {
        return this.f198175t2;
    }

    public int getPasterLen() {
        return this.f198176u2;
    }

    public boolean getSimilarPasteChange() {
        return this.f198177v2;
    }

    public String getSimilarPasteSeqStr() {
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < 3; i16++) {
            List list = this.f198179x2;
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

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        m2.j("MicroMsg.PasterEditTextCompact", "onKeyDown keyCode:%s eventAction:%s", Integer.valueOf(i16), Integer.valueOf(keyEvent.getAction()));
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i16, int i17, KeyEvent keyEvent) {
        m2.j("MicroMsg.PasterEditTextCompact", "onKeyMultiple keyCode:%s repeatCount:%s eventAction:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(keyEvent.getAction()));
        return super.onKeyMultiple(i16, i17, keyEvent);
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView, android.view.View
    public boolean onKeyPreIme(int i16, KeyEvent keyEvent) {
        m2.j("MicroMsg.PasterEditTextCompact", "onKeyMultiple keyCode:%s eventAction:%s", Integer.valueOf(i16), Integer.valueOf(keyEvent.getAction()));
        return super.onKeyPreIme(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView, android.view.View
    public boolean onKeyShortcut(int i16, KeyEvent keyEvent) {
        m2.j("MicroMsg.PasterEditTextCompact", "onKeyShortcut keyCode:%s eventAction:%s", Integer.valueOf(i16), Integer.valueOf(keyEvent.getAction()));
        return super.onKeyShortcut(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        m2.j("MicroMsg.PasterEditTextCompact", "onKeyUp keyCode:%s eventAction:%s", Integer.valueOf(i16), Integer.valueOf(keyEvent.getAction()));
        return super.onKeyUp(i16, keyEvent);
    }

    public void p() {
        this.f198177v2 = false;
        this.f198179x2.clear();
        this.f198178w2 = "";
    }

    public void removeTextChangedListener(TextWatcher textWatcher) {
        this.f198180y2.remove(textWatcher);
    }

    public PasterEditTextCompact(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f198171p2 = false;
        this.f198172q2 = 0;
        this.f198173r2 = 0;
        this.f198174s2 = "";
        this.f198175t2 = "";
        this.f198176u2 = 0;
        this.f198177v2 = false;
        this.f198178w2 = "";
        this.f198179x2 = new ArrayList();
        this.f198180y2 = new LinkedList();
        this.f198181z2 = new LinkedList();
        m mVar = new m(this);
        if (this.f198189J == null) {
            this.f198189J = new ArrayList();
        }
        this.f198189J.add(mVar);
    }
}
