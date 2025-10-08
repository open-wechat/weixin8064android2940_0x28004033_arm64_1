package com.tencent.mm.plugin.finder.member.preview;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.qa;
import f12.a1;
import p62.b4;
import pp2.h7;
import rg0.j1;
import tw4.u7;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f114362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rv1 f114363e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f114364f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String str, rv1 rv1Var, b0 b0Var) {
        super(1);
        this.f114362d = str;
        this.f114363e = rv1Var;
        this.f114364f = b0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("Finder.FinderMemberPreviewHeaderUIC", "#showNoticeBigCardDialog onClickPay result=" + zBooleanValue, null);
        if (zBooleanValue) {
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            String str = this.f114362d;
            rv1 rv1Var = this.f114363e;
            String string = rv1Var.getString(4);
            if (string == null) {
                string = "";
            }
            b0 b0Var = this.f114364f;
            Activity context = b0Var.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j1.d().g(qa.wg(qaVar, str, string, 1, ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3(), null, 301, null, null, null, null, null, null, 4048, null));
            rv1Var.set(1, 0);
            qa qaVar2 = (qa) bv4.n0.c(qa.class);
            String string2 = rv1Var.getString(4);
            if (string2 == null) {
                string2 = "";
            }
            String str2 = this.f114362d;
            if (((a1) qaVar2).Ia(str2, string2) == null) {
                qa qaVar3 = (qa) bv4.n0.c(qa.class);
                String string3 = rv1Var.getString(4);
                if (string3 == null) {
                    string3 = "";
                }
                ((a1) qaVar3).da(str2, string3, rv1Var);
            } else {
                qa qaVar4 = (qa) bv4.n0.c(qa.class);
                String string4 = rv1Var.getString(4);
                if (string4 == null) {
                    string4 = "";
                }
                rv1 rv1VarIa = ((a1) qaVar4).Ia(str2, string4);
                if (rv1VarIa != null) {
                    rv1VarIa.set(1, Integer.valueOf(rv1Var.getInteger(1)));
                }
            }
            AppCompatActivity activity = b0Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((b4) ((h7) zVar.a(activity).c(h7.class))).f324651d.v0(str2);
            u7.m(b0Var.getContext(), b0Var.getString(R.string.gyq));
        }
        return oh5.f0.f319900a;
    }
}
