package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class pa implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f112811a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f112812b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ qa f112813c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f112814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f112815e;

    public pa(ArrayList arrayList, ArrayList arrayList2, qa qaVar, int i16, di5.l lVar) {
        this.f112811a = arrayList;
        this.f112812b = arrayList2;
        this.f112813c = qaVar;
        this.f112814d = i16;
        this.f112815e = lVar;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public final void onResult(boolean z16, Object obj, Object obj2) {
        qa qaVar = this.f112813c;
        if (z16) {
            try {
                ArrayList arrayList = this.f112811a;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.CharSequence");
                int iA0 = ph5.n0.a0(arrayList, (CharSequence) obj);
                Object obj3 = this.f112812b.get(iA0);
                kotlin.jvm.internal.o.f(obj3, "get(...)");
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.CharSequence");
                int iIndexOf = ((List) obj3).indexOf((CharSequence) obj2);
                int i16 = (iA0 * 3600) + (iIndexOf * 60);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargeIncreaseDurationWidget", "chosen time:" + obj + ' ' + obj2 + ",firstChosenIndex:" + iA0 + ",secChosenIndex:" + iIndexOf + ",duration:" + i16 + ",preview_type:" + qaVar.a().getInteger(0), null);
                if (i16 <= this.f112814d) {
                    Context context = qaVar.f112901a;
                    tw4.u7.m(context, context.getResources().getString(R.string.f47400d92));
                    return;
                }
                com.tencent.mm.ui.widget.picker.b0 b0Var = qaVar.f112904d;
                if (b0Var != null) {
                    b0Var.d();
                }
                if (qaVar.a().getInteger(0) == 2) {
                    qaVar.a().set(2, Integer.valueOf(i16));
                } else {
                    qaVar.a().set(1, Integer.valueOf(i16));
                }
                this.f112815e.invoke(Integer.valueOf(i16));
            } catch (Throwable th6) {
                com.tencent.mm.ui.widget.picker.b0 b0Var2 = qaVar.f112904d;
                if (b0Var2 != null) {
                    b0Var2.d();
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargeIncreaseDurationWidget", th6.getMessage(), null);
            }
        }
    }
}
