package com.tencent.mm.plugin.finder.member.preview;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.oj;
import ph5.c1;

/* loaded from: classes2.dex */
public final class y0 extends ff2.j {

    /* renamed from: e */
    public final oh5.g f114380e;

    /* renamed from: f */
    public final oh5.g f114381f;

    /* renamed from: g */
    public String f114382g;

    /* renamed from: h */
    public String f114383h;

    /* renamed from: i */
    public int f114384i;

    /* renamed from: m */
    public int f114385m;

    /* renamed from: n */
    public com.tencent.mm.protobuf.g f114386n;

    /* renamed from: o */
    public long f114387o;

    /* renamed from: p */
    public String f114388p;

    /* renamed from: q */
    public View f114389q;

    /* renamed from: r */
    public TextView f114390r;

    /* renamed from: s */
    public TextView f114391s;

    /* renamed from: t */
    public final oh5.g f114392t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f114380e = oh5.h.a(new w0(this));
        this.f114381f = oh5.h.a(new x0(this));
        this.f114382g = "";
        this.f114383h = "";
        this.f114388p = "";
        this.f114392t = oh5.h.a(new u0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b2w;
    }

    @Override // ff2.j, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        Bundle arguments;
        Bundle arguments2;
        Bundle arguments3;
        Bundle arguments4;
        Bundle arguments5;
        Bundle arguments6;
        Bundle arguments7;
        super.onCreate(bundle);
        Fragment fragment = getFragment();
        String string = (fragment == null || (arguments7 = fragment.getArguments()) == null) ? null : arguments7.getString("key_author_finder_name");
        if (string == null) {
            string = "";
        }
        this.f114382g = string;
        Fragment fragment2 = getFragment();
        String string2 = (fragment2 == null || (arguments6 = fragment2.getArguments()) == null) ? null : arguments6.getString("key_finder_member_ticket");
        if (string2 == null) {
            string2 = "";
        }
        this.f114383h = string2;
        Fragment fragment3 = getFragment();
        this.f114384i = (fragment3 == null || (arguments5 = fragment3.getArguments()) == null) ? 0 : arguments5.getInt("key_finder_feed_count");
        Fragment fragment4 = getFragment();
        this.f114385m = (fragment4 == null || (arguments4 = fragment4.getArguments()) == null) ? 0 : arguments4.getInt("key_finder_member_feed_type");
        Fragment fragment5 = getFragment();
        this.f114387o = (fragment5 == null || (arguments3 = fragment5.getArguments()) == null) ? 0L : arguments3.getLong("key_member_topic_id");
        Fragment fragment6 = getFragment();
        String string3 = (fragment6 == null || (arguments2 = fragment6.getArguments()) == null) ? null : arguments2.getString("key_member_collection_name");
        this.f114388p = string3 != null ? string3 : "";
        Fragment fragment7 = getFragment();
        byte[] byteArray = (fragment7 == null || (arguments = fragment7.getArguments()) == null) ? null : arguments.getByteArray("key_member_last_buffer");
        if (byteArray != null) {
            this.f114386n = new com.tencent.mm.protobuf.g(byteArray, 0, byteArray.length);
        }
        ((FinderPreviewFeedListLoader) ((oh5.n) this.f114392t).getValue()).setLastBuffer(this.f114386n);
        oh5.g gVar = this.f114381f;
        i0 i0Var = (i0) ((oh5.n) gVar).getValue();
        oh5.g gVar2 = this.f114380e;
        i0Var.N((h0) ((oh5.n) gVar2).getValue());
        ((h0) ((oh5.n) gVar2).getValue()).n((i0) ((oh5.n) gVar).getValue());
        View viewFindViewById = findViewById(R.id.jfn);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f114390r = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.qg3);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f114391s = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.jfo);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f114389q = viewFindViewById3;
        TextView textView = this.f114390r;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mediaCount");
            throw null;
        }
        oj.o0(textView.getPaint(), 0.1f);
        int i16 = this.f114385m;
        if (i16 == 6) {
            TextView textView2 = this.f114390r;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("mediaCount");
                throw null;
            }
            textView2.setText(getContext().getString(R.string.lrc));
        } else if (i16 != 7) {
            TextView textView3 = this.f114390r;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("mediaCount");
                throw null;
            }
            textView3.setText(getContext().getString(R.string.en7, Integer.valueOf(this.f114384i)));
        } else {
            TextView textView4 = this.f114390r;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("mediaCount");
                throw null;
            }
            textView4.setText(getContext().getString(R.string.lrd));
            if (this.f114388p.length() > 0) {
                TextView textView5 = this.f114391s;
                if (textView5 == null) {
                    kotlin.jvm.internal.o.o("collectionNameTv");
                    throw null;
                }
                textView5.setVisibility(0);
                TextView textView6 = this.f114391s;
                if (textView6 == null) {
                    kotlin.jvm.internal.o.o("collectionNameTv");
                    throw null;
                }
                textView6.setText(getContext().getString(R.string.lre, this.f114388p));
            }
        }
        View view = this.f114389q;
        if (view == null) {
            kotlin.jvm.internal.o.o("payBtn");
            throw null;
        }
        view.setOnClickListener(new v0(this));
        Fragment fragment8 = getFragment();
        jz jzVar = fragment8 != null ? (jz) d05.z.f207384a.b(fragment8).e(jz.class) : null;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        View view2 = this.f114389q;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("payBtn");
            throw null;
        }
        ((kq1.a) vVar).pe(view2, "become_member");
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view3 = this.f114389q;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("payBtn");
            throw null;
        }
        ((kq1.a) vVar2).ae(view3, 40, 25496);
        lq1.v vVar3 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view4 = this.f114389q;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("payBtn");
            throw null;
        }
        oh5.l[] lVarArr = new oh5.l[6];
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ff2.b bVar = (ff2.b) zVar.a((AppCompatActivity) context).e(ff2.b.class);
        lVarArr[0] = new oh5.l("member_zone_inlet_source", bVar != null ? Integer.valueOf(bVar.f228662d) : null);
        lVarArr[1] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        lVarArr[2] = new oh5.l("finder_username", this.f114382g);
        lVarArr[3] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        lVarArr[4] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
        lVarArr[5] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        ((kq1.a) vVar3).Xd(view4, c1.j(lVarArr));
        if (this.f114385m == 0) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(getFragment(), qq1.c.FinderPreviewFeedListVideoUI);
        } else {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(getFragment(), qq1.c.FinderPreviewFeedListLiveUI);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(getFragment(), 12, 27010);
        lq1.v vVar4 = (lq1.v) bv4.n0.c(lq1.v.class);
        Fragment fragment9 = getFragment();
        oh5.l[] lVarArr2 = new oh5.l[6];
        lVarArr2[0] = new oh5.l("finder_username", this.f114382g);
        lVarArr2[1] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        lVarArr2[2] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ff2.b bVar2 = (ff2.b) zVar.a((AppCompatActivity) context2).e(ff2.b.class);
        lVarArr2[3] = new oh5.l("member_inlet_source", Integer.valueOf(bVar2 != null ? bVar2.f228662d : 0));
        lVarArr2[4] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
        lVarArr2[5] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        ((kq1.a) vVar4).Xd(fragment9, c1.j(lVarArr2));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((h0) ((oh5.n) this.f114380e).getValue()).onDetach();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f114380e = oh5.h.a(new w0(this));
        this.f114381f = oh5.h.a(new x0(this));
        this.f114382g = "";
        this.f114383h = "";
        this.f114388p = "";
        this.f114392t = oh5.h.a(new u0(this));
    }
}
