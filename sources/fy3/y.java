package fy3;

import android.app.Activity;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.z1;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import oe2.o1;
import ph5.p0;
import pp2.f5;
import r53.i3;
import rg0.j1;
import wq4.k94;
import wq4.l94;
import wq4.m52;
import wq4.q84;
import wq4.s84;
import wq4.sm2;
import wq4.um2;

/* loaded from: classes4.dex */
public final class y extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f234235d;

    /* renamed from: e, reason: collision with root package name */
    public List f234236e;

    /* renamed from: f, reason: collision with root package name */
    public final w6 f234237f;

    public y(Activity context, String userName, boolean z16) {
        w6 w6Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f234235d = context;
        this.f234236e = p0.f327427d;
        this.f234237f = w6.a();
        if (z16) {
            w6Var = w6.a();
        } else {
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(userName, true);
            w6Var = (d3VarN == null || !d3VarN.u2()) ? new w6("album_stranger") : new w6("album_friend");
        }
        this.f234237f = w6Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
        int size = this.f234236e.size();
        SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) throws Resources.NotFoundException {
        String str;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
        kotlin.jvm.internal.o.g(holder, "holder");
        SnsInfo snsInfo = (SnsInfo) this.f234236e.get(i16);
        m2.j("MicroMsg.SnsStarSlotAdapter", "onBindViewHolder >> position: " + i16 + ", feedId: " + snsInfo.getSnsId(), null);
        holder.itemView.setOnClickListener(new x(this));
        if (snsInfo.getTimeLine().ContentObj != null) {
            LinkedList MediaObjList = snsInfo.getTimeLine().ContentObj.f408750h;
            kotlin.jvm.internal.o.f(MediaObjList, "MediaObjList");
            w6 w6Var = new w6(this.f234237f.f183870a);
            w6Var.f183871b = snsInfo.field_createTime;
            j0 j0Var = (j0) holder;
            SnsMethodCalculate.markStartTimeMs("initViewHolder", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
            j0Var.j().setVisibility(8);
            SnsMethodCalculate.markStartTimeMs("getStarItemFl", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
            SnsMethodCalculate.markEndTimeMs("getStarItemFl", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
            View view = j0Var.f234186g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsStarSlotAdapter", "initViewHolder", "(Lcom/tencent/mm/plugin/sns/ui/adapter/StarSlotItemViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/adapter/SnsStarSlotAdapter", "initViewHolder", "(Lcom/tencent/mm/plugin/sns/ui/adapter/StarSlotItemViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            j0Var.i().setVisibility(8);
            j0Var.k().setVisibility(8);
            SnsMethodCalculate.markStartTimeMs("getRightBottomCorner", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
            SnsMethodCalculate.markEndTimeMs("getRightBottomCorner", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
            View view2 = j0Var.f234188i;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsStarSlotAdapter", "initViewHolder", "(Lcom/tencent/mm/plugin/sns/ui/adapter/StarSlotItemViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/adapter/SnsStarSlotAdapter", "initViewHolder", "(Lcom/tencent/mm/plugin/sns/ui/adapter/StarSlotItemViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markEndTimeMs("initViewHolder", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
            int i17 = snsInfo.getTimeLine().ContentObj.f408747e;
            b32.l lVar = b32.l.f11570a;
            Activity activity = this.f234235d;
            if (i17 == 28 || snsInfo.getTimeLine().ContentObj.f408747e == 59) {
                um2 finderShareObject = snsInfo.getTimeLine().ContentObj.f408754o;
                kotlin.jvm.internal.o.f(finderShareObject, "finderShareObject");
                if (finderShareObject.getInteger(5) == 1) {
                    j0Var.i().setVisibility(0);
                    x90.x xVar = (x90.x) n0.c(x90.x.class);
                    String str2 = finderShareObject.getString(4) + "";
                    float textSize = j0Var.i().getTextSize();
                    ((w90.e) xVar).getClass();
                    SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(activity, str2, textSize);
                    kotlin.jvm.internal.o.f(spannableStringJ, "spanForSmiley(...)");
                    j0Var.i().setText(spannableStringJ);
                    j0Var.j().setVisibility(8);
                } else if (!x8.L0(finderShareObject.getList(7))) {
                    ((f5) n0.c(f5.class)).getClass();
                    lVar.d(((sm2) finderShareObject.getList(7).get(0)).getString(2), j0Var.j(), o1.C);
                    j0Var.j().setVisibility(0);
                    if (finderShareObject.getInteger(5) == 4 || finderShareObject.getInteger(5) == 2) {
                        j0Var.k().setVisibility(0);
                    }
                }
            } else if (snsInfo.getTimeLine().ContentObj.f408747e == 36) {
                l94 megaVideoShareObject = snsInfo.getTimeLine().ContentObj.f408759t;
                kotlin.jvm.internal.o.f(megaVideoShareObject, "megaVideoShareObject");
                if (!x8.L0(megaVideoShareObject.getList(6))) {
                    if (x8.K0(((k94) megaVideoShareObject.getList(6).get(0)).getString(4))) {
                        ((f5) n0.c(f5.class)).getClass();
                        lVar.d(((k94) megaVideoShareObject.getList(6).get(0)).getString(1), j0Var.j(), o1.C);
                    } else {
                        ((f5) n0.c(f5.class)).getClass();
                        lVar.d(((k94) megaVideoShareObject.getList(6).get(0)).getString(4), j0Var.j(), o1.C);
                    }
                    j0Var.j().setVisibility(0);
                    j0Var.k().setVisibility(0);
                }
            } else if (snsInfo.getTimeLine().ContentObj.f408747e == 29 || snsInfo.getTimeLine().ContentObj.f408747e == 37) {
                if (snsInfo.getTimeLine().ContentObj.f408755p != null) {
                    q84 q84Var = new q84();
                    q84Var.f408102g = snsInfo.getTimeLine().ContentObj.f408755p.getString(2);
                    q84Var.f408104i = snsInfo.getTimeLine().ContentObj.f408755p.getString(2);
                    q84Var.f408100e = 2;
                    q84Var.f408106m = 1;
                    s84 s84Var = new s84();
                    q84Var.f408109p = s84Var;
                    q84Var.f408103h = 1;
                    s84Var.f409681d = 0.0f;
                    s84Var.f409682e = 0.0f;
                    q84Var.f408099d = snsInfo.getSnsId();
                    l4.Na().f0(q84Var, j0Var.j(), activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
                    j0Var.j().setVisibility(0);
                }
            } else if (snsInfo.getTimeLine().ContentObj.f408747e == 38) {
                if (snsInfo.getTimeLine().ContentObj.f408757r != null) {
                    q84 q84Var2 = new q84();
                    Object obj = snsInfo.getTimeLine().ContentObj.f408757r.getList(3).get(0);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    Object obj2 = snsInfo.getTimeLine().ContentObj.f408757r.getList(4).get(0);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    String strConcat = ((String) obj).concat((String) obj2);
                    q84Var2.f408102g = strConcat;
                    q84Var2.f408104i = strConcat;
                    q84Var2.f408100e = 2;
                    q84Var2.f408106m = 1;
                    s84 s84Var2 = new s84();
                    q84Var2.f408109p = s84Var2;
                    q84Var2.f408103h = 1;
                    s84Var2.f409681d = 0.0f;
                    s84Var2.f409682e = 0.0f;
                    q84Var2.f408099d = snsInfo.getSnsId();
                    l4.Na().f0(q84Var2, j0Var.j(), activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
                    j0Var.j().setVisibility(0);
                }
            } else if (snsInfo.getTimeLine().ContentObj.f408747e == 53) {
                m52 m52Var = snsInfo.getTimeLine().ContentObj.f408765z;
                if (m52Var == null || x8.K0(m52Var.getString(2))) {
                    l4.Na().T(j0Var.j(), -1, R.raw.app_attach_file_icon_webpage, activity.hashCode());
                } else {
                    q84 q84Var3 = new q84();
                    String string = m52Var.getString(2);
                    q84Var3.f408102g = string;
                    q84Var3.f408104i = string;
                    q84Var3.f408100e = 2;
                    q84Var3.f408106m = 1;
                    s84 s84Var3 = new s84();
                    q84Var3.f408109p = s84Var3;
                    q84Var3.f408103h = 1;
                    s84Var3.f409681d = 0.0f;
                    s84Var3.f409682e = 0.0f;
                    q84Var3.f408099d = snsInfo.getSnsId();
                    l4.Na().f0(q84Var3, j0Var.j(), activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
                }
                j0Var.j().setVisibility(0);
            } else if (snsInfo.getTimeLine().ContentObj.f408747e == 33) {
                if (snsInfo.getTimeLine().ContentObj.f408756q != null) {
                    q84 q84Var4 = new q84();
                    q84Var4.f408102g = snsInfo.getTimeLine().ContentObj.f408756q.f399818h;
                    q84Var4.f408104i = snsInfo.getTimeLine().ContentObj.f408756q.f399818h;
                    q84Var4.f408100e = 2;
                    q84Var4.f408106m = 1;
                    s84 s84Var4 = new s84();
                    q84Var4.f408109p = s84Var4;
                    q84Var4.f408103h = 1;
                    s84Var4.f409681d = 0.0f;
                    s84Var4.f409682e = 0.0f;
                    q84Var4.f408099d = snsInfo.getSnsId();
                    l4.Na().f0(q84Var4, j0Var.j(), activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
                    j0Var.j().setVisibility(0);
                }
            } else if (snsInfo.getTimeLine().ContentObj.f408747e == 34 || snsInfo.getTimeLine().ContentObj.f408747e == 45 || snsInfo.getTimeLine().ContentObj.f408747e == 43) {
                if (snsInfo.getTimeLine().ContentObj.f408758s != null) {
                    q84 q84Var5 = new q84();
                    q84Var5.f408102g = snsInfo.getTimeLine().ContentObj.f408758s.getString(5);
                    q84Var5.f408104i = snsInfo.getTimeLine().ContentObj.f408758s.getString(5);
                    q84Var5.f408100e = 2;
                    q84Var5.f408106m = 1;
                    s84 s84Var5 = new s84();
                    q84Var5.f408109p = s84Var5;
                    q84Var5.f408103h = 1;
                    s84Var5.f409681d = snsInfo.getTimeLine().ContentObj.f408758s.getFloat(6);
                    q84Var5.f408109p.f409682e = snsInfo.getTimeLine().ContentObj.f408758s.getFloat(7);
                    q84Var5.f408099d = snsInfo.getSnsId();
                    ((f5) n0.c(f5.class)).getClass();
                    lVar.d(snsInfo.getTimeLine().ContentObj.f408758s.getString(5), j0Var.j(), o1.C);
                }
                j0Var.j().setVisibility(0);
            } else if (snsInfo.getTimeLine().ContentObj.f408747e == 39) {
                int i18 = snsInfo.getTimeLine().ContentObj.f408760u;
                if (i18 != 3) {
                    if (i18 == 100000000 && snsInfo.getTimeLine().ContentObj.f408755p != null) {
                        q84 q84Var6 = new q84();
                        q84Var6.f408102g = snsInfo.getTimeLine().ContentObj.f408755p.getString(2);
                        q84Var6.f408104i = snsInfo.getTimeLine().ContentObj.f408755p.getString(2);
                        q84Var6.f408100e = 2;
                        q84Var6.f408106m = 1;
                        s84 s84Var6 = new s84();
                        q84Var6.f408109p = s84Var6;
                        q84Var6.f408103h = 1;
                        s84Var6.f409681d = 0.0f;
                        s84Var6.f409682e = 0.0f;
                        q84Var6.f408099d = snsInfo.getSnsId();
                        l4.Na().f0(q84Var6, j0Var.j(), activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
                        j0Var.j().setVisibility(0);
                    }
                } else if (snsInfo.getTimeLine().ContentObj.f408761v != null) {
                    if (x8.K0(snsInfo.getTimeLine().ContentObj.f408761v.getString(2))) {
                        l4.Na().T(j0Var.j(), -1, R.raw.icon_filled_activity, activity.hashCode());
                    } else {
                        q84 q84Var7 = new q84();
                        q84Var7.f408102g = snsInfo.getTimeLine().ContentObj.f408761v.getString(2);
                        q84Var7.f408104i = snsInfo.getTimeLine().ContentObj.f408761v.getString(2);
                        q84Var7.f408100e = 2;
                        q84Var7.f408106m = 1;
                        s84 s84Var7 = new s84();
                        q84Var7.f408109p = s84Var7;
                        q84Var7.f408103h = 1;
                        s84Var7.f409681d = 0.0f;
                        s84Var7.f409682e = 0.0f;
                        q84Var7.f408099d = snsInfo.getSnsId();
                        l4.Na().f0(q84Var7, j0Var.j(), activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
                    }
                    j0Var.j().setVisibility(0);
                }
            } else if (snsInfo.getTimeLine().ContentObj.f408747e == 46 || snsInfo.getTimeLine().ContentObj.f408747e == 51) {
                if (snsInfo.getTimeLine().ContentObj.f408764y != null) {
                    if (!x8.K0(snsInfo.getTimeLine().ContentObj.f408764y.getString(2))) {
                        q84 q84Var8 = new q84();
                        q84Var8.f408102g = snsInfo.getTimeLine().ContentObj.f408764y.getString(2);
                        q84Var8.f408104i = snsInfo.getTimeLine().ContentObj.f408764y.getString(2);
                        q84Var8.f408100e = 2;
                        q84Var8.f408106m = 1;
                        s84 s84Var8 = new s84();
                        q84Var8.f408109p = s84Var8;
                        q84Var8.f408103h = 1;
                        s84Var8.f409681d = 0.0f;
                        s84Var8.f409682e = 0.0f;
                        q84Var8.f408099d = snsInfo.getSnsId();
                        l4.Na().f0(q84Var8, j0Var.j(), activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
                    }
                    j0Var.j().setVisibility(0);
                } else {
                    l4.Na().T(j0Var.j(), -1, R.drawable.aqs, hashCode());
                }
            } else if (snsInfo.getTimeLine().ContentObj.f408747e == 52) {
                if (snsInfo.getTimeLine().ContentObj.C != null) {
                    if (!x8.K0(snsInfo.getTimeLine().ContentObj.C.getString(2))) {
                        q84 q84Var9 = new q84();
                        q84Var9.f408102g = snsInfo.getTimeLine().ContentObj.C.getString(2);
                        q84Var9.f408104i = snsInfo.getTimeLine().ContentObj.C.getString(2);
                        q84Var9.f408100e = 2;
                        q84Var9.f408106m = 1;
                        s84 s84Var9 = new s84();
                        q84Var9.f408109p = s84Var9;
                        q84Var9.f408103h = 1;
                        s84Var9.f409681d = 0.0f;
                        s84Var9.f409682e = 0.0f;
                        q84Var9.f408099d = snsInfo.getSnsId();
                        l4.Na().f0(q84Var9, j0Var.j(), activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
                    }
                    j0Var.j().setVisibility(0);
                } else {
                    l4.Na().T(j0Var.j(), -1, R.drawable.aqs, hashCode());
                }
            } else if (snsInfo.getTimeLine().ContentObj.f408747e == 44) {
                if (snsInfo.getTimeLine().ContentObj.f408763x != null) {
                    if (x8.K0(snsInfo.getTimeLine().ContentObj.f408763x.getString(5))) {
                        l4.Na().T(j0Var.j(), -1, R.raw.icons_outlined_location, activity.hashCode());
                    } else {
                        q84 q84Var10 = new q84();
                        q84Var10.f408102g = snsInfo.getTimeLine().ContentObj.f408763x.getString(5);
                        q84Var10.f408104i = snsInfo.getTimeLine().ContentObj.f408763x.getString(5);
                        q84Var10.f408100e = 2;
                        q84Var10.f408106m = 1;
                        s84 s84Var10 = new s84();
                        q84Var10.f408109p = s84Var10;
                        q84Var10.f408103h = 1;
                        s84Var10.f409681d = 0.0f;
                        s84Var10.f409682e = 0.0f;
                        q84Var10.f408099d = snsInfo.getSnsId();
                        l4.Na().f0(q84Var10, j0Var.j(), activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
                    }
                    j0Var.j().setVisibility(0);
                }
            } else if (snsInfo.getTimeLine().ContentObj.f408747e == 55 || snsInfo.getTimeLine().ContentObj.f408747e == 56) {
                if (snsInfo.getTimeLine().ContentObj.E != null) {
                    if (x8.K0(snsInfo.getTimeLine().ContentObj.E.getString(3))) {
                        l4.Na().T(j0Var.j(), -1, R.raw.app_attach_file_icon_webpage, activity.hashCode());
                    } else {
                        ((f5) n0.c(f5.class)).getClass();
                        lVar.d(snsInfo.getTimeLine().ContentObj.E.getString(3), j0Var.j(), o1.C);
                        j0Var.j().setVisibility(0);
                    }
                }
            } else if (snsInfo.getTypeFlag() == 2) {
                j0Var.i().setVisibility(0);
                x90.x xVar2 = (x90.x) n0.c(x90.x.class);
                String str3 = snsInfo.getTimeLine().ContentDesc + "";
                float textSize2 = j0Var.i().getTextSize();
                ((w90.e) xVar2).getClass();
                SpannableString spannableStringJ2 = com.tencent.mm.pluginsdk.ui.span.a0.j(activity, str3, textSize2);
                kotlin.jvm.internal.o.f(spannableStringJ2, "spanForSmiley(...)");
                j0Var.i().setText(spannableStringJ2);
            } else if (snsInfo.getTypeFlag() == 26) {
                SnsMethodCalculate.markStartTimeMs("getStarItemFlIv", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
                SnsMethodCalculate.markEndTimeMs("getStarItemFlIv", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
                j0Var.f234187h.setImageResource(R.raw.icons_filled_note);
                SnsMethodCalculate.markStartTimeMs("getStarItemFl", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
                SnsMethodCalculate.markEndTimeMs("getStarItemFl", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
                View view3 = j0Var.f234186g;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsStarSlotAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/adapter/SnsStarSlotAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                if (!MediaObjList.isEmpty()) {
                    c04.c cVar = c04.c.f18975a;
                    TimeLineObject timeLine = snsInfo.getTimeLine();
                    kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
                    l4.Na().i0(snsInfo.getSnsId(), cVar.d(timeLine), j0Var.j(), activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
                    if (snsInfo.field_type == 15) {
                        j0Var.k().setVisibility(0);
                    }
                }
                j0Var.j().setVisibility(0);
            }
            str = "onBindViewHolder";
        } else {
            str = "onBindViewHolder";
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bmh, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        j0 j0Var = new j0(viewInflate);
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
        return j0Var;
    }

    public final void v(List infoList) {
        SnsMethodCalculate.markStartTimeMs("setStarSlotDataList", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
        kotlin.jvm.internal.o.g(infoList, "infoList");
        this.f234236e = infoList;
        notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("setStarSlotDataList", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
    }
}
