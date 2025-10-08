package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class j1 implements TextWatcher {

    /* renamed from: d */
    public List f195805d = null;

    /* renamed from: e */
    public final Context f195806e;

    /* renamed from: f */
    public final String f195807f;

    public j1(Context context, String str) {
        this.f195806e = context;
        this.f195807f = str;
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

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AtSomeOneHelper", "[onTextChanged]", null);
        String strValueOf = String.valueOf(charSequence);
        String strSubstring = strValueOf.substring(i16, i18 + i16);
        boolean z16 = false;
        if (i16 >= 0 && strValueOf.length() > i16) {
            if (i16 == 0 || !strValueOf.substring(i16 - 1, i16).matches("[_0-9a-zA-Z]$")) {
                z16 = true;
                break;
            }
            if (this.f195805d == null) {
                this.f195805d = new LinkedList();
                a(this.f195805d, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getStringArray(R.array.a0));
                a(this.f195805d, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getStringArray(R.array.a1));
            }
            String strSubstring2 = strValueOf.substring(0, i16);
            Iterator it = this.f195805d.iterator();
            while (it.hasNext()) {
                if (strSubstring2.endsWith((String) it.next())) {
                    z16 = true;
                    break;
                }
            }
        }
        if (z16 && "@".equals(strSubstring)) {
            ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
            List listM = nt0.s1.m(this.f195807f);
            k1.f195849c = i16 + 1;
            k1.f195852f = true;
            d90.g1 g1Var = (d90.g1) bv4.n0.c(d90.g1.class);
            Context context = this.f195806e;
            Intent intentAa = ((c90.v0) g1Var).aa((Activity) context, context.getResources().getString(R.string.i3q), this.f195807f, listM, "");
            intentAa.putExtra("showSource", 1);
            intentAa.putExtra("key_result_receiver", new AtSomeOneResultReceiver(com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper())));
            j15.c cVar = new j15.c();
            cVar.f276078a.f276079a = context;
            cVar.d(intentAa);
            cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
            cVar.g(229);
        }
    }
}
