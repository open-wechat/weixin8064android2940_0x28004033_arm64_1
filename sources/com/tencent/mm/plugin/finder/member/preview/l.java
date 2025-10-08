package com.tencent.mm.plugin.finder.member.preview;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import org.json.JSONException;
import sf2.j5;

/* loaded from: classes2.dex */
public final class l implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f114330d;

    public l(b0 b0Var) {
        this.f114330d = b0Var;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException, Resources.NotFoundException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        b0 b0Var = this.f114330d;
        ArrayList arrayList = b0Var.R;
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        b0Var.K3(arrayList, (j5) obj, i16, 7);
    }
}
