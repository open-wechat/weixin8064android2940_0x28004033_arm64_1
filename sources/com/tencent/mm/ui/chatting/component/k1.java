package com.tencent.mm.ui.chatting.component;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class k1 implements ns4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f187631a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f187632b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187633c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f187634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f187635e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g2 f187636f;

    public k1(g2 g2Var, boolean z16, int i16, com.tencent.mm.storage.i8 i8Var, LinkedList linkedList, LinkedList linkedList2) {
        this.f187636f = g2Var;
        this.f187631a = z16;
        this.f187632b = i16;
        this.f187633c = i8Var;
        this.f187634d = linkedList;
        this.f187635e = linkedList2;
    }

    @Override // ns4.c, ns4.b
    /* renamed from: b */
    public void a(int i16, int i17, String str, ns4.c cVar) {
        g2 g2Var = this.f187636f;
        ProgressDialog progressDialog = g2Var.f187409h;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (i16 == 0 && i17 == 0) {
            return;
        }
        if (i17 == -2024) {
            tl.a aVarB = tl.a.b(str);
            if (aVarB != null) {
                aVarB.c(g2Var.f186947d.f315264l.getContext(), null, null);
                return;
            }
            tw4.e1.D(g2Var.f186947d.f315264l.getContext(), g2Var.f186947d.q().getString(R.string.i4k), null, g2Var.f186947d.q().getString(R.string.i4l), false, new i1(this));
        } else {
            tw4.e1.D(g2Var.f186947d.f315264l.getContext(), this.f187631a ? g2Var.f186947d.q().getString(R.string.igo) : g2Var.f186947d.q().getString(R.string.i4u), null, g2Var.f186947d.q().getString(R.string.f46478x1), false, new j1(this));
        }
        if (this.f187632b == 1) {
            g2Var.s0(this.f187633c, g2Var.f187414p.intValue(), this.f187634d, this.f187635e.size(), 1, 3, (String) this.f187634d.get(0));
        }
    }
}
