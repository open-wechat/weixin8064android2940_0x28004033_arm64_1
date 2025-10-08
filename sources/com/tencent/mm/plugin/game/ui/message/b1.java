package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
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
public class b1 extends m1 {

    /* renamed from: h */
    public int f133084h;

    /* renamed from: i */
    public final /* synthetic */ c1 f133085i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c1 c1Var, Context context, Cursor cursor, int i16) {
        super(context, cursor);
        this.f133085i = c1Var;
        this.f133084h = i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        c1 c1Var = this.f133085i;
        return new a1(c1Var, LayoutInflater.from(c1Var.U1).inflate(R.layout.bhe, viewGroup, false));
    }

    @Override // com.tencent.mm.plugin.game.ui.message.m1
    public void w(h3 h3Var, Cursor cursor) {
        Bitmap bitmap;
        Bitmap bitmap2;
        a1 a1Var = (a1) h3Var;
        com.tencent.mm.plugin.game.model.e1 e1Var = new com.tencent.mm.plugin.game.model.e1();
        e1Var.convertFrom(cursor);
        int position = cursor.getPosition();
        int i16 = position + 1;
        char c16 = i16 == getItemCount() ? (char) 3 : i16 == this.f133084h ? (char) 2 : (char) 1;
        a1Var.getClass();
        e1Var.y0();
        HashMap map = e1Var.Z1;
        com.tencent.mm.plugin.game.model.z0 z0Var = e1Var.D2;
        a1Var.f133070d.setTag(new h1(e1Var, (com.tencent.mm.plugin.game.model.r0) map.get(z0Var.f132107a), 4));
        String str = z0Var.f132110d;
        c1 c1Var = a1Var.f133080q;
        rj.j jVar = c1Var.X1;
        boolean zK = ((on0.f) jVar).k(str);
        ImageView imageView = a1Var.f133071e;
        if (!zK || (bitmap2 = (Bitmap) ((mn0.h) jVar).get(str)) == null || bitmap2.isRecycled()) {
            c1Var.f1(imageView, str, 0.083333336f);
        } else {
            imageView.setImageBitmap(bitmap2);
        }
        imageView.setTag(new h1(e1Var, (com.tencent.mm.plugin.game.model.r0) map.get(z0Var.f132112f), 2));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str2 = z0Var.f132111e;
        TextView textView = a1Var.f133072f;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        Context context = c1Var.U1;
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize));
        textView.setTag(new h1(e1Var, (com.tencent.mm.plugin.game.model.r0) map.get(z0Var.f132112f), 1));
        boolean zK0 = x8.K0(z0Var.f132115i);
        ImageView imageView2 = a1Var.f133073g;
        if (zK0) {
            imageView2.setVisibility(8);
        } else {
            imageView2.setVisibility(0);
            String str3 = z0Var.f132115i;
            rj.j jVar2 = c1Var.X1;
            if (!((on0.f) jVar2).k(str3) || (bitmap = (Bitmap) ((mn0.h) jVar2).get(str3)) == null || bitmap.isRecycled()) {
                c1Var.f1(imageView2, str3, 0.0f);
            } else {
                imageView2.setImageBitmap(bitmap);
            }
        }
        boolean zK02 = x8.K0(z0Var.f132116j);
        TextView textView2 = a1Var.f133074h;
        if (zK02) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str4 = z0Var.f132116j;
            float textSize2 = textView2.getTextSize();
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str4, textSize2));
        }
        boolean zK03 = x8.K0(z0Var.f132117k);
        TextView textView3 = a1Var.f133075i;
        if (zK03) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
            String str5 = z0Var.f132117k;
            float textSize3 = textView3.getTextSize();
            ((w90.e) xVar3).getClass();
            textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str5, textSize3));
        }
        a1Var.f133076m.setText(aw2.e.a(context, e1Var.field_createTime * 1000));
        if (c16 == 1) {
            View view = a1Var.f133077n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = a1Var.f133078o;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = a1Var.f133079p;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (c16 == 2) {
            View view4 = a1Var.f133077n;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = a1Var.f133078o;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = a1Var.f133079p;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (c16 == 3) {
            View view7 = a1Var.f133077n;
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = a1Var.f133078o;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = a1Var.f133079p;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/game/ui/message/NotifyMsgRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c1 c1Var2 = this.f133085i;
        if (((HashSet) c1Var2.f133092a2).contains(Integer.valueOf(position))) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("tab", "2");
        map2.put("isnew", position < this.f133084h ? "1" : "2");
        map2.put("fold", String.valueOf(e1Var.field_hasMergedCount));
        map2.put("ext_data", e1Var.N2);
        com.tencent.mm.game.report.l.d(c1Var2.getContext(), 13, 1300, i16, 1, 0, e1Var.field_appId, c1Var2.V1, e1Var.L2, e1Var.field_gameMsgId, e1Var.M2, com.tencent.mm.game.report.l.b(map2));
        ((HashSet) c1Var2.f133092a2).add(Integer.valueOf(position));
    }
}
