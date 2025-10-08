package com.tencent.mm.ui.conversation;

import android.content.res.ColorStateList;
import android.widget.BaseAdapter;
import com.tencent.mm.R;
import com.tencent.wcdb.core.Database;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class ac extends BaseAdapter {

    /* renamed from: d */
    public final int f194540d;

    /* renamed from: e */
    public final int f194541e;

    /* renamed from: f */
    public final ColorStateList[] f194542f;

    /* renamed from: g */
    public final float f194543g;

    /* renamed from: h */
    public final float f194544h;

    /* renamed from: i */
    public final float f194545i;

    /* renamed from: m */
    public final HashMap f194546m;

    /* renamed from: n */
    public final /* synthetic */ SettingCheckUnProcessWalletConvUI f194547n;

    public ac(SettingCheckUnProcessWalletConvUI settingCheckUnProcessWalletConvUI) {
        this.f194547n = settingCheckUnProcessWalletConvUI;
        ColorStateList[] colorStateListArr = new ColorStateList[5];
        this.f194542f = colorStateListArr;
        this.f194543g = -1.0f;
        this.f194544h = -1.0f;
        this.f194545i = -1.0f;
        colorStateListArr[0] = is4.a.e(settingCheckUnProcessWalletConvUI, R.color.tk);
        colorStateListArr[1] = is4.a.e(settingCheckUnProcessWalletConvUI, R.color.yo);
        colorStateListArr[3] = is4.a.e(settingCheckUnProcessWalletConvUI, R.color.a0c);
        colorStateListArr[2] = is4.a.e(settingCheckUnProcessWalletConvUI, R.color.ym);
        colorStateListArr[2] = is4.a.e(settingCheckUnProcessWalletConvUI, R.color.ym);
        colorStateListArr[4] = is4.a.e(settingCheckUnProcessWalletConvUI, R.color.vl);
        if (is4.a.D(settingCheckUnProcessWalletConvUI)) {
            this.f194541e = settingCheckUnProcessWalletConvUI.getResources().getDimensionPixelSize(R.dimen.ar);
            this.f194540d = settingCheckUnProcessWalletConvUI.getResources().getDimensionPixelSize(R.dimen.at);
        } else {
            this.f194541e = settingCheckUnProcessWalletConvUI.getResources().getDimensionPixelSize(R.dimen.aq);
            this.f194540d = settingCheckUnProcessWalletConvUI.getResources().getDimensionPixelSize(R.dimen.au);
        }
        this.f194543g = is4.a.h(settingCheckUnProcessWalletConvUI, R.dimen.ia);
        this.f194544h = is4.a.h(settingCheckUnProcessWalletConvUI, R.dimen.h2);
        this.f194545i = is4.a.h(settingCheckUnProcessWalletConvUI, R.dimen.ja);
        this.f194546m = new HashMap();
    }

    public final String a(String str) {
        if (str == null || str.length() != 32) {
            return null;
        }
        return ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).u(str);
    }

    public final CharSequence c(com.tencent.mm.storage.p3 p3Var) {
        int iE1 = p3Var.e1();
        SettingCheckUnProcessWalletConvUI settingCheckUnProcessWalletConvUI = this.f194547n;
        return iE1 == 1 ? settingCheckUnProcessWalletConvUI.getString(R.string.gqx) : p3Var.F0() == Database.DictDefaultMatchValue ? "" : qp4.m1.f(settingCheckUnProcessWalletConvUI, p3Var.F0(), true);
    }

    @Override // android.widget.Adapter
    /* renamed from: d */
    public com.tencent.mm.storage.p3 getItem(int i16) {
        return ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p((String) this.f194547n.f194503f.get(i16));
    }

    public final int f(String str) {
        if (str == null || str.length() <= 0) {
            return 1;
        }
        try {
            return Integer.valueOf(str).intValue();
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f194547n.f194503f.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:252:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04fb  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r23, android.view.View r24, android.view.ViewGroup r25) {
        /*
            Method dump skipped, instructions count: 1593
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.ac.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
