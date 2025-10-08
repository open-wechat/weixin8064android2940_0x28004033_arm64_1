package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.AlignmentSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes12.dex */
public final class c4 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue f86128d = new ConcurrentLinkedQueue();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d4 f86129e;

    public c4(d4 d4Var, y3 y3Var) {
        this.f86129e = d4Var;
    }

    public final void a(CharSequence charSequence, int i16, int i17, Class cls) {
        SpannableStringBuilder spannableStringBuilder;
        Object[] spans;
        try {
            if (!(charSequence instanceof SpannableStringBuilder) || (spans = (spannableStringBuilder = (SpannableStringBuilder) charSequence).getSpans(i16, i17 + i16, cls)) == null || spans.length <= 0) {
                return;
            }
            for (Object obj : spans) {
                spannableStringBuilder.removeSpan(obj);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        PBool pBool = new PBool();
        PInt pInt = new PInt();
        d4 d4Var = this.f86129e;
        d4Var.getClass();
        pInt.value = 0;
        pBool.value = false;
        if (editable == null || editable.length() <= 0) {
            string = null;
        } else {
            string = editable.toString();
            int length = editable.length();
            for (int i16 = 0; i16 < length; i16++) {
                int iCodePointAt = string.codePointAt(i16);
                be1.h hVar = (be1.h) bv4.n0.c(be1.h.class);
                if (hVar == null) {
                    hVar = be1.b.f14694a;
                }
                be1.g gVarF2 = hVar.f2(iCodePointAt);
                if (gVarF2 != null && gVarF2.f14698a != 0) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(Character.toChars(gVarF2.f14698a));
                    int i17 = gVarF2.f14699b;
                    sb6.append(i17 != 0 ? Character.toChars(i17) : "");
                    string = string.replace(new String(Character.toChars(iCodePointAt)), sb6.toString());
                    pBool.value = true;
                    pInt.value++;
                }
            }
        }
        String str = string;
        int i18 = pInt.value;
        if (pBool.value && !x8.K0(str)) {
            d4Var.post(new b4(this, d4Var.f86145q > 0, str, Selection.getSelectionEnd(editable), i18));
            return;
        }
        if (d4Var.f86145q > 0) {
            return;
        }
        d4Var.f86145q = 0;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f86128d;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).afterTextChanged(editable);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        if (this.f86129e.f86145q > 0) {
            return;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f86128d;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).beforeTextChanged(charSequence, i16, i17, i18);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        if (this.f86129e.f86145q > 0) {
            return;
        }
        a(charSequence, i16, i18, StyleSpan.class);
        a(charSequence, i16, i18, RelativeSizeSpan.class);
        a(charSequence, i16, i18, AlignmentSpan.class);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f86128d;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).onTextChanged(charSequence, i16, i17, i18);
        }
    }
}
