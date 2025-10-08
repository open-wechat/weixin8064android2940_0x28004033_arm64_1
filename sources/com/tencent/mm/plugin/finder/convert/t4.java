package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class t4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.z0 f98880d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98881e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w5 f98882f;

    public t4(sf2.z0 z0Var, c75.s0 s0Var, w5 w5Var) {
        this.f98880d = z0Var;
        this.f98881e = s0Var;
        this.f98882f = w5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshAvatar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sf2.z0 z0Var = this.f98880d;
        FinderObject feedObject = z0Var.E.getFeedObject();
        c75.s0 s0Var = this.f98881e;
        boolean zF = j42.b0.f(feedObject, s0Var, null);
        FinderItem finderItem = z0Var.E;
        Context context = s0Var.f20431e;
        if (!zF) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f98882f.o(context, finderItem, true);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshAvatar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((fk2.f3) mVarC).gf(context, finderItem.getId(), (8 & 4) != 0 ? false : true, (8 & 8) != 0 ? false : false, 1, (8 & 32) != 0 ? false : true);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshAvatar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
