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
import com.tencent.mm.plugin.sns.ui.i2;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.rw;
import com.tencent.mm.plugin.sns.ui.vk;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import wq4.q84;

/* loaded from: classes4.dex */
public class g0 extends BaseTimeLineItem {
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.MusicTimeLineItem");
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
        textView.setTextColor(this.f159342f.getResources().getColor(R.color.f36338a62));
        baseViewHolder.f159402y.setMaxLines(1);
        pw3.x0.A0(baseViewHolder.f159396v, this.f159342f);
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.MusicTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void q(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.MusicTimeLineItem");
        String str = vsVar.f160854h;
        if (timeLineObject.ContentObj.f408750h.isEmpty()) {
            View view = baseViewHolder.f159394u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/MusicTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/item/MusicTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            baseViewHolder.f159396v.setPosition(i16);
            View view2 = baseViewHolder.f159394u;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/item/MusicTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/item/MusicTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            q84 q84Var = (q84) timeLineObject.ContentObj.f408750h.get(0);
            i1 i1VarNa = l4.Na();
            TagImageView tagImageView = baseViewHolder.f159396v;
            int iHashCode = this.f159342f.hashCode();
            w6 w6VarD = w6.d();
            w6VarD.f183871b = timeLineObject.CreateTime;
            i1VarNa.e0(q84Var, tagImageView, R.raw.app_attach_file_icon_music, iHashCode, w6VarD);
            baseViewHolder.f159398w.setPressed(false);
            if (vk.b(timeLineObject)) {
                baseViewHolder.f159398w.setImageResource(R.drawable.as6);
            } else {
                baseViewHolder.f159398w.setImageResource(R.drawable.as8);
            }
            baseViewHolder.f159396v.setTag(new i2(timeLineObject, str));
            baseViewHolder.f159396v.setOnClickListener(ppVar.f160252j.f160506s);
            baseViewHolder.f159394u.setTag(new i2(timeLineObject, str, vsVar.f160842a.getTypeFlag()));
            o55.r rVarK = ppVar.k();
            View view3 = baseViewHolder.f159394u;
            com.tencent.mm.plugin.sns.ui.listener.i iVar = ppVar.f160248f;
            rVarK.j(view3, iVar.f159818z, iVar.f159803k);
            baseViewHolder.f159394u.setOnClickListener(rw.D);
            String str2 = q84Var.f408101f;
            if (x8.K0(str2)) {
                baseViewHolder.f159400x.setVisibility(4);
            } else {
                baseViewHolder.f159400x.setVisibility(0);
                baseViewHolder.f159400x.setText(str2);
            }
            String str3 = q84Var.f408108o;
            if (x8.K0(str3)) {
                baseViewHolder.f159402y.setVisibility(8);
            } else {
                baseViewHolder.f159402y.setVisibility(0);
                baseViewHolder.f159402y.setText(new SpannableString(str3), TextView.BufferType.SPANNABLE);
            }
            baseViewHolder.f159354a = this.f159342f.getString(R.string.jcb) + q84Var.f408108o + "," + q84Var.f408101f;
        }
        h(vsVar, 2);
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.MusicTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.MusicTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.MusicTimeLineItem");
        return "MusicTimeLineItem";
    }
}
