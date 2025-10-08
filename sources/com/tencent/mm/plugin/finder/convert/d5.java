package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class d5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.z0 f97595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97596e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w5 f97597f;

    public d5(sf2.z0 z0Var, c75.s0 s0Var, w5 w5Var) {
        this.f97595d = z0Var;
        this.f97596e = s0Var;
        this.f97597f = w5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshNickName$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sf2.z0 z0Var = this.f97595d;
        FinderObject feedObject = z0Var.E.getFeedObject();
        c75.s0 s0Var = this.f97596e;
        boolean zF = j42.b0.f(feedObject, s0Var, null);
        FinderItem finderItem = z0Var.E;
        Context context = s0Var.f20431e;
        if (!zF) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f97597f.o(context, finderItem, false);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshNickName$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((fk2.f3) mVarC).gf(context, finderItem.getId(), (8 & 4) != 0 ? false : true, (8 & 8) != 0 ? false : false, 1, (8 & 32) != 0 ? false : false);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshNickName$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
