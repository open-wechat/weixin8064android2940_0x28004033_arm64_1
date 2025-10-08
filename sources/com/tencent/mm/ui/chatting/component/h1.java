package com.tencent.mm.ui.chatting.component;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class h1 implements ns4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f187464a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f187465b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187466c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f187467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f187468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g2 f187469f;

    public h1(g2 g2Var, boolean z16, int i16, com.tencent.mm.storage.i8 i8Var, LinkedList linkedList, LinkedList linkedList2) {
        this.f187469f = g2Var;
        this.f187464a = z16;
        this.f187465b = i16;
        this.f187466c = i8Var;
        this.f187467d = linkedList;
        this.f187468e = linkedList2;
    }

    @Override // ns4.c, ns4.b
    /* renamed from: b */
    public void a(int i16, int i17, String str, ns4.c cVar) {
        g2 g2Var = this.f187469f;
        ProgressDialog progressDialog = g2Var.f187409h;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        tw4.e1.S(g2Var.f186947d.g(), this.f187464a ? g2Var.f186947d.q().getString(R.string.igm) : g2Var.f186947d.q().getString(R.string.i4o));
        if (this.f187465b == 1) {
            g2Var.s0(this.f187466c, g2Var.f187414p.intValue(), this.f187467d, this.f187468e.size(), 1, 2, (String) this.f187467d.get(0));
        }
    }
}
