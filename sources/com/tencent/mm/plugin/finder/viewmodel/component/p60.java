package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wq4.al2;
import wq4.hp2;
import wq4.w92;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class p60 extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p60(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3(c75.s0 s0Var) {
        sh shVarF3;
        View viewFindViewById;
        View view;
        View view2;
        if (!((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.U().p()).booleanValue()) {
            if (s0Var != null && (view = s0Var.itemView) != null) {
                viewFindViewById = view.findViewById(R.id.t58);
            }
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                View view3 = viewFindViewById;
                ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "detachSubtitleContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "detachSubtitleContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            di diVar = (di) d05.z.f207384a.a(activity).e(di.class);
            if (diVar == null || (shVarF3 = diVar.F3()) == null || (viewFindViewById = shVarF3.findViewById(R.id.t58)) == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "detachSubtitleContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "detachSubtitleContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById2 = (s0Var == null || (view2 = s0Var.itemView) == null) ? null : view2.findViewById(R.id.t58);
        if (viewFindViewById2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            View view4 = viewFindViewById2;
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "detachSubtitleContainer2", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "detachSubtitleContainer2", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        di diVar2 = (di) d05.z.f207384a.a(activity2).e(di.class);
        if (diVar2 != null) {
            sh shVarF32 = !diVar2.f126107d ? null : diVar2.F3();
            viewFindViewById = shVarF32 != null ? shVarF32.findViewById(R.id.t58) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            View view5 = viewFindViewById;
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC", "hideSubtitleContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC", "hideSubtitleContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void C3(BaseFinderFeed baseFinderFeed) throws Resources.NotFoundException {
        sh shVarF3;
        View viewFindViewById;
        if (baseFinderFeed == null || !baseFinderFeed.getFeedObject().canShowSubtitle()) {
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        di diVar = (di) d05.z.f207384a.a(activity).e(di.class);
        if (diVar == null || (shVarF3 = diVar.F3()) == null || (viewFindViewById = shVarF3.findViewById(R.id.t58)) == null) {
            return;
        }
        View viewFindViewById2 = shVarF3.findViewById(R.id.tgp);
        View viewFindViewById3 = shVarF3.findViewById(R.id.tgo);
        int dimensionPixelSize = viewFindViewById.getContext().getResources().getDimensionPixelSize(R.dimen.f36511cs);
        if (viewFindViewById2 != null && viewFindViewById2.isShown()) {
            dimensionPixelSize += viewFindViewById2.getHeight();
        }
        if (viewFindViewById3 != null && viewFindViewById3.isShown()) {
            dimensionPixelSize += viewFindViewById3.getHeight();
        }
        if (dimensionPixelSize > 0) {
            viewFindViewById.getLayoutParams();
            com.tencent.mm.ui.wj.d(viewFindViewById, dimensionPixelSize);
        } else {
            viewFindViewById.getLayoutParams();
            com.tencent.mm.ui.wj.d(viewFindViewById, viewFindViewById.getContext().getResources().getDimensionPixelSize(R.dimen.f36511cs));
        }
        viewFindViewById.requestLayout();
    }

    public final void D3(c75.s0 s0Var, boolean z16) {
        sh shVarF3;
        View viewFindViewById;
        View viewFindViewById2;
        sh shVarF32;
        if (s0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSubtitleSettingUIC", "setSubtitleStatusVisible holder is null", null);
            return;
        }
        int i16 = z16 ? R.raw.caption_lock_regular : R.raw.caption_regular;
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
        View subtitleBtn = finderFullSeekBarLayout != null ? finderFullSeekBarLayout.getSubtitleBtn() : null;
        WeImageView weImageView = subtitleBtn instanceof WeImageView ? (WeImageView) subtitleBtn : null;
        if (weImageView != null) {
            weImageView.setImageResource(i16);
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        di diVar = (di) d05.z.f207384a.a(activity).e(di.class);
        KeyEvent.Callback subtitleBtnLayout = (diVar == null || (shVarF32 = diVar.F3()) == null) ? null : shVarF32.getSubtitleBtnLayout();
        WeImageView weImageView2 = subtitleBtnLayout instanceof WeImageView ? (WeImageView) subtitleBtnLayout : null;
        if (weImageView2 != null) {
            weImageView2.setImageResource(i16);
        }
        View view = s0Var.itemView;
        if (view != null && (viewFindViewById2 = view.findViewById(R.id.t58)) != null) {
            int i17 = z16 ? 8 : 0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "setSubtitleStatusVisible", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "setSubtitleStatusVisible", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        di diVar2 = (di) d05.z.f207384a.a(activity2).e(di.class);
        if (diVar2 == null || (shVarF3 = diVar2.F3()) == null || (viewFindViewById = shVarF3.findViewById(R.id.t58)) == null) {
            return;
        }
        int i18 = z16 ? 8 : 0;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i18));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "setSubtitleStatusVisible", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "setSubtitleStatusVisible", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void E3(Context context, BaseFinderFeed baseFinderFeed, String str, int i16, String str2) {
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[9];
        String string = al2VarJ3.getString(2);
        if (string == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", string);
        String string2 = al2VarJ3.getString(1);
        lVarArr[1] = new oh5.l("finder_context_id", string2 != null ? string2 : "");
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5)));
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
        lVarArr[4] = new oh5.l("session_buffer", baseFinderFeed.c0());
        lVarArr[5] = new oh5.l("subtitle_option_cnt", Integer.valueOf(i16));
        d05.z zVar2 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        s60 s60Var = (s60) zVar2.a((AppCompatActivity) context).e(s60.class);
        lVarArr[6] = new oh5.l("current_language", s60Var != null ? s60Var.C3(baseFinderFeed.getItemId()) : null);
        lVarArr[7] = new oh5.l("my_finder_username", baseFinderFeed.getFeedObject().getUserName());
        lVarArr[8] = new oh5.l("subtitle_language_opt", str2);
        ((kq1.a) vVar).gc("finder_subtitle_option_page", str, ph5.c1.j(lVarArr), 1, false);
    }

    public final void F3(View view, BaseFinderFeed baseFinderFeed) {
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        ((kq1.a) vVar).Wc(view);
        kq1.a aVar = (kq1.a) vVar;
        aVar.pe(view, "finder_subtitle_switch");
        aVar.ae(view, 40, 25496);
        aVar.xd(view, 40, 1, false);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        aVar.da(view, new l60(((jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3(), baseFinderFeed, this));
    }

    public final void G3(c75.s0 s0Var) {
        char c16;
        boolean z16;
        r60 r60Var;
        BaseFinderFeed baseFinderFeed = s0Var != null ? (BaseFinderFeed) s0Var.f20435i : null;
        if (!(baseFinderFeed instanceof BaseFinderFeed)) {
            baseFinderFeed = null;
        }
        if (s0Var == null || baseFinderFeed == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSubtitleSettingUIC", "subtitleSettingClick holder or item is null", null);
            return;
        }
        long itemId = baseFinderFeed.getItemId();
        ArrayList arrayList = new ArrayList();
        com.tencent.mm.plugin.finder.view.ij ijVar = new com.tencent.mm.plugin.finder.view.ij(getContext(), itemId);
        boolean zC0 = baseFinderFeed.C0();
        com.tencent.mm.plugin.finder.view.gj gjVar = ijVar.f124363d;
        if (zC0) {
            String string = getContext().getString(R.string.nsv);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            FinderItem feedObject = baseFinderFeed.getFeedObject();
            arrayList.add(new com.tencent.mm.plugin.finder.view.iq("self_open_subtitle", string, feedObject != null && feedObject.canShowSubtitle(), null, 8, null));
            String string2 = getContext().getString(R.string.nst);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            FinderItem feedObject2 = baseFinderFeed.getFeedObject();
            arrayList.add(new com.tencent.mm.plugin.finder.view.iq("self_close_subtitle", string2, (feedObject2 == null || feedObject2.canShowSubtitle()) ? false : true, null, 8, null));
            gjVar.getClass();
            gjVar.f124255e = arrayList;
            gjVar.f124256f = new m60(s0Var, this, arrayList);
        } else {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            s60 s60Var = (s60) d05.z.f207384a.a(activity).e(s60.class);
            if (s60Var == null) {
                return;
            }
            r60 r60Var2 = (r60) s60Var.f127734d.get(Long.valueOf(itemId));
            List<hp2> list = r60Var2 != null ? r60Var2.f127635l : null;
            if (list == null) {
                return;
            }
            for (hp2 hp2Var : list) {
                String str = "lang_" + hp2Var.getString(1);
                String string3 = hp2Var.getString(1);
                if (string3 == null) {
                    string3 = "";
                }
                arrayList.add(new com.tencent.mm.plugin.finder.view.iq(str, string3, false, ph5.c0.k(hp2Var), 4, null));
            }
            if (arrayList.size() == 2) {
                StringBuilder sb6 = new StringBuilder("lang_");
                hp2 hp2Var2 = (hp2) ph5.n0.Y(list, 0);
                sb6.append(hp2Var2 != null ? hp2Var2.getString(1) : null);
                sb6.append('_');
                hp2 hp2Var3 = (hp2) ph5.n0.Y(list, 1);
                sb6.append(hp2Var3 != null ? hp2Var3.getString(1) : null);
                String string4 = sb6.toString();
                StringBuilder sb7 = new StringBuilder();
                hp2 hp2Var4 = (hp2) ph5.n0.Y(list, 0);
                sb7.append(hp2Var4 != null ? hp2Var4.getString(1) : null);
                sb7.append('+');
                hp2 hp2Var5 = (hp2) ph5.n0.Y(list, 1);
                sb7.append(hp2Var5 != null ? hp2Var5.getString(1) : null);
                String string5 = sb7.toString();
                c16 = '_';
                com.tencent.mm.plugin.finder.view.iq iqVar = new com.tencent.mm.plugin.finder.view.iq(string4, string5, false, list, 4, null);
                z16 = false;
                arrayList.add(0, iqVar);
            } else {
                c16 = '_';
                z16 = false;
            }
            String string6 = getContext().getString(R.string.nsr);
            kotlin.jvm.internal.o.f(string6, "getString(...)");
            arrayList.add(new com.tencent.mm.plugin.finder.view.iq("close_subtitle", string6, false, null, 4, null));
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            s60 s60Var2 = (s60) d05.z.f207384a.a(activity2).e(s60.class);
            List list2 = (s60Var2 == null || (r60Var = (r60) s60Var2.f127734d.get(Long.valueOf(itemId))) == null) ? null : r60Var.f127634k;
            String str2 = "lang";
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    str2 = str2 + c16 + ((hp2) it.next()).getString(1);
                }
            }
            if ((list2 == null || list2.isEmpty()) ? true : z16) {
                str2 = "close_subtitle";
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                if (kotlin.jvm.internal.o.b(((com.tencent.mm.plugin.finder.view.iq) next).f124408a, str2)) {
                    arrayList2.add(next);
                }
            }
            com.tencent.mm.plugin.finder.view.iq iqVar2 = (com.tencent.mm.plugin.finder.view.iq) ph5.n0.X(arrayList2);
            if (iqVar2 != null) {
                iqVar2.f124410c = true;
            }
            gjVar.getClass();
            gjVar.f124255e = arrayList;
            gjVar.f124256f = new n60(this, baseFinderFeed, arrayList, itemId);
        }
        ((com.tencent.mm.ui.widget.dialog.x3) ((oh5.n) ijVar.f124361b).getValue()).show();
        E3(getContext(), baseFinderFeed, "view_exp", arrayList.size(), null);
    }

    public final void I3(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, boolean z16) {
        if (s0Var == null || baseFinderFeed == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSubtitleSettingUIC", "switchSubtitleStatusBySelf holder or item is null", null);
            return;
        }
        if (!baseFinderFeed.C0()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSubtitleSettingUIC", "switchSubtitleStatusBySelf error, " + baseFinderFeed.getItemId() + " is not self feed ", null);
            return;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        k32.z zVar = k32.z.f286074e;
        long itemId = baseFinderFeed.getItemId();
        String objectNonceId = baseFinderFeed.getFeedObject().getObjectNonceId();
        o60 o60Var = new o60(z16, this, s0Var, baseFinderFeed);
        zVar.getClass();
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        w92 w92Var = new w92();
        w92Var.set(0, Long.valueOf(itemId));
        w92Var.set(1, 9);
        w92Var.set(2, Integer.valueOf(z16 ? 1 : 0));
        w92Var.set(3, objectNonceId);
        k32.u0.r(zVar, w92Var, o60Var, false, false, null, null, 60, null);
        J3(s0Var, baseFinderFeed, z16);
        tw4.u7.h(getContext(), getContext().getResources().getString(z16 ? R.string.nsu : R.string.nsw));
    }

    public final void J3(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, boolean z16) {
        FinderObject feedObject;
        zd2 object_extend;
        zd2 object_extend2 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend2 != null) {
            if (z16) {
                object_extend2.set(30, Long.valueOf(object_extend2.getLong(30) | 16384));
            } else {
                object_extend2.set(30, Long.valueOf(object_extend2.getLong(30) & (-16385)));
            }
        }
        ap.i iVar = (ap.i) bv4.n0.c(ap.i.class);
        long itemId = baseFinderFeed.getItemId();
        iVar.getClass();
        FinderItem finderItemH = cl2.k.f24702a.h(itemId);
        if (finderItemH != null && (feedObject = finderItemH.getFeedObject()) != null && (object_extend = feedObject.getObject_extend()) != null) {
            if (z16) {
                object_extend.set(30, Long.valueOf(object_extend.getLong(30) | 16384));
            } else {
                object_extend.set(30, Long.valueOf((-16385) & object_extend.getLong(30)));
            }
        }
        D3(s0Var, z16);
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        long itemId2 = baseFinderFeed.getItemId();
        dl.ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213389a = itemId2;
        kaVar.f213390b = 36;
        feedUpdateEvent.e();
    }
}
