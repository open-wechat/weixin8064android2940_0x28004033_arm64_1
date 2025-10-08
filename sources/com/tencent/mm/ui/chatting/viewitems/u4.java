package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public abstract class u4 {
    public static void a(p4 p4Var, rn0.q qVar, boolean z16) {
        View view = p4Var.clickArea;
        ImageView imageView = p4Var.f192040g;
        ImageView imageView2 = p4Var.f192041h;
        imageView.setVisibility(8);
        imageView2.setVisibility(8);
        if (qVar != null) {
            rn0.b bVar = (rn0.b) qVar.x(rn0.b.class);
            String str = z16 ? bVar.f347203o : bVar.f347206r;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CHoneyPay", "get background name: %s", str);
                int identifier = view.getResources().getIdentifier(str, "drawable", com.tencent.mm.sdk.platformtools.a3.f181961b);
                if (identifier > 0) {
                    view.setBackgroundResource(identifier);
                    view.setPadding(0, 0, 0, 0);
                    p4Var.resetChatBubbleWidth(view, p4Var.f192042i);
                    return;
                }
            }
            String str2 = z16 ? (!com.tencent.mm.ui.oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(bVar.f347205q)) ? bVar.f347204p : bVar.f347205q : (!com.tencent.mm.ui.oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(bVar.f347208t)) ? bVar.f347207s : bVar.f347208t;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                imageView.setVisibility(8);
                imageView2.setVisibility(8);
                if (z16) {
                    view.setBackgroundResource(R.drawable.c2csendermsgnodebg);
                } else {
                    view.setBackgroundResource(R.drawable.c2creceivermsgnodebg);
                }
            } else {
                imageView.setVisibility(0);
                imageView2.setVisibility(0);
                if (z16) {
                    view.setBackgroundResource(R.drawable.by9);
                    imageView2.setImageResource(R.drawable.k_);
                } else {
                    view.setBackgroundResource(R.drawable.by0);
                    imageView2.setImageResource(R.drawable.k7);
                }
                view.post(new o4(str2, view, imageView, imageView2, str2, z16));
            }
        }
        view.setPadding(0, 0, 0, 0);
        p4Var.resetChatBubbleWidth(view, p4Var.f192042i);
    }

    public static void b(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, rn0.b bVar, p4 p4Var, rn0.q qVar) {
        TextView textView = p4Var.f192036c;
        if (textView == null) {
            return;
        }
        textView.setTypeface(Typeface.defaultFromStyle(0));
        String str = i8Var.J0() == 1 ? bVar.f347195g : bVar.f347194f;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = qVar.f347427g;
            p4Var.f192036c.setSingleLine(false);
            p4Var.f192036c.setMaxLines(3);
        } else {
            p4Var.f192036c.setSingleLine(true);
        }
        p4Var.f192036c.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(cVar.g(), str, p4Var.f192043j));
        p4Var.f192036c.setTextSize(0, p4Var.f192043j);
        int iFa = ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).fa(bVar.f347196h, !com.tencent.mm.sdk.platformtools.x8.K0(bVar.f347210v) ? bVar.f347210v : bVar.f347209u);
        if (iFa != -1) {
            p4Var.f192036c.setTextColor(iFa);
        } else {
            p4Var.f192036c.setTextColor(cVar.g().getResources().getColor(R.color.an));
        }
    }

    public static void c(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, rn0.b bVar, p4 p4Var, rn0.q qVar) {
        TextView textView = p4Var.f192037d;
        if (textView == null) {
            return;
        }
        textView.setText(i8Var.J0() == 1 ? bVar.f347199k : bVar.f347200l);
        int iFa = ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).fa(bVar.f347201m, !com.tencent.mm.sdk.platformtools.x8.K0(bVar.f347212x) ? bVar.f347212x : bVar.f347211w);
        if (iFa != -1) {
            p4Var.f192037d.setTextColor(iFa);
        } else {
            p4Var.f192037d.setTextColor(cVar.g().getResources().getColor(R.color.an));
        }
    }

    public static void d(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, rn0.b bVar, p4 p4Var, rn0.q qVar) {
        TextView textView = p4Var.f192038e;
        if (textView == null) {
            return;
        }
        textView.setText(i8Var.J0() == 1 ? bVar.f347197i : bVar.f347198j);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(bVar.f347214z) && bVar.f347214z.equals("#888888")) {
            p4Var.f192038e.setTextColor(cVar.g().getResources().getColor(R.color.an));
            if (com.tencent.mm.ui.oj.C()) {
                p4Var.f192038e.setAlpha(0.5f);
                return;
            } else {
                p4Var.f192038e.setAlpha(0.8f);
                return;
            }
        }
        int iFa = ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).fa(bVar.f347214z, bVar.f347213y);
        if (iFa != -1) {
            p4Var.f192038e.setTextColor(iFa);
            p4Var.f192038e.setAlpha(1.0f);
        } else {
            p4Var.f192038e.setTextColor(cVar.g().getResources().getColor(R.color.an));
            p4Var.f192038e.setAlpha(0.7f);
        }
    }

    public static void e(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, rn0.b bVar, p4 p4Var, rn0.q qVar) throws Throwable {
        CdnImageView cdnImageView = p4Var.f192035b;
        if (cdnImageView == null) {
            return;
        }
        cdnImageView.setImageBitmap(null);
        String str = (!com.tencent.mm.ui.oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(bVar.f347193e)) ? !com.tencent.mm.sdk.platformtools.x8.K0(bVar.f347192d) ? bVar.f347192d : "" : bVar.f347193e;
        int iB = is4.a.b(cVar.g(), 40);
        cdnImageView.b(str, iB, iB, R.raw.honey_pay_bank_logo);
    }

    public static void f(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, rn0.b bVar, p4 p4Var, rn0.q qVar) {
        if (p4Var.f192039f == null) {
            return;
        }
        int iFa = ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).fa(bVar.A, bVar.B);
        if (iFa != -1) {
            p4Var.f192039f.setBackgroundColor(iFa);
            View view = p4Var.f192039f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2CHoneyPay", "setSeperateLineStyle", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/message/AppContentC2CNewPiece;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2CHoneyPay$AppMsgC2CHolder;Lcom/tencent/mm/message/AppMessage$Content;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2CHoneyPay", "setSeperateLineStyle", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/message/AppContentC2CNewPiece;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2CHoneyPay$AppMsgC2CHolder;Lcom/tencent/mm/message/AppMessage$Content;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        p4Var.f192039f.setBackgroundColor(cVar.g().getResources().getColor(R.color.an));
        View view2 = p4Var.f192039f;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(0.2f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2CHoneyPay", "setSeperateLineStyle", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/message/AppContentC2CNewPiece;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2CHoneyPay$AppMsgC2CHolder;Lcom/tencent/mm/message/AppMessage$Content;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2CHoneyPay", "setSeperateLineStyle", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/message/AppContentC2CNewPiece;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2CHoneyPay$AppMsgC2CHolder;Lcom/tencent/mm/message/AppMessage$Content;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public static Bitmap g(Bitmap bitmap, int i16, int i17, boolean z16) {
        int iCeil = (int) Math.ceil(bitmap.getWidth() * (i16 / bitmap.getHeight()));
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iCeil, i16, true);
        int i18 = iCeil - i17;
        if (i18 < 0) {
            i18 = 0;
        }
        return com.tencent.mm.sdk.platformtools.x.n(com.tencent.mm.sdk.platformtools.x.V(bitmapCreateScaledBitmap, new Rect(i18, 0, iCeil, i16), false), z16 ? R.drawable.bxz : R.drawable.by8);
    }
}
