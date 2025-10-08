package com.tencent.mm.plugin.luckymoney.story;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137128d;

    public a(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137128d = envelopeAppBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137128d;
        if (envelopeAppBarLayout.G1) {
            Intent intent = new Intent();
            intent.putExtra("Contact_User", envelopeAppBarLayout.f137102x1.f403898o);
            intent.putExtra("Contact_Scene", 240);
            if (!x8.K0(envelopeAppBarLayout.f137102x1.f403907x)) {
                String string = Uri.parse(envelopeAppBarLayout.f137102x1.f403907x).buildUpon().appendQueryParameter("fromscene", "2").appendQueryParameter("type", "1").build().toString();
                intent.putExtra("biz_profile_enter_from_luck_money_spring_event_url", string);
                i13.h.f266216i = string;
            }
            intent.putExtra("force_get_contact", true);
            oq4.l.n(envelopeAppBarLayout.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, 2);
            i13.i.a(7);
            i13.h.a(88, envelopeAppBarLayout.f137107z1);
            g1.f137184n++;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
