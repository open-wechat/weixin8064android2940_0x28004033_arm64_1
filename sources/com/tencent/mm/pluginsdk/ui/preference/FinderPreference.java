package com.tencent.mm.pluginsdk.ui.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import b32.g1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.repairer.config.chatting.RepairerConfigContactFinderItemNewStyle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.sj;
import fx1.b;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import lq1.v;
import mz.m;
import nz.q;
import nz.r;
import pp2.f5;
import qy1.d;
import wq4.mj6;

/* loaded from: classes.dex */
public final class FinderPreference extends Preference {
    public String K;
    public final List L;
    public final List M;
    public View N;
    public final MMActivity P;
    public mj6 Q;
    public boolean R;
    public View S;

    public FinderPreference(Context context) {
        this(context, null);
        this.P = (MMActivity) context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        List list = this.L;
        ((LinkedList) list).clear();
        ((LinkedList) list).add((ImageView) view.findViewById(R.id.h9p));
        ((LinkedList) list).add((ImageView) view.findViewById(R.id.h9q));
        ((LinkedList) list).add((ImageView) view.findViewById(R.id.h9r));
        ((LinkedList) list).add((ImageView) view.findViewById(R.id.h9s));
        List list2 = this.M;
        ((LinkedList) list2).clear();
        ((LinkedList) list2).add((ImageView) view.findViewById(R.id.r_g));
        ((LinkedList) list2).add((ImageView) view.findViewById(R.id.r_h));
        ((LinkedList) list2).add((ImageView) view.findViewById(R.id.r_i));
        ((LinkedList) list2).add((ImageView) view.findViewById(R.id.r_j));
        TextView textView = (TextView) view.findViewById(R.id.f39661rt);
        if (!x8.K0(this.K)) {
            textView.setText(this.K);
            sj.b(textView);
            Context context = this.f186180d;
            textView.setTextSize(0, a.h(context, R.dimen.f36662gz));
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = a.h(context, R.dimen.f36598f7);
            textView.setLayoutParams(layoutParams);
        }
        this.N = view.findViewById(R.id.f39630qy);
        int iC = d.g().c(new RepairerConfigContactFinderItemNewStyle());
        MMActivity mMActivity = this.P;
        if (iC == 1) {
            TextView textView2 = (TextView) view.findViewById(R.id.fuv);
            TextView textView3 = (TextView) view.findViewById(R.id.f41001qj3);
            ImageView imageView = (ImageView) view.findViewById(R.id.e_c);
            mj6 mj6Var = this.Q;
            if (mj6Var != null && mj6Var.getInteger(1) == 0) {
                int size = this.Q.getList(2).size();
                int size2 = this.Q.getList(6).size();
                if (size > 0 || (size2 > 0 && d.g().c(new RepairerConfigContactFinderItemNewStyle()) == 1)) {
                    ((LinearLayout.LayoutParams) ((ImageView) view.findViewById(R.id.m38)).getLayoutParams()).topMargin = a.b(mMActivity, 19);
                } else {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
                    layoutParams2.topMargin = a.b(mMActivity, 0);
                    layoutParams2.gravity = 16;
                }
            }
            for (int i16 = 0; i16 < ((LinkedList) list).size(); i16++) {
                ((ImageView) ((LinkedList) list).get(i16)).getLayoutParams().height = a.b(mMActivity, 48);
            }
            for (int i17 = 0; i17 < ((LinkedList) list2).size(); i17++) {
                ((ImageView) ((LinkedList) list2).get(i17)).getLayoutParams().height = a.b(mMActivity, 12);
            }
            mj6 mj6Var2 = this.Q;
            if (mj6Var2 != null && ((FinderContact) mj6Var2.getCustom(0)) != null) {
                textView2.setText(((FinderContact) this.Q.getCustom(0)).getNickname());
                textView2.setVisibility(0);
                if (((FinderContact) this.Q.getCustom(0)).getAuthInfo() != null && ((FinderContact) this.Q.getCustom(0)).getAuthInfo().getAuthProfession() != null && ((FinderContact) this.Q.getCustom(0)).getAuthInfo().getAuthProfession().length() > 0) {
                    ((f5) n0.c(f5.class)).getClass();
                    g1.f11555a.b(imageView, ((FinderContact) this.Q.getCustom(0)).getAuthInfo(), 1);
                    textView3.setText(((FinderContact) this.Q.getCustom(0)).getAuthInfo().getAuthProfession());
                    textView3.setVisibility(0);
                    float fB = a.B(mMActivity) - a.b(mMActivity, 148);
                    float fMeasureText = textView2.getPaint().measureText(((FinderContact) this.Q.getCustom(0)).getNickname());
                    float fMeasureText2 = textView3.getPaint().measureText(((FinderContact) this.Q.getCustom(0)).getAuthInfo().getAuthProfession());
                    float f16 = fB / 2.0f;
                    if (fMeasureText >= f16 && fMeasureText2 >= f16) {
                        int i18 = (int) f16;
                        textView2.setMaxWidth(i18);
                        textView3.setMaxWidth(i18);
                    } else if (fMeasureText > fMeasureText2) {
                        textView2.setMaxWidth((int) (fB - fMeasureText2));
                    } else if (imageView.getVisibility() == 0) {
                        textView3.setMaxWidth((int) ((fB - fMeasureText) - a.b(mMActivity, 24)));
                    } else {
                        textView3.setMaxWidth((int) (fB - fMeasureText));
                    }
                }
            }
        } else {
            ((ViewGroup.MarginLayoutParams) this.N.getLayoutParams()).topMargin = a.b(mMActivity, 0);
            View viewFindViewById = view.findViewById(R.id.k3k);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/preference/FinderPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/preference/FinderPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) textView.getLayoutParams();
            layoutParams3.topMargin = a.b(mMActivity, 0);
            layoutParams3.gravity = 16;
        }
        HashMap map = new HashMap();
        ((m) ((r) n0.c(r.class))).getClass();
        map.put("finder_tab_context_id", b.d());
        ((m) ((r) n0.c(r.class))).getClass();
        map.put("finder_context_id", b.c());
        ((m) ((q) n0.c(q.class))).getClass();
        map.put("comment_scene", ex1.a.f224471n);
        if (((FinderContact) this.Q.getCustom(0)) != null) {
            map.put("author_finder_username", ((FinderContact) this.Q.getCustom(0)).getUsername());
            if (((FinderContact) this.Q.getCustom(0)).getAuthInfo() != null) {
                map.put("authentication_type", ((FinderContact) this.Q.getCustom(0)).getAuthInfo().getAuthProfession());
            }
        }
        map.put("display_style", Integer.valueOf(d.g().c(new RepairerConfigContactFinderItemNewStyle())));
        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
        aVar.xd(view, 40, 1, false);
        kq1.a aVar2 = (kq1.a) aVar.ae(view, 40, 25496);
        aVar2.pe(view, "wx_business_card_sph_inlet");
        aVar2.Xd(view, map);
        T();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        if (this.S == null) {
            View viewG = super.G(viewGroup);
            LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
            ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
            viewGroup2.removeAllViews();
            layoutInflater.inflate(R.layout.bze, viewGroup2);
            this.S = viewG;
        }
        return this.S;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void T() {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.preference.FinderPreference.T():void");
    }

    public FinderPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.P = (MMActivity) context;
    }

    public FinderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = "";
        this.L = new LinkedList();
        this.M = new LinkedList();
        this.Q = null;
        this.R = false;
        this.P = (MMActivity) context;
        this.K = context.getString(R.string.cfj);
        this.G = R.layout.byv;
    }
}
