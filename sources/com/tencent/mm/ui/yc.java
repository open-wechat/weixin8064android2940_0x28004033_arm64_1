package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes11.dex */
public class yc extends LayoutInflater {

    /* renamed from: a, reason: collision with root package name */
    public xc f199276a;

    public yc(LayoutInflater layoutInflater, Context context) {
        super(layoutInflater, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View a(int r24, android.view.ViewGroup r25, boolean r26) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 729
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.yc.a(int, android.view.ViewGroup, boolean):android.view.View");
    }

    @Override // android.view.LayoutInflater
    public LayoutInflater cloneInContext(Context context) {
        return new yc(this, context);
    }

    @Override // android.view.LayoutInflater
    public View inflate(int i16, ViewGroup viewGroup, boolean z16) throws Resources.NotFoundException {
        String str;
        ((rg.n0) ((com.tencent.mm.matrix.k) bv4.n0.c(com.tencent.mm.matrix.k.class))).getClass();
        try {
            str = "lid-" + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getResourceEntryName(i16);
        } catch (Exception unused) {
            str = null;
        }
        if (str != null) {
            rg.t3.f345403f.g(str, str.hashCode());
        }
        try {
            return a(i16, viewGroup, z16);
        } finally {
            ((rg.n0) ((com.tencent.mm.matrix.k) bv4.n0.c(com.tencent.mm.matrix.k.class))).getClass();
            str = str instanceof String ? str : null;
            if (str != null) {
                rg.t3.f345403f.e(str, str.hashCode());
            }
        }
    }
}
