package ck1;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactListView;
import com.tencent.mm.sdk.platformtools.x8;
import yt.u2;

/* loaded from: classes7.dex */
public class k0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnterpriseBizContactListView f24498d;

    public k0(EnterpriseBizContactListView enterpriseBizContactListView) {
        this.f24498d = enterpriseBizContactListView;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        EnterpriseBizContactListView enterpriseBizContactListView = this.f24498d;
        if (enterpriseBizContactListView.f88583x == null) {
            enterpriseBizContactListView.f88583x = new s0(enterpriseBizContactListView);
        }
        s0 s0Var = enterpriseBizContactListView.f88583x;
        int i17 = enterpriseBizContactListView.f88584y;
        int i18 = enterpriseBizContactListView.f88585z;
        if (s0Var.f24544e == null) {
            EnterpriseBizContactListView enterpriseBizContactListView2 = (EnterpriseBizContactListView) s0Var.f24546g.get();
            if (enterpriseBizContactListView2 == null) {
                return false;
            }
            s0Var.f24544e = new y45.q1(enterpriseBizContactListView2.getContext());
        }
        Object tag = view.getTag();
        if (tag == null || !(tag instanceof u0)) {
            return false;
        }
        String str = ((u0) tag).f24554a;
        s0Var.f24543d = str;
        if (x8.K0(str)) {
            return false;
        }
        u2 u2Var = (u2) bv4.n0.c(u2.class);
        String str2 = s0Var.f24543d;
        ((xt.o) u2Var).getClass();
        if (bu0.z.f(str2)) {
            return false;
        }
        y45.q1 q1Var = s0Var.f24544e;
        q1Var.f316746t = view;
        q1Var.g(adapterView, i16, j16, new o0(s0Var, i16), new p0(s0Var), i17, i18);
        return true;
    }
}
