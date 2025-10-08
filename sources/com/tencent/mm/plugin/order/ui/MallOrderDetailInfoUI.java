package com.tencent.mm.plugin.order.ui;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckedTextView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import ao.b;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.plugin.order.model.ProductSectionItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.h;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import rg0.j1;
import s20.e;
import s20.f;
import tw4.a;
import tw4.e1;
import ud3.c;
import ud3.l;
import ud3.n;
import ud3.p;
import ud3.q;
import ud3.r;
import wd3.g;
import wd3.i;
import yd3.d;
import yy0.w0;

@a(3)
/* loaded from: classes10.dex */
public class MallOrderDetailInfoUI extends WalletBaseUI implements e {
    public static final /* synthetic */ int C = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f144026e;

    /* renamed from: g, reason: collision with root package name */
    public ListView f144028g;

    /* renamed from: h, reason: collision with root package name */
    public i f144029h;

    /* renamed from: m, reason: collision with root package name */
    public View f144031m;

    /* renamed from: n, reason: collision with root package name */
    public View f144032n;

    /* renamed from: o, reason: collision with root package name */
    public View f144033o;

    /* renamed from: p, reason: collision with root package name */
    public View f144034p;

    /* renamed from: q, reason: collision with root package name */
    public View f144035q;

    /* renamed from: r, reason: collision with root package name */
    public View f144036r;

    /* renamed from: s, reason: collision with root package name */
    public View f144037s;

    /* renamed from: y, reason: collision with root package name */
    public CheckedTextView f144043y;

    /* renamed from: z, reason: collision with root package name */
    public CheckedTextView f144044z;

    /* renamed from: f, reason: collision with root package name */
    public final List f144027f = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.order.model.a f144030i = null;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap f144038t = new HashMap();

    /* renamed from: u, reason: collision with root package name */
    public boolean f144039u = false;

    /* renamed from: v, reason: collision with root package name */
    public String f144040v = "";

    /* renamed from: w, reason: collision with root package name */
    public boolean f144041w = false;

    /* renamed from: x, reason: collision with root package name */
    public int f144042x = 0;
    public final View.OnClickListener A = new wd3.a(this);
    public final View.OnClickListener B = new g(this);

    public static void L6(MallOrderDetailInfoUI mallOrderDetailInfoUI, String str) {
        d.d(Boolean.valueOf(mallOrderDetailInfoUI.f144039u), mallOrderDetailInfoUI.f144030i.f144024g, mallOrderDetailInfoUI.f144040v, str, "");
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        ImageView imageView = (ImageView) this.f144038t.get(str);
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }

    public final void M6() {
        if (this.f144041w || this.f144042x == 0) {
            return;
        }
        j1.i();
        j1.n().f345592b.g(new l(this.f144040v, "", this.f144042x));
        this.f144041w = true;
    }

    public void N6() throws Throwable {
        List list;
        if (this.f144030i == null) {
            return;
        }
        ((r20.e) ((f) n0.c(f.class))).aa(this);
        this.f144038t.clear();
        c cVar = this.f144030i.f144019b;
        if (cVar != null) {
            String str = cVar.f372416a;
            if (!TextUtils.isEmpty(cVar.f372420e)) {
                str = str + "\uff1a" + cVar.f372420e;
            }
            if (this.f144039u) {
                View view = this.f144031m;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f144032n;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((TextView) this.f144032n.findViewById(R.id.kkx)).setText(str);
                ((TextView) this.f144032n.findViewById(R.id.kkw)).setText(r1.p(this.f144030i.f144025h));
                if (TextUtils.isEmpty(cVar.f372418c) || !r1.T(cVar.f372418c)) {
                    ImageView imageView = (ImageView) this.f144032n.findViewById(R.id.kl6);
                    Bitmap bitmapDecodeResource = b.decodeResource(getResources(), R.raw.mall_order_trade_state_icon, null);
                    if (bitmapDecodeResource != null) {
                        imageView.setImageBitmap(x.o0(bitmapDecodeResource, false, 96.0f));
                    }
                } else {
                    O6((ImageView) this.f144032n.findViewById(R.id.kl6), cVar.f372418c);
                }
            } else {
                View view3 = this.f144032n;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f144031m;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((TextView) this.f144031m.findViewById(R.id.kkx)).setText(str);
                ((TextView) this.f144031m.findViewById(R.id.kkw)).setText(r1.p(this.f144030i.f144025h));
                if (TextUtils.isEmpty(cVar.f372418c) || !r1.T(cVar.f372418c)) {
                    ImageView imageView2 = (ImageView) this.f144031m.findViewById(R.id.kl6);
                    Bitmap bitmapDecodeResource2 = b.decodeResource(getResources(), R.raw.mall_order_trade_state_icon, null);
                    if (bitmapDecodeResource2 != null) {
                        imageView2.setImageBitmap(x.o0(bitmapDecodeResource2, false, 96.0f));
                    }
                } else {
                    O6((ImageView) this.f144031m.findViewById(R.id.kl6), cVar.f372418c);
                }
            }
        } else {
            View view5 = this.f144031m;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f144032n;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshStatusUI", "(Lcom/tencent/mm/plugin/order/model/MallOrderDetailObject$StatusSection;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ArrayList arrayList7 = this.f144030i.f144020c;
        if (arrayList7 == null || arrayList7.size() == 0) {
            View view7 = this.f144035q;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view7, arrayList8.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = this.f144036r;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view8, arrayList9.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = this.f144037s;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(view9, arrayList10.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (arrayList7.size() == 1) {
            View view10 = this.f144037s;
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(view10, arrayList11.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ProductSectionItem productSectionItem = (ProductSectionItem) arrayList7.get(0);
            if (TextUtils.isEmpty(productSectionItem.f144008d)) {
                View view11 = this.f144036r;
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add(8);
                Collections.reverse(arrayList12);
                ie0.a.d(view11, arrayList12.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view11.setVisibility(((Integer) arrayList12.get(0)).intValue());
                ie0.a.f(view11, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view12 = this.f144035q;
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(0);
                Collections.reverse(arrayList13);
                ie0.a.d(view12, arrayList13.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view12.setVisibility(((Integer) arrayList13.get(0)).intValue());
                ie0.a.f(view12, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((TextView) this.f144035q.findViewById(R.id.hj6)).setText(productSectionItem.f144009e);
                if (TextUtils.isEmpty(productSectionItem.f144013i)) {
                    Rect rect = new Rect();
                    rect.set(this.f144035q.findViewById(R.id.f41833hj5).getPaddingLeft(), this.f144035q.findViewById(R.id.f41833hj5).getPaddingTop(), this.f144035q.findViewById(R.id.f41833hj5).getPaddingRight(), this.f144035q.findViewById(R.id.f41833hj5).getPaddingBottom());
                    this.f144035q.findViewById(R.id.f41833hj5).setBackgroundResource(R.drawable.bfj);
                    this.f144035q.findViewById(R.id.f41833hj5).setPadding(rect.left, rect.top, rect.right, rect.bottom);
                } else {
                    ((TextView) this.f144035q.findViewById(R.id.hj6)).setTextColor(getResources().getColor(R.color.f36209xw));
                }
            } else {
                View view13 = this.f144035q;
                ArrayList arrayList14 = new ArrayList();
                arrayList14.add(8);
                Collections.reverse(arrayList14);
                ie0.a.d(view13, arrayList14.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view13.setVisibility(((Integer) arrayList14.get(0)).intValue());
                ie0.a.f(view13, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view14 = this.f144036r;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(0);
                Collections.reverse(arrayList15);
                ie0.a.d(view14, arrayList15.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view14.setVisibility(((Integer) arrayList15.get(0)).intValue());
                ie0.a.f(view14, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((TextView) this.f144036r.findViewById(R.id.hj6)).setText(productSectionItem.f144009e);
                ((TextView) this.f144036r.findViewById(R.id.hj8)).setText(productSectionItem.f144012h);
                ((TextView) this.f144036r.findViewById(R.id.f41832hj4)).setText("+" + productSectionItem.f144011g);
                ((TextView) this.f144036r.findViewById(R.id.f41831hj3)).setText(ProductSectionItem.Skus.a(productSectionItem.f144010f));
                if (!TextUtils.isEmpty(productSectionItem.f144008d)) {
                    O6((ImageView) this.f144036r.findViewById(R.id.hj7), productSectionItem.f144008d);
                }
            }
        } else {
            View view15 = this.f144035q;
            ArrayList arrayList16 = new ArrayList();
            arrayList16.add(8);
            Collections.reverse(arrayList16);
            ie0.a.d(view15, arrayList16.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view15.setVisibility(((Integer) arrayList16.get(0)).intValue());
            ie0.a.f(view15, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view16 = this.f144036r;
            ArrayList arrayList17 = new ArrayList();
            arrayList17.add(8);
            Collections.reverse(arrayList17);
            ie0.a.d(view16, arrayList17.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view16.setVisibility(((Integer) arrayList17.get(0)).intValue());
            ie0.a.f(view16, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view17 = this.f144037s;
            ArrayList arrayList18 = new ArrayList();
            arrayList18.add(0);
            Collections.reverse(arrayList18);
            ie0.a.d(view17, arrayList18.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view17.setVisibility(((Integer) arrayList18.get(0)).intValue());
            ie0.a.f(view17, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (arrayList7.size() == 2) {
                Q6(this.f144037s.findViewById(R.id.kla), (ProductSectionItem) arrayList7.get(0));
                Q6(this.f144037s.findViewById(R.id.klb), (ProductSectionItem) arrayList7.get(1));
                View viewFindViewById = this.f144037s.findViewById(R.id.klc);
                ArrayList arrayList19 = new ArrayList();
                arrayList19.add(8);
                Collections.reverse(arrayList19);
                ie0.a.d(viewFindViewById, arrayList19.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList19.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById2 = this.f144037s.findViewById(R.id.kld);
                ArrayList arrayList20 = new ArrayList();
                arrayList20.add(8);
                Collections.reverse(arrayList20);
                ie0.a.d(viewFindViewById2, arrayList20.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList20.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (arrayList7.size() == 3) {
                Q6(this.f144037s.findViewById(R.id.kla), (ProductSectionItem) arrayList7.get(0));
                Q6(this.f144037s.findViewById(R.id.klb), (ProductSectionItem) arrayList7.get(1));
                Q6(this.f144037s.findViewById(R.id.klc), (ProductSectionItem) arrayList7.get(2));
                View viewFindViewById3 = this.f144037s.findViewById(R.id.kld);
                ArrayList arrayList21 = new ArrayList();
                arrayList21.add(8);
                Collections.reverse(arrayList21);
                ie0.a.d(viewFindViewById3, arrayList21.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList21.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshProductUI", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (arrayList7.size() >= 4) {
                Q6(this.f144037s.findViewById(R.id.kla), (ProductSectionItem) arrayList7.get(0));
                Q6(this.f144037s.findViewById(R.id.klb), (ProductSectionItem) arrayList7.get(1));
                Q6(this.f144037s.findViewById(R.id.klc), (ProductSectionItem) arrayList7.get(2));
                Q6(this.f144037s.findViewById(R.id.kld), (ProductSectionItem) arrayList7.get(3));
            }
        }
        MallTransactionObject mallTransactionObject = this.f144030i.f144018a;
        if (mallTransactionObject != null) {
            View view18 = this.f144033o;
            ArrayList arrayList22 = new ArrayList();
            arrayList22.add(0);
            Collections.reverse(arrayList22);
            ie0.a.d(view18, arrayList22.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshTransactionUI", "(Lcom/tencent/mm/plugin/order/model/MallTransactionObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view18.setVisibility(((Integer) arrayList22.get(0)).intValue());
            ie0.a.f(view18, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshTransactionUI", "(Lcom/tencent/mm/plugin/order/model/MallTransactionObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) findViewById(R.id.klq)).setText(r1.n(mallTransactionObject.f143992q, mallTransactionObject.B));
            com.tencent.mm.plugin.order.model.a aVar = this.f144030i;
            if (aVar != null && (list = aVar.f144021d) != null && ((ArrayList) list).size() >= 1) {
                P6(this.f144034p, (ud3.b) ((ArrayList) this.f144030i.f144021d).get(0));
            }
        } else {
            View view19 = this.f144033o;
            ArrayList arrayList23 = new ArrayList();
            arrayList23.add(8);
            Collections.reverse(arrayList23);
            ie0.a.d(view19, arrayList23.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshTransactionUI", "(Lcom/tencent/mm/plugin/order/model/MallTransactionObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view19.setVisibility(((Integer) arrayList23.get(0)).intValue());
            ie0.a.f(view19, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshTransactionUI", "(Lcom/tencent/mm/plugin/order/model/MallTransactionObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        List list2 = this.f144030i.f144021d;
        if (list2 != null) {
            ((ArrayList) this.f144027f).addAll(list2);
            this.f144029h.notifyDataSetChanged();
        }
        View viewFindViewById4 = findViewById(R.id.j_9);
        ArrayList arrayList24 = new ArrayList();
        arrayList24.add(0);
        Collections.reverse(arrayList24);
        ie0.a.d(viewFindViewById4, arrayList24.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList24.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.order.model.a aVar2 = this.f144030i;
        if (aVar2 != null && TextUtils.isEmpty(aVar2.f144023f) && TextUtils.isEmpty(this.f144030i.f144024g)) {
            View viewFindViewById5 = findViewById(R.id.j_9);
            ArrayList arrayList25 = new ArrayList();
            arrayList25.add(8);
            Collections.reverse(arrayList25);
            ie0.a.d(viewFindViewById5, arrayList25.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList25.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            com.tencent.mm.plugin.order.model.a aVar3 = this.f144030i;
            if (aVar3 == null || TextUtils.isEmpty(aVar3.f144023f) || !TextUtils.isEmpty(this.f144030i.f144024g)) {
                com.tencent.mm.plugin.order.model.a aVar4 = this.f144030i;
                if (aVar4 != null && TextUtils.isEmpty(aVar4.f144023f) && !TextUtils.isEmpty(this.f144030i.f144024g)) {
                    View viewFindViewById6 = findViewById(R.id.h1b);
                    ArrayList arrayList26 = new ArrayList();
                    arrayList26.add(8);
                    Collections.reverse(arrayList26);
                    ie0.a.d(viewFindViewById6, arrayList26.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById6.setVisibility(((Integer) arrayList26.get(0)).intValue());
                    ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View viewFindViewById7 = findViewById(R.id.pr6);
                    ArrayList arrayList27 = new ArrayList();
                    arrayList27.add(8);
                    Collections.reverse(arrayList27);
                    ie0.a.d(viewFindViewById7, arrayList27.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById7.setVisibility(((Integer) arrayList27.get(0)).intValue());
                    ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    TextView textView = (TextView) findViewById(R.id.pr7);
                    textView.setVisibility(0);
                    textView.setGravity(3);
                }
            } else {
                View viewFindViewById8 = findViewById(R.id.pr7);
                ArrayList arrayList28 = new ArrayList();
                arrayList28.add(8);
                Collections.reverse(arrayList28);
                ie0.a.d(viewFindViewById8, arrayList28.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById8.setVisibility(((Integer) arrayList28.get(0)).intValue());
                ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById9 = findViewById(R.id.pr6);
                ArrayList arrayList29 = new ArrayList();
                arrayList29.add(8);
                Collections.reverse(arrayList29);
                ie0.a.d(viewFindViewById9, arrayList29.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById9.setVisibility(((Integer) arrayList29.get(0)).intValue());
                ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView2 = (TextView) findViewById(R.id.h1b);
                textView2.setVisibility(0);
                textView2.setGravity(3);
            }
        }
        com.tencent.mm.plugin.order.model.a aVar5 = this.f144030i;
        if (aVar5 == null || TextUtils.isEmpty(aVar5.f144022e)) {
            return;
        }
        addIconOptionMenu(0, R.raw.icons_outlined_more, new wd3.d(this));
    }

    public final void O6(ImageView imageView, String str) {
        if (imageView == null || TextUtils.isEmpty(str) || !r1.T(str)) {
            return;
        }
        f fVar = (f) n0.c(f.class);
        yd3.c cVar = new yd3.c(str);
        ((r20.e) fVar).getClass();
        imageView.setImageBitmap(w0.d(cVar));
        this.f144038t.put(str, imageView);
    }

    public final void P6(View view, ud3.b bVar) {
        if (bVar == null) {
            return;
        }
        Rect rect = new Rect();
        rect.left = view.getPaddingLeft();
        rect.right = view.getPaddingRight();
        rect.top = view.getPaddingTop();
        rect.bottom = view.getPaddingBottom();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (bVar.f372414d) {
            view.setBackgroundResource(R.drawable.f38748ap3);
        } else {
            view.setBackgroundResource(R.drawable.bfj);
        }
        view.setLayoutParams(layoutParams);
        view.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final void Q6(View view, ProductSectionItem productSectionItem) {
        if (view == null || productSectionItem == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "setProductIconText", "(Landroid/view/View;Lcom/tencent/mm/plugin/order/model/ProductSectionItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "setProductIconText", "(Landroid/view/View;Lcom/tencent/mm/plugin/order/model/ProductSectionItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = (TextView) view.findViewById(R.id.hj6);
        if (textView != null) {
            textView.setText(productSectionItem.f144009e);
        }
        if (TextUtils.isEmpty(productSectionItem.f144008d)) {
            return;
        }
        O6((ImageView) view.findViewById(R.id.hj7), productSectionItem.f144008d);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void cleanUiData(int i16) {
        finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        M6();
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bwg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        if (this.f144039u) {
            r rVarA = sd3.f.aa().da().a(this.f144040v);
            int iO = -1;
            if (rVarA != null && !TextUtils.isEmpty(rVarA.f372464b) && d.a(rVarA.f372464b)) {
                iO = x8.O(rVarA.f372464b, 0);
            }
            if (iO == 2) {
                setMMTitle(R.string.gre);
            } else if (iO == 1) {
                setMMTitle(R.string.grf);
            }
        } else {
            setMMTitle(R.string.grg);
        }
        this.f144031m = findViewById(R.id.kkv);
        this.f144032n = findViewById(R.id.kku);
        this.f144036r = findViewById(R.id.kl_);
        this.f144037s = findViewById(R.id.kl8);
        this.f144035q = findViewById(R.id.kl9);
        this.f144033o = findViewById(R.id.klp);
        this.f144034p = findViewById(R.id.klo);
        View view = this.f144031m;
        View.OnClickListener onClickListener = this.A;
        view.setOnClickListener(onClickListener);
        this.f144037s.setOnClickListener(onClickListener);
        this.f144036r.setOnClickListener(onClickListener);
        this.f144035q.setOnClickListener(onClickListener);
        this.f144033o.setOnClickListener(onClickListener);
        findViewById(R.id.kkq).setOnClickListener(onClickListener);
        findViewById(R.id.h1b).setOnClickListener(onClickListener);
        findViewById(R.id.pr7).setOnClickListener(onClickListener);
        this.f144028g = (ListView) findViewById(R.id.kkp);
        i iVar = new i(this, null);
        this.f144029h = iVar;
        this.f144028g.setAdapter((ListAdapter) iVar);
        this.f144029h.notifyDataSetChanged();
        this.f144028g.setOnItemClickListener(new wd3.f(this));
        N6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        r rVarA;
        super.onCreate(bundle);
        h hVarG = com.tencent.mm.wallet_core.a.g(this);
        if (hVarG != null && (hVarG instanceof sd3.e)) {
            String string = getInput().getString("key_trans_id");
            this.f144040v = string;
            com.tencent.mm.plugin.order.model.a aVar = null;
            if (string != null && !sd3.f.aa().da().c(string)) {
                this.f144039u = false;
                doSceneProgress(new n(string, null, -1));
            } else if (sd3.f.aa().da().c(string)) {
                this.f144039u = true;
                ud3.h hVarDa = sd3.f.aa().da();
                hVarDa.getClass();
                if (!TextUtils.isEmpty(string) && (rVarA = hVarDa.a(string)) != null) {
                    aVar = new com.tencent.mm.plugin.order.model.a();
                    c cVar = new c();
                    cVar.f372416a = rVarA.f372467e;
                    if (TextUtils.isEmpty(rVarA.f372465c) || !d.a(rVarA.f372465c)) {
                        cVar.f372417b = (int) (System.currentTimeMillis() / 1000);
                    } else {
                        cVar.f372417b = x8.O(rVarA.f372465c, 0);
                    }
                    cVar.f372418c = rVarA.f372466d;
                    cVar.f372419d = rVarA.f372469g;
                    cVar.f372420e = rVarA.f372468f;
                    aVar.f144019b = cVar;
                    List list = rVarA.f372472j;
                    if (list != null) {
                        ArrayList arrayList = (ArrayList) list;
                        if (arrayList.size() > 0) {
                            aVar.f144021d = new ArrayList();
                            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                p pVar = (p) arrayList.get(i16);
                                ud3.b bVar = new ud3.b();
                                bVar.f372411a = pVar.f372458a;
                                bVar.f372412b = "";
                                bVar.f372413c = pVar.f372459b;
                                bVar.f372414d = false;
                                ((ArrayList) aVar.f144021d).add(bVar);
                            }
                        }
                    }
                    List list2 = rVarA.f372473k;
                    if (list2 != null) {
                        ArrayList arrayList2 = (ArrayList) list2;
                        if (arrayList2.size() > 0) {
                            if (aVar.f144021d == null) {
                                aVar.f144021d = new ArrayList();
                            }
                            for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                                q qVar = (q) arrayList2.get(i17);
                                ud3.b bVar2 = new ud3.b();
                                bVar2.f372411a = qVar.f372460a;
                                bVar2.f372412b = qVar.f372461b;
                                bVar2.f372413c = qVar.f372462c;
                                bVar2.f372414d = false;
                                if (i17 == 0) {
                                    bVar2.f372414d = true;
                                }
                                ((ArrayList) aVar.f144021d).add(bVar2);
                            }
                        }
                    }
                    aVar.f144023f = rVarA.f372471i;
                    aVar.f144024g = rVarA.f372470h;
                    if (TextUtils.isEmpty(rVarA.f372465c) || !d.a(rVarA.f372465c)) {
                        aVar.f144025h = (int) (System.currentTimeMillis() / 1000);
                    } else {
                        aVar.f144025h = x8.O(rVarA.f372465c, 0);
                    }
                }
                this.f144030i = aVar;
                if (aVar == null) {
                    e1.m(getContext(), R.string.ks_, 0, new wd3.h(this));
                }
            } else {
                m2.s("MicroMsg.MallOrderDetailInfoUI", "mOrders info is Illegal!", null);
                e1.m(getContext(), R.string.ks_, 0, new wd3.h(this));
            }
        }
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        M6();
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        if (!(com.tencent.mm.wallet_core.a.g(this) instanceof sd3.e)) {
            return true;
        }
        com.tencent.mm.wallet_core.a.a(this);
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Throwable {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        if (!(n1Var instanceof n)) {
            return true;
        }
        com.tencent.mm.plugin.order.model.a aVar = ((n) n1Var).f372437d;
        Objects.toString(aVar);
        if (aVar == null) {
            return true;
        }
        this.f144030i = aVar;
        N6();
        return true;
    }
}
