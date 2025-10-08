package com.tencent.mm.plugin.textstatus.convert.topic;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final x f163459d = new x();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/topic/SquareTitleItemDecoration$onDrawOver$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.SquareTitleItemDecoration", "unFoldIv click", null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/topic/SquareTitleItemDecoration$onDrawOver$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
