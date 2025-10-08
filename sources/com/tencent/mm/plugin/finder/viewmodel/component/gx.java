package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class gx implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qy f126498a;

    public gx(qy qyVar) {
        this.f126498a = qyVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        qy qyVar = this.f126498a;
        Activity context = qyVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(qyVar.f127557y));
        lVarArr[1] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        lVarArr[2] = new oh5.l("projection_source", Integer.valueOf(qyVar.D));
        return ph5.c1.j(lVarArr);
    }
}
