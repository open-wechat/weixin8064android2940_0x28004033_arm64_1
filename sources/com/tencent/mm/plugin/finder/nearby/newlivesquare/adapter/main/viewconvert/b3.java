package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.List;
import pp2.la;
import wq4.al2;
import wq4.rv1;
import wq4.y22;

/* loaded from: classes2.dex */
public class b3 extends c75.r {

    /* renamed from: e */
    public final al2 f114664e;

    public b3(al2 contextObj) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f114664e = contextObj;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void n(ug2.c0 r21, c75.s0 r22, android.view.View r23, com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.b3 r24) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.b3.n(ug2.c0, c75.s0, android.view.View, com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.b3):void");
    }

    @Override // c75.r
    public int e() {
        return R.layout.c6w;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        rv1 rv1Var;
        FinderContact finderContact;
        rv1 rv1Var2;
        FinderContact finderContact2;
        String username;
        ug2.c0 item = (ug2.c0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.hkh);
        oe2.p1 p1Var = oe2.p1.f319052a;
        y22 y22Var = item.f372835d;
        if (imageView != null) {
            rv1 rv1Var3 = (rv1) y22Var.getCustom(0);
            String string2 = rv1Var3 != null ? rv1Var3.getString(2) : null;
            if (string2 == null || string2.length() == 0) {
                FinderContact finderContact3 = (FinderContact) y22Var.getCustom(1);
                string2 = finderContact3 != null ? finderContact3.getHeadUrl() : null;
            }
            if (string2 == null || string2.length() == 0) {
                imageView.setImageDrawable(null);
            } else {
                p1Var.e().c(new oe2.z3(string2, f40.f119622f), imageView, p1Var.h(oe2.o1.f319037s));
            }
            FinderContact finderContact4 = (FinderContact) y22Var.getCustom(1);
            if (finderContact4 != null && (username = finderContact4.getUsername()) != null) {
                if (!(username.length() > 0)) {
                    username = null;
                }
                if (username != null) {
                    imageView.setOnClickListener(new y2(this, holder, username));
                }
            }
        }
        ImageView imageView2 = (ImageView) holder.n(R.id.hln);
        if (imageView2 != null) {
            FinderContact finderContact5 = (FinderContact) y22Var.getCustom(1);
            String headUrl = finderContact5 != null ? finderContact5.getHeadUrl() : null;
            if (headUrl != null) {
                if (!(headUrl.length() > 0)) {
                    headUrl = null;
                }
                if (headUrl != null) {
                    p1Var.a().c(new oe2.w(headUrl, null, 2, null), imageView2, p1Var.h(oe2.o1.f319029h));
                }
            }
        }
        TextView textView = (TextView) holder.n(R.id.ooe);
        if (textView != null) {
            FinderContact finderContact6 = (FinderContact) y22Var.getCustom(1);
            textView.setText(finderContact6 != null ? finderContact6.getNickname() : null);
        }
        ImageView imageView3 = (ImageView) holder.n(R.id.hkc);
        if (imageView3 != null && (finderContact2 = (FinderContact) y22Var.getCustom(1)) != null) {
            FinderAuthInfo finderAuthInfoE = b32.d.e(b32.d.b(finderContact2, false));
            FinderAuthInfo authInfo = finderAuthInfoE == null ? finderContact2.getAuthInfo() : finderAuthInfoE;
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            la.a(b32.g1.f11555a, imageView3, authInfo, 0, 4, null);
        }
        TextView textView2 = (TextView) holder.n(R.id.om4);
        if (textView2 != null && (rv1Var2 = (rv1) y22Var.getCustom(0)) != null) {
            textView2.setText(md2.j4.t(md2.j4.f304079a, rv1Var2, R.string.csf, false, false, false, 20, null));
        }
        TextView textView3 = (TextView) holder.n(R.id.om7);
        if (textView3 != null) {
            rv1 rv1Var4 = (rv1) y22Var.getCustom(0);
            textView3.setText(rv1Var4 != null ? rv1Var4.getString(3) : null);
        }
        View viewN = holder.n(R.id.hmz);
        if (viewN != null) {
            n(item, holder, viewN, this);
            viewN.setOnClickListener(new z2(item, holder, this, i16, viewN));
        }
        View viewN2 = holder.n(R.id.hmz);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewN2, "live_square_notice");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        lVarArr[0] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        lVarArr[1] = new oh5.l("live_label_type", Integer.valueOf(item.f372836e.f406996d));
        lVarArr[2] = new oh5.l("finder_username", (y22Var == null || (finderContact = (FinderContact) y22Var.getCustom(1)) == null) ? null : finderContact.getUsername());
        lVarArr[3] = new oh5.l("live_room_type", Integer.valueOf(i17));
        if (y22Var == null || (rv1Var = (rv1) y22Var.getCustom(0)) == null || (string = rv1Var.getString(4)) == null) {
            string = "";
        }
        lVarArr[4] = new oh5.l("live_notice_id", string);
        ((kq1.a) vVar).Xd(viewN2, ph5.c1.j(lVarArr));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(viewN2, new a3(item, holder));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewN2, 40, 25388);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
