package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.bf2;

/* loaded from: classes2.dex */
public final class n2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBaseMediaBanner f124658d;

    public n2(FinderBaseMediaBanner finderBaseMediaBanner) {
        this.f124658d = finderBaseMediaBanner;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String username;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBaseMediaBanner$refreshRefUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        FinderBaseMediaBanner finderBaseMediaBanner = this.f124658d;
        bf2 refFeedInfo = finderBaseMediaBanner.getRefFeedInfo();
        kotlin.jvm.internal.o.d(refFeedInfo);
        FinderContact finderContact = (FinderContact) refFeedInfo.getCustom(2);
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        intent.putExtra("finder_username", username);
        fz fzVar = jz.f126821y1;
        Context context = finderBaseMediaBanner.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        fzVar.c(context, intent);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context2 = finderBaseMediaBanner.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        j0Var.pe(context2, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBaseMediaBanner$refreshRefUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
