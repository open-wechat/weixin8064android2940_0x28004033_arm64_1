package com.tencent.mm.plugin.finder.ui.fav;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.pd;
import fk2.p5;
import org.json.JSONException;
import sf2.j5;
import wq4.al2;

/* loaded from: classes2.dex */
public final class r implements c75.y {

    /* renamed from: d */
    public final /* synthetic */ u f121518d;

    public r(u uVar) {
        this.f121518d = uVar;
    }

    @Override // c75.y
    public boolean e(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        u uVar = this.f121518d;
        Activity context = uVar.f121521a;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((pd) zVar.a((AppCompatActivity) context).a(pd.class)).f127382d) {
            return false;
        }
        j5 j5Var = (j5) holder.f20435i;
        FinderGlobalFavFeedFragment fragment = uVar.f121522b;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        jz jzVar = (jz) zVar.b(fragment).e(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        uVar.f121523c.k(adapter, view, i16, holder);
        p5.f230556a.c(al2VarJ3, "channel_feedcard_moreActionPanel", true, j5Var.getItemId(), (48 & 16) != 0 ? null : null, (48 & 32) != 0 ? "" : null);
        return false;
    }
}
