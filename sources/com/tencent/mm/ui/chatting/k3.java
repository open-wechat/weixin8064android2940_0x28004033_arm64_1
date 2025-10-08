package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class k3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f189667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rn0.i1 f189668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f189669f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f189670g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f189671h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f189672i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f189673m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f189674n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f189675o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f189676p;

    public k3(List list, rn0.i1 i1Var, Context context, boolean z16, String str, int i16, int i17, int i18, int i19, boolean z17) {
        this.f189667d = list;
        this.f189668e = i1Var;
        this.f189669f = context;
        this.f189670g = z16;
        this.f189671h = str;
        this.f189672i = i16;
        this.f189673m = i17;
        this.f189674n = i18;
        this.f189675o = i19;
        this.f189676p = z17;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        List list = this.f189667d;
        boolean z16 = true;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
                if (!j3.h(i8Var)) {
                    if (!i8Var.e3() && !j3.y(i8Var) && !j3.t(i8Var) && !j3.l(i8Var) && !j3.x(i8Var) && i8Var.getType() != -1879048186 && !j3.o(i8Var) && !j3.j(i8Var) && !j3.i(i8Var) && !j3.h(i8Var) && !j3.g(i8Var) && i8Var.getType() != 977272881 && i8Var.getType() != 318767153 && i8Var.getType() != 788529201 && i8Var.getType() != 1076887601 && i8Var.getType() != 889192497 && i8Var.getType() != -2130706383 && i8Var.getType() != -2113929167 && i8Var.getType() != 922746929) {
                        z16 = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "check contain only invalid send to friend msg error, select item empty", null);
        }
        rn0.i1 i1Var = this.f189668e;
        if (!z16) {
            if (t3.b(this.f189669f, this.f189667d, this.f189670g, this.f189671h, this.f189672i, this.f189668e, this.f189673m, this.f189674n, this.f189675o, this.f189676p) || i1Var == null || !i1Var.w1()) {
                return;
            }
            cp3.g.a().b();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeRetransmitMsg", "only contain invalid msg, exit long click mode", null);
        if (i1Var != null) {
            i1Var.z6(rn0.h1.trans);
            if (i1Var.w1()) {
                cp3.g.a().b();
            }
        }
    }
}
