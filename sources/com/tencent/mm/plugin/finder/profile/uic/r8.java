package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class r8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f117278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lb f117279e;

    public r8(b32.s1 s1Var, lb lbVar) {
        this.f117278d = s1Var;
        this.f117279e = lbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleNickname$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putStringArrayListExtra("key_url_list", new ArrayList<>(ph5.b0.c(this.f117278d.I0())));
        intent.putExtra("key_preview_avatar", true);
        lb lbVar = this.f117279e;
        np2.c.c(lbVar.getActivity(), intent);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).gc(lbVar.getActivity(), intent);
        fk2.p5 p5Var = fk2.p5.f230556a;
        Activity context = lbVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "icon_avatar", 1, null, false, 24, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleNickname$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
