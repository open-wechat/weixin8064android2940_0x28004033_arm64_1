package tz0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.account.friend.widget.RecoverFriendSortView;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.t6;
import nt0.b2;
import rt.z;
import rz0.x1;
import vw4.l;
import vw4.n;
import x90.x;

/* loaded from: classes7.dex */
public class d implements l {

    /* renamed from: a */
    public final /* synthetic */ RecoverFriendSortView f368257a;

    public d(RecoverFriendSortView recoverFriendSortView) {
        this.f368257a = recoverFriendSortView;
    }

    @Override // vw4.l
    public View a(n nVar, View view, ViewGroup viewGroup, int i16, int i17, boolean z16, boolean z17) {
        e eVar;
        RecoverFriendSortView recoverFriendSortView = this.f368257a;
        if (view == null) {
            view = View.inflate(recoverFriendSortView.getContext(), R.layout.cde, null);
            eVar = new e(recoverFriendSortView);
            eVar.f368258a = (ImageView) view.findViewById(R.id.ge4);
            eVar.f368259b = (TextView) view.findViewById(R.id.get);
            eVar.f368260c = (TextView) view.findViewById(R.id.bdd);
            eVar.f368261d = (TextView) view.findViewById(R.id.geq);
            eVar.f368262e = (TextView) view.findViewById(R.id.lv);
            eVar.f368263f = (Button) view.findViewById(R.id.lf);
        } else {
            eVar = (e) view.getTag();
        }
        x1 x1Var = (x1) nVar.f387048b;
        eVar.f368264g = x1Var;
        ((w) ((z) n0.c(z.class))).aa(eVar.f368258a, x1Var.f351052a.field_encryptUsername);
        TextView textView = eVar.f368259b;
        x xVar = (x) n0.c(x.class);
        Context context = view.getContext();
        String str = x1Var.f351052a.field_nickname;
        ((w90.e) xVar).getClass();
        textView.setText(a0.i(context, str));
        t6 t6Var = x1Var.f351053b;
        if (t6Var == null || x8.K0(t6Var.field_msgContent)) {
            eVar.f368261d.setVisibility(8);
        } else {
            eVar.f368261d.setVisibility(0);
            TextView textView2 = eVar.f368259b;
            x xVar2 = (x) n0.c(x.class);
            Context context2 = view.getContext();
            String str2 = t6Var.field_msgContent;
            ((w90.e) xVar2).getClass();
            textView2.setText(a0.i(context2, str2));
        }
        if (recoverFriendSortView.f186282p && z16) {
            eVar.f368260c.setText(nVar.f387047a);
            eVar.f368260c.setVisibility(0);
        } else {
            eVar.f368260c.setVisibility(8);
        }
        if ((!x8.K0(x1Var.f351052a.field_encryptUsername) && b2.H(x1Var.f351052a.field_encryptUsername)) || (!x8.K0(x1Var.f351052a.field_username) && b2.H(x1Var.f351052a.field_username))) {
            eVar.f368262e.setVisibility(0);
            eVar.f368262e.setText(R.string.i8);
            eVar.f368263f.setVisibility(8);
        } else if (x1Var.f351052a.field_addState == 1) {
            eVar.f368262e.setVisibility(0);
            eVar.f368262e.setText(R.string.ffg);
            eVar.f368263f.setVisibility(8);
        } else {
            eVar.f368262e.setVisibility(8);
            eVar.f368263f.setVisibility(0);
            eVar.f368263f.setOnClickListener(new c(this, eVar));
        }
        view.setTag(eVar);
        return view;
    }
}
