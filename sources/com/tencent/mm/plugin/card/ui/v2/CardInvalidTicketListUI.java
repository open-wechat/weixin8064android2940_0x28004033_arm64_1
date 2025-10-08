package com.tencent.mm.plugin.card.ui.v2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.i0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import jm1.q;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rg0.j1;
import rm1.f0;
import rm1.g0;
import rm1.h0;
import rm1.j0;
import rm1.v0;
import rm1.w0;
import wk5.c;
import wq4.os4;
import wq4.rs4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/card/ui/v2/CardInvalidTicketListUI;", "Lcom/tencent/mm/plugin/card/ui/v2/CardNewBaseUI;", "<init>", "()V", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class CardInvalidTicketListUI extends CardNewBaseUI {

    /* renamed from: w */
    public static final /* synthetic */ int f89820w = 0;

    /* renamed from: m */
    public LoadMoreRecyclerView f89821m;

    /* renamed from: n */
    public v0 f89822n;

    /* renamed from: p */
    public int f89824p;

    /* renamed from: r */
    public boolean f89826r;

    /* renamed from: s */
    public boolean f89827s;

    /* renamed from: t */
    public boolean f89828t;

    /* renamed from: v */
    public r3 f89830v;

    /* renamed from: o */
    public final ArrayList f89823o = new ArrayList();

    /* renamed from: q */
    public final int f89825q = 10;

    /* renamed from: u */
    public boolean f89829u = true;

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI
    public void K6(int i16, boolean z16) {
        m2.j("MicroMsg.CardInvalidTicketListUI", "location finish: [%s, %s], ret: %s, isOk: %s", Float.valueOf(this.f89834e), Float.valueOf(this.f89835f), Integer.valueOf(i16), Boolean.valueOf(z16));
        if (this.f89829u) {
            O6();
        } else {
            if (z16) {
                return;
            }
            N6();
        }
    }

    public final void O6() {
        m2.j("MicroMsg.CardInvalidTicketListUI", "do get invalid ticket: %s, %s, %s, %s", Integer.valueOf(this.f89824p), Integer.valueOf(this.f89825q), Boolean.valueOf(this.f89826r), Boolean.valueOf(this.f89827s));
        if (this.f89826r || this.f89827s) {
            return;
        }
        this.f89827s = true;
        new q(this.f89824p, this.f89825q, this.f89834e, this.f89835f).j().s(new f0(this));
    }

    public final v0 P6() {
        v0 v0Var = this.f89822n;
        if (v0Var != null) {
            return v0Var;
        }
        o.o("mTicketAdapter");
        throw null;
    }

    public final LoadMoreRecyclerView Q6() {
        LoadMoreRecyclerView loadMoreRecyclerView = this.f89821m;
        if (loadMoreRecyclerView != null) {
            return loadMoreRecyclerView;
        }
        o.o("mTicketRv");
        throw null;
    }

    public final void R6(Boolean bool) {
        if (bool == null) {
            return;
        }
        r3 r3VarG = null;
        if (bool.booleanValue()) {
            r3VarG = r3.g(getContext(), getString(R.string.zq), true, 3, null);
        } else {
            r3 r3Var = this.f89830v;
            if (r3Var != null) {
                r3Var.dismiss();
            }
        }
        this.f89830v = r3VarG;
    }

    public final void S6(rs4 rs4Var) {
        ArrayList arrayList = this.f89823o;
        if (rs4Var != null) {
            LinkedList page_ticket_element = rs4Var.f409250d;
            o.f(page_ticket_element, "page_ticket_element");
            if (!page_ticket_element.isEmpty()) {
                Iterator it = rs4Var.f409250d.iterator();
                while (it.hasNext()) {
                    os4 os4Var = (os4) it.next();
                    w0 w0Var = new w0();
                    w0Var.f347104d = os4Var;
                    w0Var.f347101a = 2;
                    arrayList.add(w0Var);
                }
            }
        }
        v0 v0VarP6 = P6();
        v0VarP6.f347095f = null;
        v0VarP6.f347093d = arrayList;
        v0VarP6.f347094e = null;
        v0VarP6.f347098i = null;
        v0VarP6.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.rj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.cnr);
        o.f(viewFindViewById, "findViewById(...)");
        this.f89821m = (LoadMoreRecyclerView) viewFindViewById;
        this.f89822n = new v0(true);
        P6().setHasStableIds(true);
        Q6().setAdapter(P6());
        Q6().setLayoutManager(new LinearLayoutManager(getContext()));
        Q6().setEmptyView(findViewById(R.id.bv1));
        ((TextView) Q6().getEmptyView().findViewById(R.id.bv2)).setText(getString(R.string.asz));
        WeImageView weImageView = (WeImageView) Q6().getEmptyView().findViewById(R.id.bv0);
        weImageView.setImageResource(R.raw.icon_history_card_empty);
        weImageView.setIconColor(getResources().getColor(R.color.FG_2));
        i0 i0Var = new i0(this, 1);
        i0Var.h(getResources().getDrawable(R.drawable.kz));
        Q6().N(i0Var);
        Q6().setLoadingView(R.layout.pw);
        Q6().setOnLoadingStateChangedListener(new g0(this));
        Q6().setOnItemClickListener(new h0(this));
        Q6().setOnItemLongClickListener(new rm1.i0(this));
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        hideActionbarLine();
        initView();
        rs4 rs4Var = new rs4();
        String str = (String) j1.u().d().m(y2.USERINFO_CARD_INVALID_TICKET_STRING_SYNC, null);
        if (str != null) {
            byte[] bytes = str.getBytes(c.f393262c);
            o.f(bytes, "getBytes(...)");
            rs4Var.parseFrom(bytes);
        }
        S6(rs4Var);
        setMMTitle(R.string.jxt);
        setBackBtn(new j0(this));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 9);
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rs4 rs4Var = new rs4();
        rs4Var.f409250d = new LinkedList();
        Iterator it = this.f89823o.iterator();
        while (it.hasNext()) {
            os4 os4Var = ((w0) it.next()).f347104d;
            if (os4Var != null) {
                rs4Var.f409250d.add(os4Var);
            }
        }
        byte[] byteArray = rs4Var.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_INVALID_TICKET_STRING_SYNC, new String(byteArray, c.f393262c));
    }
}
