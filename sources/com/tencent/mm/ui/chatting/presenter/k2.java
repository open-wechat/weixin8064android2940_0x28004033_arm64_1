package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.sdk.platformtools.x8;
import pb0.s3;

/* loaded from: classes7.dex */
public class k2 extends s {

    /* renamed from: p, reason: collision with root package name */
    public final int f189951p;

    public k2(Context context) {
        super(context);
        this.f189951p = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m(com.tencent.mm.ui.chatting.presenter.k2 r3, android.content.Context r4, com.tencent.mm.storage.i8 r5, rn0.q r6, boolean r7, int r8) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.presenter.k2.m(com.tencent.mm.ui.chatting.presenter.k2, android.content.Context, com.tencent.mm.storage.i8, rn0.q, boolean, int):java.lang.String");
    }

    @Override // ox4.e
    public void a(boolean z16) {
        this.f189997f.O(z16);
        ((rd5.t0) rd5.t0.f344539d).h(new e2(this, z16), "HistoryLoadData");
    }

    @Override // ox4.e
    public String b() {
        return this.f189995d.getString(R.string.icj);
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public h3 c(ViewGroup viewGroup, int i16) {
        return new j2(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.acy, viewGroup, false));
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public void d(h3 h3Var, int i16, int i17) {
        if (i16 == 0 && o() && !nt0.b2.C(this.f189996e)) {
            ((s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
            if (!z4.s() && (h3Var instanceof h2)) {
                ((h2) h3Var).f189925e.setVisibility(0);
                return;
            }
        }
        if (h3Var instanceof h2) {
            ((h2) h3Var).f189925e.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public h3 e(ViewGroup viewGroup, int i16) {
        return new h2(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.dfd, viewGroup, false));
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public void f(com.tencent.mm.ui.chatting.adapter.e0 e0Var, int i16, int i17) {
        j2 j2Var = (j2) e0Var;
        i2 i2Var = (i2) i(i16);
        if (x8.K0(i2Var.f189931k)) {
            j2Var.f189940m.setVisibility(8);
        } else {
            j2Var.f189940m.setVisibility(0);
            String str = i2Var.f189931k;
            if (str == null) {
                str = "";
            }
            j2Var.f189940m.setText(str);
        }
        int iB = is4.a.b(this.f189995d, 6);
        j2Var.f189939i.setPadding(iB, iB, iB, iB);
        int i18 = i2Var.f189930j;
        ImageView imageView = j2Var.f189939i;
        imageView.setImageResource(i18);
        imageView.setBackgroundColor(i2Var.f189932l);
    }

    @Override // ox4.e
    public String g() {
        return this.f189995d.getString(R.string.icj);
    }

    @Override // ox4.e
    public int getType() {
        return 5;
    }

    @Override // ox4.e
    public com.tencent.mm.ui.chatting.adapter.i0 h() {
        return new f2(this);
    }

    public boolean n(int i16) {
        return x8.D1("1001", 0) == i16 || x8.D1("1002", 0) == i16 || x8.D1("1005", 0) == i16 || 419430449 == i16;
    }

    public final boolean o() {
        return com.tencent.mm.storage.d3.E4(this.f189996e) || com.tencent.mm.storage.d3.h4(this.f189996e);
    }
}
