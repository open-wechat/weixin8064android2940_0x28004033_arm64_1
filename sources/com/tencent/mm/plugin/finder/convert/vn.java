package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class vn implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeImageView f99100d;

    /* renamed from: e */
    public final /* synthetic */ wn f99101e;

    /* renamed from: f */
    public final /* synthetic */ sf2.j3 f99102f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f99103g;

    public vn(WeImageView weImageView, wn wnVar, sf2.j3 j3Var, c75.s0 s0Var) {
        this.f99100d = weImageView;
        this.f99101e = wnVar;
        this.f99102f = j3Var;
        this.f99103g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String username;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderMsgCommentNewConvert$bindOperateLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeImageView weImageView = this.f99100d;
        Object tag = weImageView.getTag(R.id.qco);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        boolean z16 = !(bool != null ? bool.booleanValue() : false);
        wn wnVar = this.f99101e;
        di5.p pVar = wnVar.f99195m;
        Boolean boolValueOf = Boolean.valueOf(z16);
        sf2.j3 j3Var = this.f99102f;
        pVar.invoke(boolValueOf, j3Var);
        weImageView.setTag(R.id.qco, Boolean.valueOf(z16));
        c75.s0 s0Var = this.f99103g;
        if (z16) {
            weImageView.setImageResource(R.raw.icons_filled_good);
            weImageView.setIconColor(s0Var.f20431e.getResources().getColor(R.color.Red_100));
            gl.dd ddVar = j3Var.f355358d;
            int i16 = ddVar.field_extFlag;
            Pattern pattern = ah0.v.f3296a;
            ddVar.field_extFlag = i16 | 128;
            kotlin.jvm.internal.o.d(view);
            j42.a1.d(view);
        } else {
            weImageView.setImageResource(R.raw.icons_outlined_star_new);
            weImageView.setIconColor(s0Var.f20431e.getResources().getColor(R.color.FG_0));
            gl.dd ddVar2 = j3Var.f355358d;
            int i17 = ddVar2.field_extFlag;
            Pattern pattern2 = ah0.v.f3296a;
            ddVar2.field_extFlag = i17 & (-129);
        }
        long j16 = wnVar.f99193h.f99265a == 2 ? 15L : 14L;
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int i18 = wnVar.f99193h.f99265a;
        FinderContact finderContact = j3Var.f355358d.field_contact;
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        String strJ = FinderMsgContract.j(finderMsgContract, context, i18, false, username, j3Var.f355358d, false, false, true, true, 100, null);
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        fk2.f3.Mc((fk2.f3) mVarC, context2, j16, 1L, false, wnVar.f99193h.f99265a, 6, strJ, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderMsgCommentNewConvert$bindOperateLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
