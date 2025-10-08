package dq4;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f215615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f215616e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f215617f;

    public t(z zVar, r rVar, String str) {
        this.f215615d = zVar;
        this.f215616e = rVar;
        this.f215617f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/preference/FMessageSayHiImgHolder$bindData$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        z zVar = this.f215615d;
        intent.setClassName((Context) ((oh5.n) zVar.f215630e).getValue(), "com.tencent.mm.ui.contact.ContactSayHiImagePreviewUI");
        j45.t.e(intent, true);
        intent.putExtra("Contact_User", this.f215616e.f215593a);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.f215617f);
        intent.putExtra("remark_image_path", arrayList2);
        intent.putExtra("selected_item", 0);
        intent.putExtra("view_only", true);
        Context context = (Context) ((oh5.n) zVar.f215630e).getValue();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(intent);
        Collections.reverse(arrayList3);
        ie0.a.d(context, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/preference/FMessageSayHiImgHolder$bindData$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList3.get(0));
        ie0.a.f(context, "com/tencent/mm/pluginsdk/ui/preference/FMessageSayHiImgHolder$bindData$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/preference/FMessageSayHiImgHolder$bindData$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
