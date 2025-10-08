package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class r0 extends m1 {

    /* renamed from: h, reason: collision with root package name */
    public int f133176h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t0 f133177i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(t0 t0Var, Context context, Cursor cursor, int i16) {
        super(context, cursor);
        this.f133177i = t0Var;
        this.f133176h = i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        t0 t0Var = this.f133177i;
        return new s0(t0Var, LayoutInflater.from(t0Var.U1).inflate(R.layout.bgh, viewGroup, false));
    }

    @Override // com.tencent.mm.plugin.game.ui.message.m1
    public void w(h3 h3Var, Cursor cursor) {
        int i16;
        SpannableString spannableString;
        int i17;
        Bitmap bitmap;
        Bitmap bitmap2;
        s0 s0Var = (s0) h3Var;
        com.tencent.mm.plugin.game.model.e1 e1Var = new com.tencent.mm.plugin.game.model.e1();
        e1Var.convertFrom(cursor);
        int position = cursor.getPosition();
        int i18 = position + 1;
        char c16 = i18 == getItemCount() ? (char) 3 : i18 == this.f133176h ? (char) 2 : (char) 1;
        s0Var.getClass();
        e1Var.y0();
        HashMap map = e1Var.Z1;
        com.tencent.mm.plugin.game.model.z0 z0Var = e1Var.D2;
        s0Var.f133178d.setTag(new h1(e1Var, (com.tencent.mm.plugin.game.model.r0) map.get(z0Var.f132107a), 4));
        String str = z0Var.f132110d;
        t0 t0Var = s0Var.f133190s;
        rj.j jVar = t0Var.X1;
        boolean zK = ((on0.f) jVar).k(str);
        ImageView imageView = s0Var.f133179e;
        if (!zK || (bitmap2 = (Bitmap) ((mn0.h) jVar).get(str)) == null || bitmap2.isRecycled()) {
            t0Var.f1(imageView, str, 0.083333336f);
        } else {
            imageView.setImageBitmap(bitmap2);
        }
        imageView.setTag(new h1(e1Var, (com.tencent.mm.plugin.game.model.r0) map.get(z0Var.f132112f), 2));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str2 = z0Var.f132111e;
        TextView textView = s0Var.f133180f;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        Context context = t0Var.U1;
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize));
        textView.setTag(new h1(e1Var, (com.tencent.mm.plugin.game.model.r0) map.get(z0Var.f132112f), 1));
        int i19 = e1Var.field_hasMergedCount;
        TextView textView2 = s0Var.f133181g;
        if (i19 > 1) {
            textView2.setVisibility(0);
            textView2.setText(context.getString(R.string.fo8, Integer.valueOf(e1Var.field_hasMergedCount)));
        } else {
            textView2.setVisibility(8);
        }
        boolean zK0 = x8.K0(z0Var.f132122p);
        ImageView imageView2 = s0Var.f133183i;
        if (zK0) {
            i16 = 8;
            imageView2.setVisibility(8);
        } else {
            String str3 = z0Var.f132122p;
            rj.j jVar2 = t0Var.X1;
            if (!((on0.f) jVar2).k(str3) || (bitmap = (Bitmap) ((mn0.h) jVar2).get(str3)) == null || bitmap.isRecycled()) {
                t0Var.f1(imageView2, str3, 0.0f);
            } else {
                imageView2.setImageBitmap(bitmap);
            }
            imageView2.setVisibility(0);
            i16 = 8;
        }
        if (imageView2.getVisibility() == i16) {
            boolean zK02 = x8.K0(z0Var.f132123q);
            TextView textView3 = s0Var.f133182h;
            if (zK02) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                String str4 = z0Var.f132123q;
                float textSize2 = textView3.getTextSize();
                ((w90.e) xVar2).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str4, textSize2));
            }
        }
        String str5 = z0Var.f132120n;
        int iIndexOf = str5.indexOf("<em class=\"prefix\">");
        int iIndexOf2 = str5.indexOf("</em>") - 19;
        if (iIndexOf < iIndexOf2) {
            spannableString = new SpannableString(str5.replaceAll("<em class=\"prefix\">", "").replaceAll("</em>", ""));
            spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.BW_0_Alpha_0_3)), iIndexOf, iIndexOf2, 33);
        } else {
            spannableString = new SpannableString(str5);
        }
        x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
        TextView textView4 = s0Var.f133184m;
        float textSize3 = textView4.getTextSize();
        ((w90.e) xVar3).getClass();
        textView4.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, spannableString, textSize3));
        s0Var.f133185n.setText(aw2.e.a(context, e1Var.field_createTime * 1000));
        z0Var.f132124r = "";
        boolean zK03 = x8.K0("");
        TextView textView5 = s0Var.f133186o;
        if (zK03) {
            i17 = 8;
            textView5.setVisibility(8);
        } else {
            textView5.setVisibility(0);
            textView5.setText(z0Var.f132124r);
            i17 = 8;
        }
        if (c16 == 1) {
            View view = s0Var.f133187p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = s0Var.f133188q;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = s0Var.f133189r;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (c16 == 2) {
            View view4 = s0Var.f133187p;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = s0Var.f133188q;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = s0Var.f133189r;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (c16 == 3) {
            View view7 = s0Var.f133187p;
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList7.add(Integer.valueOf(i17));
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = s0Var.f133188q;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = s0Var.f133189r;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        t0 t0Var2 = this.f133177i;
        if (((HashSet) t0Var2.f133192a2).contains(Integer.valueOf(position))) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("tab", "1");
        map2.put("isnew", position >= this.f133176h ? "2" : "1");
        map2.put("fold", String.valueOf(e1Var.field_hasMergedCount));
        map2.put("ext_data", e1Var.N2);
        com.tencent.mm.game.report.l.d(t0Var2.getContext(), 13, 1300, i18, 1, 0, e1Var.field_appId, t0Var2.V1, e1Var.L2, e1Var.field_gameMsgId, e1Var.M2, com.tencent.mm.game.report.l.b(map2));
        ((HashSet) t0Var2.f133192a2).add(Integer.valueOf(position));
    }
}
