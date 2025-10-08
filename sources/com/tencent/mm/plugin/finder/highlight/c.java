package com.tencent.mm.plugin.finder.highlight;

import ah0.v;
import android.content.Context;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.od;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import d05.u;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import ph5.n0;
import pp2.f5;
import wq4.fy3;
import wq4.q04;
import wq4.w26;
import y42.i0;

/* loaded from: classes2.dex */
public abstract class c {
    public static final void a(s0 holder) {
        k0 k0Var;
        j0 j0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object tag = holder.itemView.getTag(R.id.szn);
        a aVar = tag instanceof a ? (a) tag : null;
        if (aVar != null && (k0Var = aVar.f105588c) != null && (j0Var = aVar.f105587b) != null) {
            j0Var.removeObserver(k0Var);
        }
        if (aVar != null) {
            aVar.f105587b = null;
        }
        if (aVar != null) {
            aVar.f105588c = null;
        }
        holder.itemView.setTag(R.id.szn, null);
    }

    public static final void b(Set set, a aVar, s0 s0Var, int i16) {
        Object next;
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
        if (finderFullSeekBarLayout == null || set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            for (FinderJumpInfo finderJumpInfo : ((y42.t) it.next()).f429708d) {
                if (finderJumpInfo.getBusiness_type() == 110) {
                    LinkedList<w26> style = finderJumpInfo.getStyle();
                    kotlin.jvm.internal.o.f(style, "getStyle(...)");
                    Iterator<T> it5 = style.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next = it5.next();
                            if (((w26) next).getInteger(2) == 41) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    w26 w26Var = (w26) next;
                    if (w26Var == null) {
                        finderFullSeekBarLayout.Q(null, 0);
                    } else if (!kotlin.jvm.internal.o.b(aVar.f105586a, (fy3) w26Var.getCustom(49))) {
                        aVar.f105586a = (fy3) w26Var.getCustom(49);
                        m2.e("Finder.FeedFullConvert", "update live_highlight_style", null);
                        fy3 fy3Var = (fy3) w26Var.getCustom(49);
                        finderFullSeekBarLayout.Q(fy3Var != null ? fy3Var.getList(0) : null, i16);
                    }
                }
            }
        }
    }

    public static final void c(od odVar, s0 holder, BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(odVar, "<this>");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = holder.f20431e;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity == null) {
            return;
        }
        u uVar = u.f207372a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int integer = ((jz) uVar.b(context).a(jz.class)).J3().getInteger(5);
        a(holder);
        Object tag = holder.itemView.getTag(R.id.szn);
        a aVar = tag instanceof a ? (a) tag : null;
        if (aVar == null) {
            aVar = new a();
            holder.itemView.setTag(R.id.szn, aVar);
        }
        q04 q04Var = (q04) n0.X(item.getFeedObject().getMediaList());
        int integer2 = q04Var != null ? q04Var.getInteger(3) : 0;
        if (integer2 <= 0) {
            FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
            if (finderFullSeekBarLayout == null) {
                return;
            }
            finderFullSeekBarLayout.Q(null, 0);
            return;
        }
        j0 j0VarI3 = ((i0) uVar.e(f5.class).a(i0.class)).I3(item.getItemId(), integer);
        b bVar = new b(aVar, holder, integer2);
        v.x(j0VarI3, mMActivity, bVar);
        aVar.f105587b = j0VarI3;
        aVar.f105588c = bVar;
        b((Set) j0VarI3.getValue(), aVar, holder, integer2);
    }
}
