package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class jv implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f98156d;

    /* renamed from: e */
    public final /* synthetic */ ov f98157e;

    public jv(ArrayList arrayList, ov ovVar) {
        this.f98156d = arrayList;
        this.f98157e = ovVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f98156d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        finderMsgContract.n(context, ((sf2.g) obj).f355358d, this.f98157e.f98521e.f99265a, true);
    }
}
