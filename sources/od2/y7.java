package od2;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import pp2.qa;
import wq4.sq1;
import wq4.uq1;

/* loaded from: classes9.dex */
public final class y7 extends c75.q0 {

    /* renamed from: h */
    public final Context f318731h;

    /* renamed from: i */
    public final k72.r0 f318732i;

    /* renamed from: m */
    public final int f318733m;

    /* renamed from: n */
    public final RecyclerView f318734n;

    /* renamed from: o */
    public final kotlinx.coroutines.x0 f318735o;

    /* renamed from: p */
    public final List f318736p;

    public y7(Context context, k72.r0 controller, int i16, RecyclerView recyclerView, kotlinx.coroutines.x0 x0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f318731h = context;
        this.f318732i = controller;
        this.f318733m = i16;
        this.f318734n = recyclerView;
        this.f318735o = x0Var;
        this.f318736p = new ArrayList();
    }

    public static final void A(y7 y7Var, int i16, sq1 sq1Var) {
        y7Var.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(y7Var.f318731h, false, 1);
        i1Var.f198461i = new w7(y7Var);
        i1Var.f198469q = new x7(y7Var, i16, sq1Var);
        y7Var.C(2, f9.f318160i, y7Var.f318733m, 1, sq1Var.f410100o.f412736d);
        i1Var.u();
    }

    public final void C(int i16, f9 element, int i17, int i18, uq1 uq1Var) {
        kotlin.jvm.internal.o.g(element, "element");
        boolean zB1 = md2.k4.f304092a.B1();
        int i19 = element.f318167d;
        if (zB1) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.i4 i4Var = yc2.i4.T1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i16);
            jSONObject.put("element", i19);
            jSONObject.put("tab_name", H(i17));
            jSONObject.put("pos", i18);
            if (uq1Var != null) {
                jSONObject.put("song_id", uq1Var.f411870d);
                jSONObject.put("song_name", uq1Var.f411871e);
                jSONObject.put("duration", uq1Var.f411874h);
                jSONObject.put("singer_mid", uq1Var.f411872f);
                jSONObject.put("singer_name", uq1Var.f411873g);
            }
            qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        yc2.q3 q3Var = yc2.q3.f434360k2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", i16);
        jSONObject2.put("element", i19);
        jSONObject2.put("tab_name", H(i17));
        jSONObject2.put("pos", i18);
        if (uq1Var != null) {
            jSONObject2.put("song_id", uq1Var.f411870d);
            jSONObject2.put("song_name", uq1Var.f411871e);
            jSONObject2.put("duration", uq1Var.f411874h);
            jSONObject2.put("singer_mid", uq1Var.f411872f);
            jSONObject2.put("singer_name", uq1Var.f411873g);
        }
        yc2.p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void F(List songList, boolean z16) {
        kotlin.jvm.internal.o.g(songList, "songList");
        List list = this.f318736p;
        ((ArrayList) list).clear();
        ArrayList arrayList = new ArrayList(ph5.d0.q(songList, 10));
        Iterator it = songList.iterator();
        while (it.hasNext()) {
            arrayList.add(new j7(k7.f318335e, (sq1) it.next(), null, 4, null));
        }
        ((ArrayList) list).addAll(arrayList);
        if ((!songList.isEmpty()) && z16) {
            ((ArrayList) list).add(new j7(k7.f318336f, null, null, 6, null));
        }
        notifyDataSetChanged();
    }

    public final void G(View view, boolean z16) {
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "setViewVisible", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "setViewVisible", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "setViewVisible", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "setViewVisible", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final String H(int i16) {
        Context context = this.f318731h;
        if (i16 == 0) {
            String string = context.getString(R.string.mo3);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        if (i16 == 1) {
            String string2 = context.getString(R.string.mo1);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            return string2;
        }
        if (i16 != 2) {
            return "";
        }
        String string3 = context.getString(R.string.mnn);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        return string3;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f318736p).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((j7) ((ArrayList) this.f318736p).get(i16)).f318303a.ordinal();
    }

    @Override // c75.q0
    public void v(c75.r0 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f318736p;
        k7 k7Var = ((j7) ((ArrayList) list).get(i16)).f318303a;
        k7 k7Var2 = k7.f318335e;
        Context context = this.f318731h;
        if (k7Var != k7Var2) {
            if (k7Var != k7.f318334d) {
                if (k7Var == k7.f318336f) {
                    return;
                }
                return;
            }
            g7 g7Var = (g7) holder;
            i7 i7Var = ((j7) ((ArrayList) list).get(i16)).f318305c;
            if (i7Var == null) {
                return;
            }
            i7 i7Var2 = i7.f318269d;
            TextView textView = g7Var.f318206e;
            if (i7Var == i7Var2) {
                textView.setText(context.getString(R.string.mo3));
                kotlin.jvm.internal.o.f(textView, "<get-tvLabel>(...)");
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
                textView.setLayoutParams(layoutParams2);
                return;
            }
            textView.setText(context.getString(R.string.mo1));
            kotlin.jvm.internal.o.f(textView, "<get-tvLabel>(...)");
            ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
            if (layoutParams3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = com.tencent.mm.plugin.appbrand.ui.t5.a(context, 16);
            textView.setLayoutParams(layoutParams4);
            return;
        }
        h7 h7Var = (h7) holder;
        sq1 sq1Var = ((j7) ((ArrayList) list).get(i16)).f318304b;
        if (sq1Var == null) {
            return;
        }
        uq1 basic_info = sq1Var.f410100o.f412736d;
        kotlin.jvm.internal.o.f(basic_info, "basic_info");
        x4 x4Var = new x4(null, null, null, null, 0, null, 0, 0, 0, false, 0, 2047, null);
        x4Var.f318682a = basic_info.f411870d;
        x4Var.f318683b = basic_info.f411871e;
        x4Var.f318684c = basic_info.f411872f;
        String str = basic_info.f411873g;
        x4Var.f318685d = str;
        x4Var.f318686e = basic_info.f411874h;
        x4Var.f318687f = basic_info.f411875i;
        x4Var.f318688g = basic_info.f411876m;
        x4Var.f318689h = basic_info.f411877n;
        x4Var.f318690i = basic_info.f411878o;
        CharSequence string = context.getResources().getString(R.string.d4r, str, xi0.m.f423963a.b(x4Var.f318686e, ":"));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str2 = x4Var.f318683b;
        TextView textView2 = h7Var.f318227e;
        float textSize = textView2.getTextSize();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str2, textSize);
        if (!(str == null || str.length() == 0)) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            float textSize2 = textView2.getTextSize();
            ((w90.e) xVar2).getClass();
            string = com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize2);
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        oe2.z3 z3Var = new oe2.z3(x4Var.f318687f, f40.f119622f);
        ij0.f fVar = new ij0.f();
        fVar.f270473g = R.drawable.co_;
        gj0.c cVarB = dVarE.b(z3Var, fVar.a());
        MMRoundCornerImageView mMRoundCornerImageView = h7Var.f318229g;
        kotlin.jvm.internal.o.f(mMRoundCornerImageView, "<get-songCover>(...)");
        cVarB.b(mMRoundCornerImageView, true);
        textView2.setText(spannableStringJ);
        h7Var.f318228f.setText(context.getString(R.string.mnr, string));
        FinderContact finderContact = (FinderContact) sq1Var.f410097i.getCustom(0);
        fj0.d dVarA = p1Var.a();
        oe2.w wVar = new oe2.w(finderContact != null ? finderContact.getHeadUrl() : null, null, 2, null);
        ImageView imageView = h7Var.f318231i;
        kotlin.jvm.internal.o.f(imageView, "<get-ivRequester>(...)");
        dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
        h7Var.f318232m.setText(finderContact != null ? finderContact.getNickname() : null);
        if (sq1Var.f410098m == 1) {
            TextView textView3 = h7Var.f318234o;
            kotlin.jvm.internal.o.f(textView3, "<get-btnDelete>(...)");
            int i17 = this.f318733m;
            k72.r0 r0Var = this.f318732i;
            int i18 = i17 == 2 && (r0Var.V3() || ((ae2.g) r0Var.business(ae2.g.class)).G3(sq1Var)) ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i18));
            Collections.reverse(arrayList);
            ie0.a.d(textView3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "bindSongItem", "(ILcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$PlayListSongViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(textView3, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "bindSongItem", "(ILcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$PlayListSongViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            WeImageView weImageView = h7Var.f318233n;
            kotlin.jvm.internal.o.f(weImageView, "<get-ivDelete>(...)");
            int i19 = i17 == 0 && (r0Var.V3() || ((ae2.g) r0Var.business(ae2.g.class)).G3(sq1Var)) ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i19));
            Collections.reverse(arrayList2);
            ie0.a.d(weImageView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "bindSongItem", "(ILcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$PlayListSongViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(weImageView, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "bindSongItem", "(ILcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$PlayListSongViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            WeImageView weImageView2 = h7Var.f318235p;
            kotlin.jvm.internal.o.f(weImageView2, "<get-ivTop>(...)");
            int i26 = i17 == 0 && r0Var.V3() && i16 > 0 ? 0 : 8;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(i26));
            Collections.reverse(arrayList3);
            ie0.a.d(weImageView2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "bindSongItem", "(ILcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$PlayListSongViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(weImageView2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "bindSongItem", "(ILcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$PlayListSongViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setOnClickListener(new l7(this, i16, sq1Var));
            textView3.setOnClickListener(new m7(this, i16, sq1Var));
            weImageView2.setOnClickListener(new p7(i16, sq1Var, this));
        }
        int i27 = sq1Var.f410098m;
        TextView textView4 = h7Var.f318236q;
        if (i27 != 3 || sq1Var.f410102q == 0) {
            kotlin.jvm.internal.o.f(textView4, "<get-tvScore>(...)");
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(textView4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "bindSongItem", "(ILcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$PlayListSongViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(textView4, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "bindSongItem", "(ILcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$PlayListSongViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            kotlin.jvm.internal.o.f(textView4, "<get-tvScore>(...)");
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(textView4, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "bindSongItem", "(ILcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$PlayListSongViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView4.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(textView4, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter", "bindSongItem", "(ILcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$PlayListSongViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            String string2 = context.getString(R.string.mny, String.valueOf(sq1Var.f410102q));
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String str3 = sq1Var.f410101p;
            if (!(str3 == null || wk5.n0.K(str3))) {
                string2 = string2 + '\u00b7' + context.getString(R.string.mnj, sq1Var.f410101p);
            }
            textView4.setText(string2);
        }
        WeButton weButton = h7Var.f318230h;
        kotlin.jvm.internal.o.f(weButton, "<get-btnRequestSong>(...)");
        G(weButton, (sq1Var.f410098m == 3) && !x4Var.a());
        TextView textView5 = h7Var.f318238s;
        kotlin.jvm.internal.o.f(textView5, "<get-tvHasReqeusted>(...)");
        G(textView5, (sq1Var.f410098m == 3) && x4Var.a());
        weButton.setOnClickListener(new t7(i16, sq1Var, this, x4Var, h7Var));
    }

    @Override // c75.q0
    public void w(c75.r0 holder, int i16, List payloads) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        v(holder, i16);
    }

    @Override // c75.q0
    public c75.r0 x(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        k7 k7Var = k7.f318334d;
        Context context = this.f318731h;
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.dss, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new h7(this, viewInflate);
        }
        k7 k7Var2 = k7.f318334d;
        if (i16 == 0) {
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.dsk, parent, false);
            kotlin.jvm.internal.o.d(viewInflate2);
            return new g7(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(context).inflate(R.layout.ami, parent, false);
        kotlin.jvm.internal.o.d(viewInflate3);
        return new f7(this, viewInflate3);
    }
}
