package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class f9 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public List f187374d = null;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n8 f187375e;

    public f9(n8 n8Var, FootComponent$1 footComponent$1) {
        this.f187375e = n8Var;
    }

    public final void a(List list, String[] strArr) {
        for (String str : strArr) {
            if (str.length() > 0 && str.substring(str.length() - 1, str.length()).matches("[_0-9a-zA-Z]$")) {
                list.add(str);
            }
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    public final boolean b(String str, int i16) throws Resources.NotFoundException {
        if (str == null || i16 < 0 || str.length() <= i16) {
            return false;
        }
        if (i16 == 0 || !str.substring(i16 - 1, i16).matches("[_0-9a-zA-Z]$")) {
            return true;
        }
        if (this.f187374d == null) {
            this.f187374d = new LinkedList();
            n8 n8Var = this.f187375e;
            a(this.f187374d, n8Var.f186947d.f315264l.getMMResources().getStringArray(R.array.f34858a0));
            a(this.f187374d, n8Var.f186947d.f315264l.getMMResources().getStringArray(R.array.f34859a1));
        }
        String strSubstring = str.substring(0, i16);
        Iterator it = this.f187374d.iterator();
        while (it.hasNext()) {
            if (strSubstring.endsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b4  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onTextChanged(java.lang.CharSequence r19, int r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.f9.onTextChanged(java.lang.CharSequence, int, int, int):void");
    }
}
