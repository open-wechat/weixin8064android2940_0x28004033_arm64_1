package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class x40 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f120636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f120637e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x40(boolean z16, Context context) {
        super(1);
        this.f120636d = z16;
        this.f120637e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String detailSuffix = (String) obj;
        kotlin.jvm.internal.o.g(detailSuffix, "detailSuffix");
        Intent intent = new Intent();
        intent.putExtra("k_sns_tag_id", 5L);
        intent.putExtra("k_sns_from_settings_about_sns", 2);
        intent.putExtra("k_tag_detail_sns_block_scene", 8);
        intent.putExtra("BLOCK_LIST_TYPE", 2);
        boolean z16 = this.f120636d;
        Context context = this.f120637e;
        if (z16) {
            intent.setClassName(context, "com.tencent.mm.ui.contact.privacy.SnsTagDetailUI");
            intent.addFlags(268435456);
            intent.addFlags(67108864);
            Context context2 = this.f120637e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/finder/storage/FinderNotSeeHimListConfig$getSubTitle$1", "invoke", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/finder/storage/FinderNotSeeHimListConfig$getSubTitle$1", "invoke", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            oq4.l.j(context, "sns", ".ui.SnsTagDetailUI", intent, null);
        }
        return oh5.f0.f319900a;
    }
}
