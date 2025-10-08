package u32;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.c3;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.FinderInteractionLabelGroupView;
import com.tencent.mm.plugin.finder.view.FinderInterceptFrameLayout;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fk2.f3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import oe2.z3;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.et0;
import wq4.mj;
import wq4.p61;
import wq4.r61;
import wq4.uc;
import wq4.w26;

/* loaded from: classes2.dex */
public abstract class k0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final CommentDrawerContract.NPresenter f369371e;

    /* renamed from: f, reason: collision with root package name */
    public final long f369372f;

    /* renamed from: g, reason: collision with root package name */
    public h22.g f369373g;

    public k0(CommentDrawerContract.NPresenter presenter, long j16) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f369371e = presenter;
        this.f369372f = j16;
    }

    public final void n(c75.s0 holder, sf2.y0 item, int i16, String tag) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(tag, "tag");
        View viewN = holder.n(R.id.dz8);
        com.tencent.mm.sdk.platformtools.m2.j(tag, "blinkView, " + i16 + ", blink:" + item.f355674v + ", hasBlink:" + item.f355676x + " isBlinking:" + item.f355677y, null);
        if (!item.f355677y) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert", "blinkView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert", "blinkView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (!item.f355674v || item.f355676x || item.f355677y) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(tag, "begin blink animation " + i16 + ", duration:" + item.f355675w, null);
        item.f355676x = true;
        item.f355677y = true;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert", "blinkView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert", "blinkView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert", "blinkView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewN.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert", "blinkView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewN.animate().alpha(0.0f).setDuration(1000L).setStartDelay(item.f355675w).setListener(new w(viewN, item, tag, i16)).start();
    }

    public final void o(c75.s0 holder) throws Exception {
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderInterceptFrameLayout finderInterceptFrameLayout = (FinderInterceptFrameLayout) holder.n(R.id.rrw);
        if (finderInterceptFrameLayout != null) {
            finderInterceptFrameLayout.setInterceptListener(new x(this));
        }
        FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) holder.n(R.id.c6d);
        finderCollapsibleTextView.setLimitLine(4);
        finderCollapsibleTextView.setCollapse(true);
        finderCollapsibleTextView.e(false, true);
        finderCollapsibleTextView.setExpandTextColor(holder.f20431e.getResources().getColor(R.color.f35954qk, null));
        finderCollapsibleTextView.setOnCollapse(new y(holder, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final String p(String str, String str2) throws JSONException {
        String string = 0;
        string = 0;
        string = 0;
        string = 0;
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                boolean z16 = true;
                if (!jSONObject.has(str2)) {
                    z16 = false;
                }
                if (z16) {
                    string = jSONObject.getString(str2);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            }
            return string == 0 ? "" : string;
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderCommentConvert", e17.getMessage(), string);
            return "";
        }
    }

    public final void q(sf2.y0 item, c75.s0 holder, boolean z16) throws JSONException {
        oh5.f0 f0Var;
        String string;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        et0 advertisement_info = item.f355659d.D0().getAdvertisement_info();
        String str = (advertisement_info == null || (string = advertisement_info.getString(4)) == null) ? "" : string;
        mj bizInfo = item.f355659d.getBizInfo();
        Context context = holder.f20431e;
        if (bizInfo != null) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string2 = bizInfo.getString(0);
            String str2 = string2 != null ? string2 : "";
            CommentDrawerContract.NPresenter nPresenter = this.f369371e;
            sf2.g0.b(item, context, str2, nPresenter.getCommentScene(), nPresenter.i0(), str);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            String strE1 = item.f355659d.e1();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            sf2.g0.d(item, strE1, context, str);
        }
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f3Var.gf(context, item.f355659d.field_feedId, true, true, 1, z16);
    }

    public void r(c75.s0 holder, sf2.y0 item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        holder.f20435i = item;
    }

    public final void s(c75.s0 holder, sf2.y0 item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.q(R.id.f40501c85, com.tencent.mm.plugin.finder.assist.w2.k(holder.f20431e, item.f355659d.G0() * 1000));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(sf2.y0 r12, c75.s0 r13) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u32.k0.t(sf2.y0, c75.s0):void");
    }

    public final void u(sf2.y0 item, c75.s0 holder) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (((Boolean) a20.f118939a.C().p()).booleanValue()) {
            holder.s(R.id.f42694l23, 8);
            LinkedList<p61> interaction_label_list = item.f355659d.D0().getInteraction_label_list();
            kotlin.jvm.internal.o.f(interaction_label_list, "getInteraction_label_list(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = interaction_label_list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int integer = ((p61) next).getInteger(1);
                c3 c3Var = c3.f96574e;
                if (integer == 1) {
                    arrayList.add(next);
                }
            }
            List listT0 = ph5.n0.T0(arrayList);
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            boolean zM1 = item.f355659d.m1();
            boolean zL1 = item.f355659d.l1();
            ArrayList arrayList2 = (ArrayList) listT0;
            if (arrayList2.isEmpty()) {
                if (zM1) {
                    p61 p61Var = new p61();
                    c3 c3Var2 = c3.f96574e;
                    p61Var.set(1, 1);
                    p61Var.set(0, "<_wc_custom_link_ color=\"Brand_100\" backgroundenabled=\"0\">" + context.getString(R.string.cpv) + "</_wc_custom_link_>");
                    arrayList2.add(p61Var);
                } else if (zL1) {
                    p61 p61Var2 = new p61();
                    c3 c3Var3 = c3.f96574e;
                    p61Var2.set(1, 1);
                    p61Var2.set(0, "<_wc_custom_link_ color=\"#C5984C\" backgroundenabled=\"0\">" + context.getString(R.string.cpt) + "</_wc_custom_link_>");
                    arrayList2.add(p61Var2);
                }
            }
            FinderInteractionLabelGroupView finderInteractionLabelGroupView = (FinderInteractionLabelGroupView) holder.n(R.id.tjx);
            if (finderInteractionLabelGroupView != null) {
                int i16 = listT0.isEmpty() ^ true ? 0 : 8;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(Integer.valueOf(i16));
                Collections.reverse(arrayList3);
                ie0.a.d(finderInteractionLabelGroupView, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert", "refreshInteractLabel", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                finderInteractionLabelGroupView.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(finderInteractionLabelGroupView, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert", "refreshInteractLabel", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (finderInteractionLabelGroupView.getVisibility() == 0) {
                    finderInteractionLabelGroupView.a(listT0);
                }
            }
            LinkedList<p61> interaction_label_list2 = item.f355659d.D0().getInteraction_label_list();
            kotlin.jvm.internal.o.f(interaction_label_list2, "getInteraction_label_list(...)");
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : interaction_label_list2) {
                int integer2 = ((p61) obj).getInteger(1);
                c3 c3Var4 = c3.f96574e;
                if (integer2 == 2) {
                    arrayList4.add(obj);
                }
            }
            FinderInteractionLabelGroupView finderInteractionLabelGroupView2 = (FinderInteractionLabelGroupView) holder.n(R.id.f40150sh2);
            if (finderInteractionLabelGroupView2 != null) {
                int i17 = arrayList4.isEmpty() ^ true ? 0 : 8;
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList5.add(Integer.valueOf(i17));
                Collections.reverse(arrayList5);
                ie0.a.d(finderInteractionLabelGroupView2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert", "refreshInteractLabel", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                finderInteractionLabelGroupView2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(finderInteractionLabelGroupView2, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert", "refreshInteractLabel", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (finderInteractionLabelGroupView2.getVisibility() == 0) {
                    finderInteractionLabelGroupView2.a(arrayList4);
                }
            }
            ImageView imageView = (ImageView) holder.n(R.id.ehq);
            Iterator it5 = listT0.iterator();
            while (it5.hasNext()) {
                if (((p61) it5.next()).getInteger(3) == 8) {
                    imageView.setVisibility(8);
                }
            }
            Iterator it6 = arrayList4.iterator();
            while (it6.hasNext()) {
                if (((p61) it6.next()).getInteger(3) == 8) {
                    imageView.setVisibility(8);
                }
            }
        }
    }

    public final void v(c75.s0 holder, sf2.y0 item) {
        String string;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.hgh);
        if (textView == null) {
            return;
        }
        r61 ip_region_info = item.f355659d.D0().getIp_region_info();
        if (ip_region_info == null || (string = ip_region_info.getString(0)) == null) {
            string = "";
        }
        if (!((Boolean) a20.f118939a.Q().p()).booleanValue() || x8.K0(string)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0156 A[PHI: r0
  0x0156: PHI (r0v127 com.tencent.mm.protocal.protobuf.FinderJumpInfo) = (r0v25 com.tencent.mm.protocal.protobuf.FinderJumpInfo), (r0v132 com.tencent.mm.protocal.protobuf.FinderJumpInfo) binds: [B:58:0x0144, B:49:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r17v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(c75.s0 r43, sf2.y0 r44, int r45) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2131
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u32.k0.w(c75.s0, sf2.y0, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(c75.s0 r22, sf2.y0 r23) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u32.k0.x(c75.s0, sf2.y0):void");
    }

    public final void y(c75.s0 holder, View commentContent) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(commentContent, "commentContent");
        sf2.y0 y0Var = (sf2.y0) holder.f20435i;
        ArrayList arrayList = y0Var != null ? y0Var.A : null;
        if (arrayList == null || arrayList.isEmpty()) {
            s65.a1.h(commentContent, null);
        } else {
            s65.a1.h(commentContent, new e0(holder));
        }
    }

    public final void z(String str, c75.s0 s0Var, View view, FinderJumpInfo finderJumpInfo, int i16, int i17, int i18, di5.l lVar) {
        Object next;
        WeImageView weImageView;
        String string;
        TextView textView;
        LinkedList<w26> style = finderJumpInfo.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((uc) ((w26) next).getCustom(33)) != null) {
                    break;
                }
            }
        }
        w26 w26Var = (w26) next;
        uc ucVar = w26Var != null ? (uc) w26Var.getCustom(33) : null;
        if (view != null && (textView = (TextView) view.findViewById(R.id.f40488c75)) != null) {
            String string2 = ucVar != null ? ucVar.getString(1) : null;
            textView.setText(string2 == null || string2.length() == 0 ? s0Var.f20431e.getResources().getString(i16) : ucVar != null ? ucVar.getString(1) : null);
        }
        if (view != null && (weImageView = (WeImageView) view.findViewById(R.id.f40487c74)) != null) {
            if (ucVar == null || (string = ucVar.getString(0)) == null) {
                string = "";
            }
            if (string.length() == 0) {
                weImageView.s(i17, i18);
            } else {
                weImageView.setIconColor(s0Var.f20431e.getResources().getColor(i18, null));
                oe2.p1 p1Var = oe2.p1.f319052a;
                gj0.c cVarB = p1Var.e().b(new z3(string, f40.f119622f), p1Var.h(oe2.o1.f319036r));
                f0 f0Var = new f0(weImageView, i17, i18);
                cVarB.getClass();
                cVarB.f247291j = f0Var;
                cVarB.f247290i = new g0(weImageView, i17, i18);
                cVarB.c(weImageView);
            }
        }
        if (view != null) {
            view.setOnClickListener(new h0(str, finderJumpInfo, lVar));
        }
    }
}
