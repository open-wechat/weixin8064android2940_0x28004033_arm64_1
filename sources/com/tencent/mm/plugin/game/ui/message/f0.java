package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class f0 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public int f133100d;

    /* renamed from: e, reason: collision with root package name */
    public final List f133101e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InteractiveMsgMRecycleView f133102f;

    public f0(InteractiveMsgMRecycleView interactiveMsgMRecycleView, Context context, Cursor cursor, int i16) {
        this.f133102f = interactiveMsgMRecycleView;
        this.f133100d = i16;
        if (cursor == null) {
            return;
        }
        if (cursor.getCount() < 15) {
            interactiveMsgMRecycleView.f133059g2 = true;
        }
        if (cursor.moveToFirst()) {
            do {
                com.tencent.mm.plugin.game.model.e1 e1Var = new com.tencent.mm.plugin.game.model.e1();
                e1Var.convertFrom(cursor);
                if (e1Var.field_quickResponseContentId.length() > 0) {
                    interactiveMsgMRecycleView.f133061i2.add(e1Var.field_quickResponseContentId);
                }
                this.f133101e.add(e1Var);
            } while (cursor.moveToNext());
        }
        cursor.close();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((LinkedList) this.f133101e).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return super.getItemViewType(i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        InteractiveMsgMRecycleView interactiveMsgMRecycleView;
        char c16;
        String str;
        RoundCornerRelativeLayout roundCornerRelativeLayout;
        InteractiveMsgMRecycleView interactiveMsgMRecycleView2;
        InteractiveMsgMRecycleView interactiveMsgMRecycleView3;
        int i17;
        View view;
        int i18;
        char c17;
        char c18;
        InteractiveMsgMRecycleView interactiveMsgMRecycleView4;
        o0 o0Var = (o0) h3Var;
        InteractiveMsgMRecycleView interactiveMsgMRecycleView5 = this.f133102f;
        char c19 = (interactiveMsgMRecycleView5.f133059g2 && i16 + 1 == getItemCount()) ? (char) 3 : i16 + 1 == this.f133100d ? (char) 2 : (char) 1;
        com.tencent.mm.plugin.game.model.e1 e1Var = (com.tencent.mm.plugin.game.model.e1) ((LinkedList) this.f133101e).get(i16);
        o0Var.getClass();
        if (e1Var == null) {
            interactiveMsgMRecycleView4 = interactiveMsgMRecycleView5;
        } else {
            e1Var.y0();
            HashMap map = e1Var.Z1;
            com.tencent.mm.plugin.game.model.z0 z0Var = e1Var.D2;
            h1 h1Var = new h1(e1Var, (com.tencent.mm.plugin.game.model.r0) map.get(z0Var.f132107a), 4);
            ViewGroup viewGroup = o0Var.f133147d;
            viewGroup.setTag(h1Var);
            String str2 = z0Var.f132110d;
            InteractiveMsgMRecycleView interactiveMsgMRecycleView6 = o0Var.D;
            ImageView imageView = o0Var.f133149f;
            InteractiveMsgMRecycleView.k1(interactiveMsgMRecycleView6, imageView, str2, 0.083333336f);
            if (interactiveMsgMRecycleView6.f133057e2.equals(e1Var.field_gameMsgId)) {
                Handler handler = new Handler(Looper.getMainLooper());
                interactiveMsgMRecycleView6.f133060h2 = handler;
                g0 g0Var = new g0(o0Var);
                interactiveMsgMRecycleView6.f133058f2 = g0Var;
                handler.postDelayed(g0Var, 3000L);
                viewGroup.setBackgroundResource(R.drawable.ahn);
                interactiveMsgMRecycleView6.f133057e2 = "";
            } else {
                viewGroup.setBackgroundResource(R.drawable.azm);
            }
            imageView.setTag(new h1(e1Var, (com.tencent.mm.plugin.game.model.r0) map.get(z0Var.f132112f), 2));
            h0 h0Var = new h0(o0Var, e1Var);
            RoundCornerRelativeLayout roundCornerRelativeLayout2 = o0Var.f133148e;
            roundCornerRelativeLayout2.setOnClickListener(h0Var);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = interactiveMsgMRecycleView6.Y1;
            String str3 = z0Var.f132111e;
            TextView textView = o0Var.f133150g;
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str3, textSize));
            textView.setTag(new h1(e1Var, (com.tencent.mm.plugin.game.model.r0) map.get(z0Var.f132112f), 1));
            boolean zK0 = x8.K0(z0Var.f132113g);
            TextView textView2 = o0Var.f133152i;
            TextView textView3 = o0Var.f133151h;
            if (zK0) {
                textView3.setVisibility(8);
                textView2.setVisibility(8);
                interactiveMsgMRecycleView = interactiveMsgMRecycleView5;
                roundCornerRelativeLayout = roundCornerRelativeLayout2;
                c16 = c19;
                str = "";
                interactiveMsgMRecycleView2 = interactiveMsgMRecycleView6;
            } else {
                com.tencent.mm.plugin.game.model.b1 b1Var = z0Var.f132114h;
                int i19 = b1Var.f131797a;
                interactiveMsgMRecycleView = interactiveMsgMRecycleView5;
                c16 = c19;
                str = "";
                roundCornerRelativeLayout = roundCornerRelativeLayout2;
                if (i19 == 1) {
                    textView2.setVisibility(0);
                    textView3.setVisibility(8);
                    x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                    Context context2 = interactiveMsgMRecycleView6.Y1;
                    String str4 = z0Var.f132113g;
                    interactiveMsgMRecycleView2 = interactiveMsgMRecycleView6;
                    float textSize2 = textView2.getTextSize();
                    ((w90.e) xVar2).getClass();
                    textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str4, textSize2));
                    if (!x8.K0(b1Var.f131798b)) {
                        String[] strArrSplit = b1Var.f131798b.split(",");
                        try {
                            if (strArrSplit.length < 2) {
                                m2.e("MicroMsg.InteractiveMsgMRecycleView", "number of colors < 2", null);
                            } else if (oj.C()) {
                                textView2.setTextColor(Color.parseColor(strArrSplit[1]));
                            } else {
                                textView2.setTextColor(Color.parseColor(strArrSplit[0]));
                            }
                        } catch (IllegalArgumentException e16) {
                            m2.e("MicroMsg.InteractiveMsgMRecycleView", e16.getMessage(), null);
                        }
                    }
                    textView.setTag(new h1(e1Var, (com.tencent.mm.plugin.game.model.r0) map.get(z0Var.f132112f), 1));
                } else {
                    interactiveMsgMRecycleView2 = interactiveMsgMRecycleView6;
                    if (i19 == 2) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView3.setText(z0Var.f132113g);
                        if (!x8.K0(b1Var.f131798b)) {
                            String[] strArrSplit2 = b1Var.f131798b.split(",");
                            try {
                                if (strArrSplit2.length < 2) {
                                    m2.d("MicroMsg.InteractiveMsgMRecycleView", "number of colors < 2");
                                } else if (oj.C()) {
                                    textView3.setTextColor(Color.parseColor(strArrSplit2[1]));
                                } else {
                                    textView3.setTextColor(Color.parseColor(strArrSplit2[0]));
                                }
                            } catch (IllegalArgumentException e17) {
                                m2.d("MicroMsg.InteractiveMsgMRecycleView", e17.getMessage());
                            }
                        }
                        if (!x8.K0(b1Var.f131799c)) {
                            String[] strArrSplit3 = b1Var.f131799c.split(",");
                            try {
                                GradientDrawable gradientDrawable = (GradientDrawable) textView3.getBackground();
                                if (strArrSplit3.length < 2) {
                                    m2.d("MicroMsg.InteractiveMsgMRecycleView", "number of colors < 2");
                                } else if (oj.C()) {
                                    gradientDrawable.setColor(Color.parseColor(strArrSplit3[1]));
                                } else {
                                    gradientDrawable.setColor(Color.parseColor(strArrSplit3[0]));
                                }
                            } catch (IllegalArgumentException e18) {
                                m2.d("MicroMsg.InteractiveMsgMRecycleView", e18.getMessage());
                            }
                        }
                    }
                }
            }
            int i26 = e1Var.field_hasMergedCount;
            TextView textView4 = o0Var.f133153m;
            if (i26 <= 1 || i26 < z0Var.f132119m) {
                interactiveMsgMRecycleView3 = interactiveMsgMRecycleView2;
                View view2 = o0Var.f133157q;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView4.setVisibility(8);
                View view3 = o0Var.f133166z;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                i17 = 0;
                imageView.setVisibility(0);
                roundCornerRelativeLayout.setVisibility(8);
                interactiveMsgMRecycleView3.f133056d2 = false;
            } else {
                int[] iArr = {R.id.h6z, R.id.f41752h70, R.id.f41753h71, R.id.f41754h72};
                imageView.setVisibility(8);
                RoundCornerRelativeLayout roundCornerRelativeLayout3 = roundCornerRelativeLayout;
                roundCornerRelativeLayout3.setVisibility(0);
                roundCornerRelativeLayout3.setRadius(is4.a.b(a3.f181960a, 8));
                String[] strArrSplit4 = e1Var.field_mergeSenderIcon.split(";");
                for (int i27 = 0; i27 < strArrSplit4.length; i27++) {
                    InteractiveMsgMRecycleView.l1(interactiveMsgMRecycleView2, (ImageView) roundCornerRelativeLayout3.findViewById(iArr[i27]), strArrSplit4[i27]);
                }
                interactiveMsgMRecycleView3 = interactiveMsgMRecycleView2;
                textView4.setVisibility(0);
                textView4.setText(a3.k(R.string.fo8, Integer.valueOf(e1Var.field_hasMergedCount)));
                View view4 = o0Var.f133157q;
                je0.a aVar = new je0.a();
                je0.c.d(0, aVar);
                ie0.a.d(view4, aVar.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) aVar.a(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view5 = o0Var.f133166z;
                je0.a aVar2 = new je0.a();
                je0.c.d(0, aVar2);
                ie0.a.d(view5, aVar2.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) aVar2.a(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView3.setVisibility(8);
                textView2.setVisibility(8);
                interactiveMsgMRecycleView3.f133056d2 = true;
                i17 = 0;
            }
            boolean zK02 = x8.K0(z0Var.f132122p);
            ImageView imageView2 = o0Var.f133154n;
            if (zK02) {
                imageView2.setVisibility(8);
            } else {
                InteractiveMsgMRecycleView.l1(interactiveMsgMRecycleView3, imageView2, z0Var.f132122p);
                imageView2.setVisibility(i17);
            }
            o0Var.f133159s.setText(aw2.e.a(interactiveMsgMRecycleView3.Y1, e1Var.field_createTime * 1000));
            View view6 = o0Var.f133165y;
            TextView textView5 = (TextView) view6.findViewById(R.id.f41961i20);
            View view7 = o0Var.f133157q;
            ImageView imageView3 = (ImageView) view7.findViewById(R.id.i1p);
            String str5 = str;
            boolean zEquals = z0Var.f132126t.equals(str5);
            TextView textView6 = o0Var.f133161u;
            TextView textView7 = o0Var.f133158r;
            TextView textView8 = o0Var.f133156p;
            if (zEquals) {
                String str6 = z0Var.f132120n;
                int iIndexOf = str6.indexOf("<em class=\"prefix\">");
                view = view7;
                int iIndexOf2 = str6.indexOf("</em>") - 19;
                String strReplaceAll = str6.replaceAll("<em class=\"prefix\">", str5).replaceAll("</em>", str5);
                if (iIndexOf < iIndexOf2) {
                    textView7.setText(strReplaceAll.substring(iIndexOf, iIndexOf2 - 1));
                    textView8.setText(z05.d.a(interactiveMsgMRecycleView3.Y1, strReplaceAll.substring(iIndexOf2)));
                    textView8.setVisibility(0);
                }
                if (z0Var.f132121o.equals(str5)) {
                    View view8 = o0Var.f133162v;
                    je0.a aVar3 = new je0.a();
                    je0.c.d(8, aVar3);
                    ie0.a.d(view8, aVar3.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view8.setVisibility(((Integer) aVar3.a(0)).intValue());
                    ie0.a.f(view8, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    textView6.setText(z05.d.a(interactiveMsgMRecycleView3.Y1, z0Var.f132121o));
                    View view9 = o0Var.f133162v;
                    je0.a aVar4 = new je0.a();
                    je0.c.d(0, aVar4);
                    ie0.a.d(view9, aVar4.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view9.setVisibility(((Integer) aVar4.a(0)).intValue());
                    ie0.a.f(view9, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                textView7.setText(z0Var.f132126t);
                if (z0Var.f132127u.equals(str5)) {
                    textView8.setVisibility(8);
                } else {
                    textView8.setText(z05.d.a(interactiveMsgMRecycleView3.Y1, z0Var.f132127u));
                    textView8.setVisibility(0);
                }
                if (e1Var.field_isGreet) {
                    textView5.setText(a3.j(R.string.fmm));
                    textView5.setTextColor(interactiveMsgMRecycleView3.Y1.getResources().getColor(R.color.f36003rx));
                    imageView3.setImageResource(R.raw.game_comment_liked);
                } else {
                    textView5.setText(a3.j(R.string.fml));
                    textView5.setTextColor(interactiveMsgMRecycleView3.Y1.getResources().getColor(R.color.FG_0));
                    if (oj.C()) {
                        imageView3.setImageResource(R.raw.game_comment_like_dark);
                    } else {
                        imageView3.setImageResource(R.raw.game_comment_like);
                    }
                }
                if (z0Var.f132128v.equals(str5)) {
                    View view10 = o0Var.f133162v;
                    je0.a aVar5 = new je0.a();
                    je0.c.d(8, aVar5);
                    ie0.a.d(view10, aVar5.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view10.setVisibility(((Integer) aVar5.a(0)).intValue());
                    ie0.a.f(view10, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    textView6.setText(z05.d.a(interactiveMsgMRecycleView3.Y1, z0Var.f132128v));
                    View view11 = o0Var.f133162v;
                    je0.a aVar6 = new je0.a();
                    je0.c.d(0, aVar6);
                    ie0.a.d(view11, aVar6.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view11.setVisibility(((Integer) aVar6.a(0)).intValue());
                    ie0.a.f(view11, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                view = view7;
            }
            view6.setOnClickListener(new i0(o0Var, textView5, e1Var, imageView3));
            int i28 = z0Var.f132130x;
            Button button = o0Var.f133155o;
            if (i28 == 1) {
                View view12 = o0Var.f133157q;
                je0.a aVar7 = new je0.a();
                je0.c.d(0, aVar7);
                ie0.a.d(view12, aVar7.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view12.setVisibility(((Integer) aVar7.a(0)).intValue());
                ie0.a.f(view12, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view13 = o0Var.f133164x;
                je0.a aVar8 = new je0.a();
                je0.c.d(8, aVar8);
                ie0.a.d(view13, aVar8.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view13.setVisibility(((Integer) aVar8.a(0)).intValue());
                ie0.a.f(view13, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view14 = o0Var.f133165y;
                je0.a aVar9 = new je0.a();
                je0.c.d(0, aVar9);
                ie0.a.d(view14, aVar9.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view14.setVisibility(((Integer) aVar9.a(0)).intValue());
                ie0.a.f(view14, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                button.setVisibility(8);
            } else if (i28 == 2) {
                View view15 = o0Var.f133157q;
                je0.a aVar10 = new je0.a();
                je0.c.d(0, aVar10);
                ie0.a.d(view15, aVar10.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view15.setVisibility(((Integer) aVar10.a(0)).intValue());
                ie0.a.f(view15, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view16 = o0Var.f133164x;
                je0.a aVar11 = new je0.a();
                je0.c.d(0, aVar11);
                ie0.a.d(view16, aVar11.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view16.setVisibility(((Integer) aVar11.a(0)).intValue());
                ie0.a.f(view16, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                button.setVisibility(8);
                View view17 = o0Var.f133165y;
                je0.a aVar12 = new je0.a();
                je0.c.d(8, aVar12);
                ie0.a.d(view17, aVar12.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view17.setVisibility(((Integer) aVar12.a(0)).intValue());
                ie0.a.f(view17, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (i28 == 3) {
                View view18 = o0Var.f133157q;
                je0.a aVar13 = new je0.a();
                je0.c.d(0, aVar13);
                ie0.a.d(view18, aVar13.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view18.setVisibility(((Integer) aVar13.a(0)).intValue());
                ie0.a.f(view18, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view19 = o0Var.f133164x;
                je0.a aVar14 = new je0.a();
                je0.c.d(0, aVar14);
                ie0.a.d(view19, aVar14.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view19.setVisibility(((Integer) aVar14.a(0)).intValue());
                ie0.a.f(view19, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                button.setVisibility(8);
                View view20 = o0Var.f133165y;
                je0.a aVar15 = new je0.a();
                je0.c.d(0, aVar15);
                ie0.a.d(view20, aVar15.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view20.setVisibility(((Integer) aVar15.a(0)).intValue());
                ie0.a.f(view20, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (i28 != 4) {
                View view21 = o0Var.f133164x;
                je0.a aVar16 = new je0.a();
                je0.c.d(8, aVar16);
                ie0.a.d(view21, aVar16.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view21.setVisibility(((Integer) aVar16.a(0)).intValue());
                ie0.a.f(view21, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view22 = o0Var.f133165y;
                je0.a aVar17 = new je0.a();
                je0.c.d(8, aVar17);
                ie0.a.d(view22, aVar17.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view22.setVisibility(((Integer) aVar17.a(0)).intValue());
                ie0.a.f(view22, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                button.setVisibility(8);
            } else {
                ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
                layoutParams.width = is4.a.b(interactiveMsgMRecycleView3.Y1, 66);
                button.setTextColor(interactiveMsgMRecycleView3.Y1.getResources().getColor(R.color.BW_100));
                int i29 = e1Var.field_relationType;
                if (i29 == 0) {
                    button.setBackgroundResource(R.drawable.aew);
                    o0Var.C = (GradientDrawable) button.getBackground();
                    if (oj.C()) {
                        o0Var.C.setColor(interactiveMsgMRecycleView3.getResources().getColor(R.color.f36014s8));
                    }
                    button.setText(a3.j(R.string.fmi));
                } else if (i29 == 1) {
                    button.setBackgroundResource(R.drawable.aev);
                    button.setText(a3.j(R.string.fmk));
                    button.setTextColor(interactiveMsgMRecycleView3.Y1.getResources().getColor(R.color.BW_0_Alpha_0_2));
                } else if (i29 != 3) {
                    button.setBackgroundResource(R.drawable.aew);
                    o0Var.C = (GradientDrawable) button.getBackground();
                    if (oj.C()) {
                        o0Var.C.setColor(interactiveMsgMRecycleView3.getResources().getColor(R.color.f36014s8));
                    }
                    button.setText(a3.j(R.string.fmj));
                } else {
                    button.setBackgroundResource(R.drawable.aev);
                    o0Var.C = (GradientDrawable) button.getBackground();
                    layoutParams.width = is4.a.b(interactiveMsgMRecycleView3.Y1, 80);
                    button.setTextColor(interactiveMsgMRecycleView3.Y1.getResources().getColor(R.color.BW_0_Alpha_0_2));
                    button.setText(a3.j(R.string.fme));
                }
                button.setLayoutParams(layoutParams);
                View view23 = o0Var.f133157q;
                je0.a aVar18 = new je0.a();
                je0.c.d(8, aVar18);
                ie0.a.d(view23, aVar18.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view23.setVisibility(((Integer) aVar18.a(0)).intValue());
                ie0.a.f(view23, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                button.setVisibility(0);
            }
            r1 r1Var = new r1(interactiveMsgMRecycleView3.Y1);
            r1Var.g(a3.j(R.string.fmg));
            r1Var.n(a3.j(R.string.fmh));
            r1Var.j(a3.j(R.string.fmf));
            button.setOnClickListener(new l0(o0Var, e1Var, r1Var));
            o0Var.f133166z.setOnClickListener(new m0(o0Var, e1Var));
            o0Var.f133164x.setOnClickListener(new n0(o0Var, e1Var));
            z0Var.f132124r = str5;
            boolean zK03 = x8.K0(str5);
            TextView textView9 = o0Var.f133160t;
            if (zK03) {
                i18 = 8;
                textView9.setVisibility(8);
                c17 = c16;
                c18 = 1;
            } else {
                textView9.setVisibility(0);
                textView9.setText(z0Var.f132124r);
                c17 = c16;
                c18 = 1;
                i18 = 8;
            }
            if (c17 == c18) {
                View view24 = o0Var.f133163w;
                je0.a aVar19 = new je0.a();
                je0.c.d(0, aVar19);
                ie0.a.d(view24, aVar19.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view24.setVisibility(((Integer) aVar19.a(0)).intValue());
                ie0.a.f(view24, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view25 = o0Var.A;
                je0.a aVar20 = new je0.a();
                je0.c.d(8, aVar20);
                ie0.a.d(view25, aVar20.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view25.setVisibility(((Integer) aVar20.a(0)).intValue());
                ie0.a.f(view25, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view26 = o0Var.B;
                je0.a aVar21 = new je0.a();
                je0.c.d(8, aVar21);
                ie0.a.d(view26, aVar21.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view26.setVisibility(((Integer) aVar21.a(0)).intValue());
                ie0.a.f(view26, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (c17 == 2) {
                View view27 = o0Var.f133163w;
                je0.a aVar22 = new je0.a();
                je0.c.d(8, aVar22);
                ie0.a.d(view27, aVar22.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view27.setVisibility(((Integer) aVar22.a(0)).intValue());
                ie0.a.f(view27, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view28 = o0Var.A;
                je0.a aVar23 = new je0.a();
                je0.c.d(0, aVar23);
                ie0.a.d(view28, aVar23.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view28.setVisibility(((Integer) aVar23.a(0)).intValue());
                ie0.a.f(view28, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view29 = o0Var.B;
                je0.a aVar24 = new je0.a();
                je0.c.d(8, aVar24);
                ie0.a.d(view29, aVar24.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view29.setVisibility(((Integer) aVar24.a(0)).intValue());
                ie0.a.f(view29, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (c17 == 3) {
                View view30 = o0Var.f133163w;
                je0.a aVar25 = new je0.a();
                je0.c.d(i18, aVar25);
                ie0.a.d(view30, aVar25.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view30.setVisibility(((Integer) aVar25.a(0)).intValue());
                ie0.a.f(view30, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view31 = o0Var.A;
                je0.a aVar26 = new je0.a();
                je0.c.d(8, aVar26);
                ie0.a.d(view31, aVar26.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view31.setVisibility(((Integer) aVar26.a(0)).intValue());
                ie0.a.f(view31, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view32 = o0Var.B;
                je0.a aVar27 = new je0.a();
                je0.c.d(0, aVar27);
                ie0.a.d(view32, aVar27.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view32.setVisibility(((Integer) aVar27.a(0)).intValue());
                ie0.a.f(view32, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view33 = view;
            ImageView imageView4 = (ImageView) view33.findViewById(R.id.goi);
            ImageView imageView5 = (ImageView) o0Var.f133162v.findViewById(R.id.gnh);
            ImageView imageView6 = (ImageView) view33.findViewById(R.id.gm9);
            if (oj.C()) {
                imageView4.setImageResource(R.raw.game_comment_reply_dark);
                imageView5.setImageResource(R.raw.game_comment_rectangle_dark);
                imageView6.setImageResource(R.raw.game_comment_more_user_dark);
            } else {
                imageView4.setImageResource(R.raw.game_comment_reply);
                imageView5.setImageResource(R.raw.game_comment_rectangle);
                imageView6.setImageResource(R.raw.game_comment_more_user);
            }
            if (interactiveMsgMRecycleView3.f133056d2) {
                View view34 = o0Var.f133157q;
                je0.a aVar28 = new je0.a();
                je0.c.d(0, aVar28);
                ie0.a.d(view34, aVar28.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view34.setVisibility(((Integer) aVar28.a(0)).intValue());
                ie0.a.f(view34, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                button.setVisibility(8);
                View view35 = o0Var.f133164x;
                je0.a aVar29 = new je0.a();
                je0.c.d(8, aVar29);
                ie0.a.d(view35, aVar29.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view35.setVisibility(((Integer) aVar29.a(0)).intValue());
                ie0.a.f(view35, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view36 = o0Var.f133165y;
                je0.a aVar30 = new je0.a();
                je0.c.d(8, aVar30);
                ie0.a.d(view36, aVar30.b(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view36.setVisibility(((Integer) aVar30.a(0)).intValue());
                ie0.a.f(view36, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            interactiveMsgMRecycleView4 = interactiveMsgMRecycleView;
        }
        HashSet hashSet = (HashSet) interactiveMsgMRecycleView4.f133062j2;
        if (hashSet.contains(Integer.valueOf(i16))) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("tab", "1");
        map2.put("isnew", i16 >= this.f133100d ? "2" : "1");
        map2.put("fold", String.valueOf(e1Var.field_hasMergedCount));
        map2.put("ext_data", e1Var.N2);
        com.tencent.mm.game.report.l.d(interactiveMsgMRecycleView4.getContext(), 13, 1300, i16 + 1, 1, 0, e1Var.field_appId, interactiveMsgMRecycleView4.Z1, e1Var.L2, e1Var.field_gameMsgId, e1Var.M2, com.tencent.mm.game.report.l.b(map2));
        hashSet.add(Integer.valueOf(i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        InteractiveMsgMRecycleView interactiveMsgMRecycleView = this.f133102f;
        return new o0(interactiveMsgMRecycleView, LayoutInflater.from(interactiveMsgMRecycleView.Y1).inflate(R.layout.bgi, viewGroup, false));
    }
}
