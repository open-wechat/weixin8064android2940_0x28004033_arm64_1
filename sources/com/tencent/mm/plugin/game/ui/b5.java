package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.q9;
import com.tencent.mm.ui.r9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes9.dex */
public class b5 extends r9 {
    public static b7 C;
    public final com.tencent.mm.plugin.game.model.g1 A;
    public final rj.j B;

    /* renamed from: o, reason: collision with root package name */
    public final View.OnClickListener f132612o;

    /* renamed from: p, reason: collision with root package name */
    public final View.OnClickListener f132613p;

    /* renamed from: q, reason: collision with root package name */
    public final o6 f132614q;

    /* renamed from: r, reason: collision with root package name */
    public final o6 f132615r;

    /* renamed from: s, reason: collision with root package name */
    public int f132616s;

    /* renamed from: t, reason: collision with root package name */
    public final int f132617t;

    /* renamed from: u, reason: collision with root package name */
    public final int f132618u;

    /* renamed from: v, reason: collision with root package name */
    public final Context f132619v;

    /* renamed from: w, reason: collision with root package name */
    public final int f132620w;

    /* renamed from: x, reason: collision with root package name */
    public final int f132621x;

    /* renamed from: y, reason: collision with root package name */
    public int f132622y;

    /* renamed from: z, reason: collision with root package name */
    public long f132623z;

    public b5(Context context, com.tencent.mm.plugin.game.model.e1 e1Var, int i16, long j16) {
        super(context, e1Var);
        this.f132616s = 15;
        this.f132617t = 0;
        this.f132618u = 0;
        this.f132620w = 0;
        this.f132621x = 0;
        this.f132622y = 0;
        this.f132619v = context;
        this.f132620w = i16;
        this.f132623z = j16;
        com.tencent.mm.plugin.game.model.o1 o1VarGa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga();
        o1VarGa.getClass();
        Cursor cursorRawQuery = o1VarGa.rawQuery("select count(*) from GameRawMessage where " + o1VarGa.R0(2, 5, 6, 10, 11, 100) + " and showInMsgList = 1 and isHidden = 0", new String[0]);
        if (cursorRawQuery != null) {
            i = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
            cursorRawQuery.close();
        }
        this.f132617t = i;
        this.f132618u = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().m1();
        C = new b7();
        this.f132612o = new c5(context, i16);
        this.f132613p = new d5(context, i16);
        o6 o6Var = new o6(context, 13);
        this.f132614q = o6Var;
        o6Var.f133248e = i16;
        o6Var.f133249f = com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX;
        o6Var.f133250g = 1;
        o6 o6Var2 = new o6(context, 13);
        this.f132615r = o6Var2;
        o6Var2.f133248e = i16;
        o6Var2.f133249f = com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX;
        o6Var2.f133250g = 2;
        this.A = new com.tencent.mm.plugin.game.model.g1(context, i16);
        this.f132621x = is4.a.c(context, ((aw2.f.h(context) - (context.getResources().getDimensionPixelSize(R.dimen.f36390p) * 2)) - context.getResources().getDimensionPixelSize(R.dimen.f36646gj)) - context.getResources().getDimensionPixelSize(R.dimen.f36695hx)) / 34;
        this.B = new mn0.h(30, b5.class);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        com.tencent.mm.plugin.game.model.e1 e1Var = (com.tencent.mm.plugin.game.model.e1) obj;
        if (e1Var == null) {
            e1Var = new com.tencent.mm.plugin.game.model.e1();
        }
        e1Var.convertFrom(cursor);
        return e1Var;
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public int getCount() {
        if (this.f196429i < 0) {
            this.f196429i = j().getCount();
        }
        int i16 = this.f196429i;
        if (i16 <= 0) {
            return 0;
        }
        return i16 + m();
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0892  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r23, android.view.View r24, android.view.ViewGroup r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.b5.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.r9
    public int m() {
        int i16 = this.f132617t;
        int i17 = this.f132618u;
        return (i16 <= i17 || i17 <= 0) ? 0 : 1;
    }

    @Override // com.tencent.mm.ui.r9
    public Object n() {
        return (com.tencent.mm.plugin.game.model.e1) this.f196424d;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        c();
        q();
    }

    @Override // com.tencent.mm.ui.r9, ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        j().close();
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public boolean p(int i16) {
        int i17 = this.f132617t;
        int i18 = this.f132618u;
        return i17 > i18 && i18 > 0 && i16 == i18;
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        com.tencent.mm.plugin.game.model.o1 o1VarGa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga();
        int i16 = this.f132616s;
        o1VarGa.getClass();
        int i17 = 0;
        s(o1VarGa.rawQuery("select * from GameRawMessage where " + o1VarGa.R0(2, 5, 6, 10, 11, 100) + " and showInMsgList = 1 and isHidden = 0 order by isRead, createTime desc limit " + i16, new String[0]));
        this.f132616s = getCount();
        q9 q9Var = this.f196428h;
        if (q9Var != null) {
            q9Var.b(null);
        }
        if (this.f132623z > 0) {
            int count = getCount();
            while (true) {
                if (i17 < count) {
                    com.tencent.mm.plugin.game.model.e1 item = getItem(i17);
                    if (item != null && item.field_msgId == this.f132623z) {
                        this.f132622y = i17;
                        break;
                    }
                    i17++;
                } else {
                    break;
                }
            }
            this.f132623z = 0L;
        }
        notifyDataSetChanged();
    }

    public final void t(ImageView imageView, String str) {
        if (x8.K0(str)) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str);
            return;
        }
        rj.j jVar = this.B;
        if (!((on0.f) jVar).k(str)) {
            Bitmap bitmapC = aw2.y.a().c(imageView, str);
            if (bitmapC != null) {
                ((mn0.h) jVar).put(str, bitmapC);
                return;
            }
            return;
        }
        Bitmap bitmap = (Bitmap) ((mn0.h) jVar).get(str);
        if (bitmap != null && !bitmap.isRecycled()) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        Bitmap bitmapC2 = aw2.y.a().c(imageView, str);
        if (bitmapC2 != null) {
            ((mn0.h) jVar).put(str, bitmapC2);
        }
    }

    public final void u(ImageView imageView, String str) {
        rj.j jVar = this.B;
        if (!((on0.f) jVar).k(str)) {
            w(imageView, str, 0.0f);
            return;
        }
        Bitmap bitmap = (Bitmap) ((mn0.h) jVar).get(str);
        if (bitmap == null || bitmap.isRecycled()) {
            w(imageView, str, 0.0f);
        } else {
            imageView.setImageBitmap(bitmap);
        }
    }

    public final void v(ImageView imageView, String str, float f16) {
        rj.j jVar = this.B;
        if (!((on0.f) jVar).k(str)) {
            w(imageView, str, f16);
            return;
        }
        Bitmap bitmap = (Bitmap) ((mn0.h) jVar).get(str);
        if (bitmap == null || bitmap.isRecycled()) {
            w(imageView, str, f16);
        } else {
            imageView.setImageBitmap(bitmap);
        }
    }

    public final void w(ImageView imageView, String str, float f16) {
        aw2.v vVar = new aw2.v();
        vVar.f10142a = false;
        vVar.f10148g = f16;
        aw2.y.a().e(imageView, str, vVar.a(), new z4(this, str));
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public com.tencent.mm.plugin.game.model.e1 getItem(int i16) {
        boolean zP = p(i16);
        Object obj = this.f196424d;
        if (zP) {
            return (com.tencent.mm.plugin.game.model.e1) obj;
        }
        Map map = this.f196427g;
        if (map != null) {
            com.tencent.mm.plugin.game.model.e1 e1Var = (com.tencent.mm.plugin.game.model.e1) ((HashMap) map).get(Integer.valueOf(i16));
            if (e1Var != null) {
                return e1Var;
            }
        }
        int i17 = this.f132617t;
        int i18 = this.f132618u;
        int i19 = i17 > i18 && i18 > 0 && i16 > i18 ? i16 - 1 : i16;
        if (i16 < 0 || !j().moveToPosition(i19)) {
            return null;
        }
        if (this.f196427g != null) {
            Cursor cursorJ = j();
            com.tencent.mm.plugin.game.model.e1 e1Var2 = new com.tencent.mm.plugin.game.model.e1();
            e1Var2.convertFrom(cursorJ);
            ((HashMap) this.f196427g).put(Integer.valueOf(i16), e1Var2);
            return e1Var2;
        }
        com.tencent.mm.plugin.game.model.e1 e1Var3 = (com.tencent.mm.plugin.game.model.e1) obj;
        Cursor cursorJ2 = j();
        if (e1Var3 == null) {
            e1Var3 = new com.tencent.mm.plugin.game.model.e1();
        }
        e1Var3.convertFrom(cursorJ2);
        return e1Var3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean, int] */
    public final void y(com.tencent.mm.plugin.game.model.e1 e1Var, a5 a5Var) throws Resources.NotFoundException {
        boolean z16;
        LinkedList linkedList = new LinkedList();
        for (int i16 = 1; i16 < e1Var.U1.size(); i16++) {
            linkedList.add((com.tencent.mm.plugin.game.model.v0) e1Var.U1.get(i16));
        }
        GameMessageListContainerView gameMessageListContainerView = a5Var.f132599n;
        rj.j jVar = this.B;
        gameMessageListContainerView.getClass();
        int i17 = 8;
        if (x8.L0(linkedList)) {
            gameMessageListContainerView.setVisibility(8);
            return;
        }
        boolean z17 = false;
        gameMessageListContainerView.setVisibility(0);
        int size = linkedList.size();
        int i18 = this.f132621x;
        int i19 = i18 > size ? 1 : 2;
        Context context = gameMessageListContainerView.f132495d;
        Resources resources = context.getResources();
        int i26 = R.dimen.f36380f;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.f36380f);
        while (gameMessageListContainerView.getChildCount() < i19) {
            GameMessageListUserIconView gameMessageListUserIconView = new GameMessageListUserIconView(context);
            if (gameMessageListContainerView.getChildCount() > 0) {
                gameMessageListUserIconView.setPadding(0, dimensionPixelSize, 0, 0);
            }
            gameMessageListUserIconView.setSourceScene(this.f132620w);
            gameMessageListContainerView.addView(gameMessageListUserIconView);
        }
        int i27 = 0;
        while (i27 < gameMessageListContainerView.getChildCount()) {
            if (i27 < i19) {
                View childAt = gameMessageListContainerView.getChildAt(i27);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(z17 ? 1 : 0));
                Collections.reverse(arrayList);
                ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameMessageListContainerView", "setData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;Ljava/util/LinkedList;IILcom/tencent/mm/algorithm/LRUMap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList.get(z17 ? 1 : 0)).intValue());
                ie0.a.f(childAt, "com/tencent/mm/plugin/game/ui/GameMessageListContainerView", "setData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;Ljava/util/LinkedList;IILcom/tencent/mm/algorithm/LRUMap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                GameMessageListUserIconView gameMessageListUserIconView2 = (GameMessageListUserIconView) gameMessageListContainerView.getChildAt(i27);
                LinkedList linkedList2 = new LinkedList();
                for (int i28 = i27 * i18; i28 < (i27 + 1) * i18 && i28 < linkedList.size(); i28++) {
                    linkedList2.add((com.tencent.mm.plugin.game.model.v0) linkedList.get(i28));
                }
                gameMessageListUserIconView2.getClass();
                if (x8.L0(linkedList2)) {
                    gameMessageListUserIconView2.setVisibility(i17);
                } else {
                    gameMessageListUserIconView2.f132498f = jVar;
                    gameMessageListUserIconView2.setVisibility(z17 ? 1 : 0);
                    Context context2 = gameMessageListUserIconView2.f132496d;
                    int dimensionPixelSize2 = context2.getResources().getDimensionPixelSize(R.dimen.f36661gy);
                    int dimensionPixelSize3 = context2.getResources().getDimensionPixelSize(i26);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2);
                    layoutParams.rightMargin = dimensionPixelSize3;
                    while (gameMessageListUserIconView2.getChildCount() < linkedList2.size()) {
                        ImageView imageView = new ImageView(context2);
                        imageView.setLayoutParams(layoutParams);
                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        imageView.setOnClickListener(gameMessageListUserIconView2.f132497e);
                        gameMessageListUserIconView2.addView(imageView);
                    }
                    int i29 = z17 ? 1 : 0;
                    ?? r66 = z17;
                    while (i29 < gameMessageListUserIconView2.getChildCount()) {
                        ImageView imageView2 = (ImageView) gameMessageListUserIconView2.getChildAt(i29);
                        if (i29 < linkedList2.size()) {
                            imageView2.setVisibility(r66);
                            com.tencent.mm.plugin.game.model.v0 v0Var = (com.tencent.mm.plugin.game.model.v0) linkedList2.get(i29);
                            if (x8.K0(v0Var.f132057c)) {
                                String str = v0Var.f132055a;
                                if (x8.K0(str)) {
                                    ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView2, str);
                                } else if (gameMessageListUserIconView2.f132498f.k(str)) {
                                    Bitmap bitmap = (Bitmap) gameMessageListUserIconView2.f132498f.get(str);
                                    if (bitmap == null || bitmap.isRecycled()) {
                                        Bitmap bitmapC = aw2.y.a().c(imageView2, str);
                                        if (bitmapC != null) {
                                            gameMessageListUserIconView2.f132498f.put(str, bitmapC);
                                        }
                                    } else {
                                        imageView2.setImageBitmap(bitmap);
                                    }
                                } else {
                                    Bitmap bitmapC2 = aw2.y.a().c(imageView2, str);
                                    if (bitmapC2 != null) {
                                        gameMessageListUserIconView2.f132498f.put(str, bitmapC2);
                                    }
                                }
                            } else {
                                String str2 = v0Var.f132057c;
                                if (gameMessageListUserIconView2.f132498f.k(str2)) {
                                    Bitmap bitmap2 = (Bitmap) gameMessageListUserIconView2.f132498f.get(str2);
                                    if (bitmap2 == null || bitmap2.isRecycled()) {
                                        aw2.v vVar = new aw2.v();
                                        vVar.f10142a = r66;
                                        aw2.y.a().e(imageView2, str2, vVar.a(), new e5(gameMessageListUserIconView2, str2));
                                    } else {
                                        imageView2.setImageBitmap(bitmap2);
                                    }
                                } else {
                                    aw2.v vVar2 = new aw2.v();
                                    vVar2.f10142a = false;
                                    aw2.y.a().e(imageView2, str2, vVar2.a(), new e5(gameMessageListUserIconView2, str2));
                                }
                            }
                            if (x8.K0(v0Var.f132059e)) {
                                imageView2.setEnabled(false);
                            } else {
                                imageView2.setTag(new com.tencent.mm.plugin.game.model.f1(e1Var, v0Var.f132059e, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, 6));
                                imageView2.setEnabled(true);
                            }
                        } else {
                            imageView2.setVisibility(i17);
                        }
                        i29++;
                        r66 = 0;
                        i17 = 8;
                    }
                }
                i17 = 8;
                z16 = false;
            } else {
                View childAt2 = gameMessageListContainerView.getChildAt(i27);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                i17 = 8;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(childAt2, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/GameMessageListContainerView", "setData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;Ljava/util/LinkedList;IILcom/tencent/mm/algorithm/LRUMap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                z16 = false;
                childAt2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(childAt2, "com/tencent/mm/plugin/game/ui/GameMessageListContainerView", "setData", "(Lcom/tencent/mm/plugin/game/model/GameMessage;Ljava/util/LinkedList;IILcom/tencent/mm/algorithm/LRUMap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i27++;
            z17 = z16;
            i26 = R.dimen.f36380f;
        }
    }
}
