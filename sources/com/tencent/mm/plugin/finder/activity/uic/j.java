package com.tencent.mm.plugin.finder.activity.uic;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f96404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderContact f96405e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f96406f;

    public j(ImageView imageView, FinderContact finderContact, o oVar) {
        this.f96404d = imageView;
        this.f96405e = finderContact;
        this.f96406f = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$setView$4$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f96404d.getContext();
        String username = this.f96405e.getUsername();
        if (username == null) {
            username = "";
        }
        String str = username;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(oa.b.SOURCE, 2);
        String string = jSONObject.toString();
        vr2 vr2Var = (vr2) this.f96406f.f11289d;
        sw0 sw0Var = vr2Var != null ? (sw0) vr2Var.getCustom(16) : null;
        o oVar = this.f96406f;
        kotlin.jvm.internal.o.d(context);
        kotlin.jvm.internal.o.d(string);
        oVar.M3(context, (128 & 2) != 0 ? null : sw0Var, str, (128 & 8) != 0 ? "" : string, (128 & 16) != 0 ? "" : "link_editnote_avatar_profile", (128 & 32) != 0 ? 0 : 1, (128 & 64) != 0 ? 0 : 1, (128 & 128) != 0 ? 59 : 0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$setView$4$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
