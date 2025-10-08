package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderTingAudioCollectionUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.ts0;

/* loaded from: classes2.dex */
public final class aj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileTingAudioWithCollectionUIC f116606d;

    /* renamed from: e */
    public final /* synthetic */ List f116607e;

    public aj(FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC, List list) {
        this.f116606d = finderProfileTingAudioWithCollectionUIC;
        this.f116607e = list;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC$initCollectionListLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("key_enter_profile_type", intent.getIntExtra("key_enter_profile_type", 0));
        FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC = this.f116606d;
        intent.putExtra("finder_username", FinderProfileTingAudioWithCollectionUIC.E3(finderProfileTingAudioWithCollectionUIC));
        intent.putExtra("key_audio_collection_count", finderProfileTingAudioWithCollectionUIC.f116558m);
        intent.putExtra("KEY_FINDER_SELF_FLAG", finderProfileTingAudioWithCollectionUIC.isSelfFlag());
        ts0 ts0VarR = finderProfileTingAudioWithCollectionUIC.f116557i.R();
        j42.z.b(intent, 0, this.f116607e, ts0VarR != null ? ts0VarR.getByteString(2) : null, null);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        AppCompatActivity context = finderProfileTingAudioWithCollectionUIC.getActivity();
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        intent.setClass(context, FinderTingAudioCollectionUI.class);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(999);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderTingAudioCollectionUI", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC$initCollectionListLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
