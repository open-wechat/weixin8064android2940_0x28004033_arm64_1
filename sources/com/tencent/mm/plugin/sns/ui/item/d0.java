package com.tencent.mm.plugin.sns.ui.item;

import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.sns.ui.y5;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.gk;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import wq4.gd;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public class d0 extends BaseTimeLineItem {
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.MPVideoTimeLineItem");
        if (BaseTimeLineItem.s(baseViewHolder) != null) {
            BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.csp);
            ViewStub viewStub2 = (ViewStub) baseViewHolder.f159370i.findViewById(R.id.f41773ha2);
            if (!baseViewHolder.f159359c0 && viewStub2 != null) {
                baseViewHolder.f159361d0 = viewStub2.inflate();
                baseViewHolder.f159359c0 = true;
            }
        } else {
            baseViewHolder.f159361d0 = baseViewHolder.f159370i.findViewById(R.id.jdl);
            baseViewHolder.f159359c0 = true;
        }
        View view = baseViewHolder.f159361d0;
        baseViewHolder.f159394u = view;
        view.findViewById(R.id.nh7).setOnTouchListener(this.f159344h.L);
        baseViewHolder.f159396v = (TagImageView) baseViewHolder.f159394u.findViewById(R.id.h9t);
        baseViewHolder.f159398w = (ImageView) baseViewHolder.f159394u.findViewById(R.id.nh7);
        baseViewHolder.f159400x = (TextView) baseViewHolder.f159394u.findViewById(R.id.m4o);
        TextView textView = (TextView) baseViewHolder.f159394u.findViewById(R.id.odj);
        baseViewHolder.f159402y = textView;
        textView.setMaxLines(2);
        pw3.x0.A0(baseViewHolder.f159396v, this.f159342f);
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.MPVideoTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void q(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.MPVideoTimeLineItem");
        if (timeLineObject.ContentObj.f408756q != null) {
            baseViewHolder.f159396v.setPosition(i16);
            View view = baseViewHolder.f159394u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/MPVideoTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/item/MPVideoTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            q84 q84Var = new q84();
            String str = timeLineObject.ContentObj.f408756q.f399818h;
            q84Var.f408102g = str;
            q84Var.f408104i = str;
            q84Var.f408100e = 2;
            q84Var.f408106m = 1;
            s84 s84Var = new s84();
            q84Var.f408109p = s84Var;
            q84Var.f408103h = 1;
            gd gdVar = timeLineObject.ContentObj.f408756q;
            s84Var.f409681d = gdVar.f399820m;
            s84Var.f409682e = gdVar.f399821n;
            q84Var.f408099d = timeLineObject.Id;
            i1 i1VarNa = l4.Na();
            String snsId = vsVar.f160842a.getSnsId();
            TagImageView tagImageView = baseViewHolder.f159396v;
            int iHashCode = this.f159342f.hashCode();
            w6 w6VarD = w6.d();
            w6VarD.f183871b = timeLineObject.CreateTime;
            i1VarNa.b0(snsId, q84Var, tagImageView, iHashCode, w6VarD);
            baseViewHolder.f159398w.setPressed(false);
            ImageView imageView = baseViewHolder.f159398w;
            imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_outlined_video_call, -1));
            baseViewHolder.f159394u.setTag(new y5(timeLineObject, baseViewHolder.f159396v, vsVar.f160854h));
            baseViewHolder.f159400x.setVisibility(8);
            o55.r rVarK = ppVar.k();
            View view2 = baseViewHolder.f159394u;
            com.tencent.mm.plugin.sns.ui.listener.i iVar = ppVar.f160248f;
            rVarK.j(view2, iVar.E, iVar.f159803k);
            baseViewHolder.f159394u.setOnClickListener(ppVar.f160252j.f160491d);
            String str2 = timeLineObject.ContentObj.f408756q.f399817g;
            if (x8.K0(str2)) {
                baseViewHolder.f159402y.setVisibility(8);
            } else {
                baseViewHolder.f159402y.setVisibility(0);
                baseViewHolder.f159402y.setText(new SpannableString(str2), TextView.BufferType.SPANNABLE);
            }
        } else {
            View view3 = baseViewHolder.f159394u;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/item/MPVideoTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/item/MPVideoTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        h(vsVar, 1);
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.MPVideoTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.MPVideoTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.MPVideoTimeLineItem");
        return "MPVideoTimeLineItem";
    }
}
