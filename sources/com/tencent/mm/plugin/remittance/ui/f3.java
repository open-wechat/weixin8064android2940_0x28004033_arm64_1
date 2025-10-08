package com.tencent.mm.plugin.remittance.ui;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.wj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import wq4.bp3;
import wq4.bs4;
import wq4.g86;
import wq4.gc0;
import wq4.ih5;
import wq4.ko;
import wq4.z76;

/* loaded from: classes10.dex */
public final class f3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: r, reason: collision with root package name */
    public static final j2 f148392r = new j2(null);

    /* renamed from: s, reason: collision with root package name */
    public static final Map f148393s = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Context f148394d;

    /* renamed from: e, reason: collision with root package name */
    public List f148395e;

    /* renamed from: f, reason: collision with root package name */
    public h2 f148396f;

    /* renamed from: g, reason: collision with root package name */
    public i2 f148397g;

    /* renamed from: h, reason: collision with root package name */
    public k2 f148398h;

    /* renamed from: i, reason: collision with root package name */
    public int f148399i;

    /* renamed from: m, reason: collision with root package name */
    public int f148400m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f148401n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f148402o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.plugin.remittance.model.g1 f148403p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f148404q;

    public f3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f148394d = context;
    }

    public static final void v(f3 f3Var, int i16, String str) {
        f3Var.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "clickid is null ignore set", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "set click to " + i16 + " , " + str, null);
        f148393s.put(String.valueOf(i16), str);
    }

    public final int A(com.tencent.mm.plugin.remittance.model.z0 z0Var, long j16) {
        ArrayList arrayList;
        com.tencent.mm.plugin.remittance.model.d1 d1Var = z0Var.f147768s;
        if (((d1Var == null || (arrayList = d1Var.f147498d) == null) ? 0 : arrayList.size()) <= 1) {
            return 0;
        }
        Iterator it = z0Var.f147768s.f147498d.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            int i17 = i16 + 1;
            if (((com.tencent.mm.plugin.remittance.model.c1) it.next()).f147490a == j16) {
                return i16;
            }
            i16 = i17;
        }
        return 0;
    }

    public final Drawable C(float f16, float f17, long j16, long j17) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor((int) j17);
        gradientDrawable.setCornerRadii(new float[]{f16, f16, f16, f16, f17, f17, f17, f17});
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor((int) j16);
        gradientDrawable2.setCornerRadii(new float[]{f16, f16, f16, f16, f17, f17, f17, f17});
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[0], gradientDrawable2);
        return stateListDrawable;
    }

    public final com.tencent.mm.plugin.remittance.model.z0 F(int i16) {
        com.tencent.mm.plugin.remittance.model.g1 g1Var = this.f148403p;
        if (g1Var != null) {
            kotlin.jvm.internal.o.d(g1Var);
            if (g1Var.D != null) {
                com.tencent.mm.plugin.remittance.model.g1 g1Var2 = this.f148403p;
                kotlin.jvm.internal.o.d(g1Var2);
                Iterator it = g1Var2.D.f147736e.iterator();
                int i17 = 0;
                while (it.hasNext()) {
                    com.tencent.mm.plugin.remittance.model.a1 a1Var = (com.tencent.mm.plugin.remittance.model.a1) it.next();
                    if (a1Var != null && !com.tencent.mm.sdk.platformtools.x8.L0(a1Var.f147477a)) {
                        Iterator it5 = a1Var.f147477a.iterator();
                        while (it5.hasNext()) {
                            Integer num = (Integer) it5.next();
                            if (i16 == i17) {
                                kotlin.jvm.internal.o.d(num);
                                int iIntValue = num.intValue();
                                com.tencent.mm.plugin.remittance.model.g1 g1Var3 = this.f148403p;
                                if (g1Var3 == null || g1Var3.D == null) {
                                    return null;
                                }
                                com.tencent.mm.plugin.remittance.model.g1 g1Var4 = this.f148403p;
                                kotlin.jvm.internal.o.d(g1Var4);
                                Iterator it6 = g1Var4.D.f147735d.iterator();
                                while (it6.hasNext()) {
                                    com.tencent.mm.plugin.remittance.model.z0 z0Var = (com.tencent.mm.plugin.remittance.model.z0) it6.next();
                                    if (z0Var.f147750a == iIntValue) {
                                        return z0Var;
                                    }
                                }
                                return null;
                            }
                            i17++;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean, int] */
    @Override // androidx.recyclerview.widget.c2
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(l2 viewHolder, int i16) throws Throwable {
        com.tencent.mm.plugin.remittance.model.z0 z0Var;
        View view;
        String recv_channel_logo;
        TextView textView;
        ?? r56;
        long j16;
        ArrayList arrayList;
        ArrayList arrayList2;
        com.tencent.mm.plugin.remittance.model.x0 x0Var;
        g86 g86Var;
        com.tencent.mm.plugin.remittance.model.z0 z0Var2;
        View view2;
        long j17;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        List list = this.f148395e;
        if (list == null || i16 < 0 || i16 >= ((ArrayList) list).size()) {
            return;
        }
        boolean zL = L();
        int size = 0;
        Context context = this.f148394d;
        View view3 = viewHolder.f148480d;
        if (zL) {
            com.tencent.mm.plugin.remittance.model.z0 z0VarF = F(i16);
            if (z0VarF == null) {
                return;
            }
            gc0 gc0Var = z0VarF.f147766q;
            long jX = gc0Var != null ? com.tencent.mm.wallet_core.ui.r1.x(gc0Var) : context.getResources().getColor(com.tencent.mm.R.color.f35331b);
            long color = context.getResources().getColor(com.tencent.mm.R.color.f35600gi);
            int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
            ViewGroup.LayoutParams layoutParams = viewHolder.f148494u.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, com.tencent.mm.R.id.llh);
            layoutParams2.rightMargin = 0;
            layoutParams2.leftMargin = is4.a.b(context, 48);
            com.tencent.mm.plugin.remittance.model.g1 g1Var = this.f148403p;
            kotlin.jvm.internal.o.d(g1Var);
            Iterator it = g1Var.D.f147736e.iterator();
            char c16 = 6;
            while (it.hasNext()) {
                com.tencent.mm.plugin.remittance.model.a1 a1Var = (com.tencent.mm.plugin.remittance.model.a1) it.next();
                if (a1Var == null || com.tencent.mm.sdk.platformtools.x8.L0(a1Var.f147477a)) {
                    j17 = color;
                } else {
                    Iterator it5 = a1Var.f147477a.iterator();
                    int i17 = 0;
                    while (it5.hasNext()) {
                        int i18 = i17 + 1;
                        long j18 = color;
                        if (a1Var.f147477a.size() == 1) {
                            if (i16 == i17 + size) {
                                c16 = 5;
                            }
                        } else if (i16 == size) {
                            c16 = 3;
                        } else if (i16 == (a1Var.f147477a.size() - 1) + size) {
                            c16 = 4;
                        }
                        i17 = i18;
                        color = j18;
                    }
                    j17 = color;
                    size += a1Var.f147477a.size();
                }
                color = j17;
            }
            long j19 = color;
            if (c16 == 3) {
                View view4 = view3;
                z0Var2 = z0VarF;
                if (i16 != 0) {
                    wj.e(view4, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8));
                }
                view4.setBackground(C(iB, 0.0f, jX, j19));
                View view5 = viewHolder.f148494u;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2 = view4;
            } else if (c16 == 4) {
                View view6 = view3;
                z0Var2 = z0VarF;
                view6.setBackground(C(0.0f, iB, jX, j19));
                View view7 = viewHolder.f148494u;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view7, arrayList4.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2 = view6;
            } else if (c16 == 5) {
                View view8 = view3;
                z0Var2 = z0VarF;
                if (i16 != 0) {
                    wj.e(view8, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8));
                }
                float f16 = iB;
                view8.setBackground(C(f16, f16, jX, j19));
                View view9 = viewHolder.f148494u;
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view9, arrayList5.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2 = view8;
            } else if (c16 != 6) {
                view2 = view3;
                z0Var2 = z0VarF;
            } else {
                View view10 = view3;
                z0Var2 = z0VarF;
                view10.setBackground(C(0.0f, 0.0f, jX, j19));
                View view11 = viewHolder.f148494u;
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view11, arrayList6.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view11.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view11, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2 = view10;
            }
            int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 16);
            viewHolder.f148481e.setPadding(iB2, iB2, iB2, iB2);
            z0Var = z0Var2;
            view = view2;
        } else {
            View view12 = view3;
            List list2 = this.f148395e;
            kotlin.jvm.internal.o.d(list2);
            z0Var = (com.tencent.mm.plugin.remittance.model.z0) ((ArrayList) list2).get(i16);
            List list3 = this.f148395e;
            kotlin.jvm.internal.o.d(list3);
            if (i16 == ((ArrayList) list3).size() - 1) {
                View view13 = viewHolder.f148494u;
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(view13, arrayList7.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view13.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view13, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view = view12;
            } else {
                View view14 = viewHolder.f148494u;
                ArrayList arrayList8 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(view14, arrayList8.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view14.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view14, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view = view12;
            }
        }
        View view15 = viewHolder.f148480d;
        ArrayList arrayList9 = new ArrayList();
        ThreadLocal threadLocal7 = je0.c.f279565a;
        arrayList9.add(0);
        Collections.reverse(arrayList9);
        ie0.a.d(view15, arrayList9.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view15.setVisibility(((Integer) arrayList9.get(0)).intValue());
        ie0.a.f(view15, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        StringBuilder sb6 = new StringBuilder("itemInfo name\uff1a");
        sb6.append(z0Var.f147751b);
        sb6.append("\uff0c type: ");
        sb6.append(z0Var.f147750a);
        sb6.append(", state\uff1a");
        sb6.append(z0Var.f147755f);
        sb6.append(", chooseSetting\uff1a");
        j2 j2Var = f148392r;
        sb6.append(j2Var.a().getInt(String.valueOf(z0Var.f147750a), 0));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", sb6.toString(), null);
        CdnImageView cdnImageView = viewHolder.f148482f;
        cdnImageView.setRoundCorner(true);
        cdnImageView.setRoundCornerRate(0.5f);
        if (!oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(z0Var.f147754e)) {
            recv_channel_logo = z0Var.f147753d;
            kotlin.jvm.internal.o.f(recv_channel_logo, "recv_channel_logo");
        } else {
            recv_channel_logo = z0Var.f147754e;
            kotlin.jvm.internal.o.f(recv_channel_logo, "recv_channel_logo_darkmode");
        }
        int iB3 = is4.a.b(context, 24);
        cdnImageView.setUseSdcardCache(true);
        cdnImageView.b(recv_channel_logo, iB3, iB3, -1);
        String str = z0Var.f147751b;
        TextView textView2 = viewHolder.f148484h;
        textView2.setText(str);
        TextView textView3 = viewHolder.f148487n;
        textView3.setVisibility(8);
        viewHolder.f148488o.setVisibility(8);
        if (z0Var.f147760k != null) {
            if (!w(z0Var.f147750a) || (x0Var = z0Var.f147760k) == null || (g86Var = x0Var.f147744c) == null) {
                com.tencent.mm.plugin.remittance.model.x0 x0Var2 = z0Var.f147760k;
                I(viewHolder, z0Var, x0Var2.f147742a, x0Var2.f147743b);
            } else {
                I(viewHolder, z0Var, g86Var, x0Var.f147745d);
            }
        }
        if (L()) {
            com.tencent.mm.plugin.remittance.model.d1 d1Var = z0Var.f147768s;
            if (((d1Var == null || (arrayList2 = d1Var.f147498d) == null) ? 0 : arrayList2.size()) <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "getDefaultSelectedSubChannelId: sub channel list is empty", null);
                textView = textView3;
                j16 = 0;
            } else {
                com.tencent.mm.plugin.remittance.model.d1 d1Var2 = z0Var.f147768s;
                j16 = d1Var2.f147496b;
                Iterator it6 = d1Var2.f147498d.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        textView = textView3;
                        if (((com.tencent.mm.plugin.remittance.model.c1) it6.next()).f147490a == j16) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "getDefaultSelectedSubChannelId: default id from server is available return=" + j16, null);
                            break;
                        }
                        textView3 = textView;
                    } else {
                        textView = textView3;
                        long j26 = j2Var.a().getLong("TRANS_SELECTED_SHOP_" + z0Var.f147750a, 0L);
                        if (j26 != 0) {
                            Iterator it7 = z0Var.f147768s.f147498d.iterator();
                            while (true) {
                                if (!it7.hasNext()) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "getDefaultSelectedSubChannelId: cache id is unavailable, return first id, id=" + ((com.tencent.mm.plugin.remittance.model.c1) z0Var.f147768s.f147498d.get(0)).f147490a, null);
                                    j26 = ((com.tencent.mm.plugin.remittance.model.c1) z0Var.f147768s.f147498d.get(0)).f147490a;
                                    break;
                                }
                                if (((com.tencent.mm.plugin.remittance.model.c1) it7.next()).f147490a == j26) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "getDefaultSelectedSubChannelId: cache id is available, return=" + j26, null);
                                    break;
                                }
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "getDefaultSelectedSubChannelId: cache id is 0L, return first id, id=" + ((com.tencent.mm.plugin.remittance.model.c1) z0Var.f147768s.f147498d.get(0)).f147490a, null);
                            j26 = ((com.tencent.mm.plugin.remittance.model.c1) z0Var.f147768s.f147498d.get(0)).f147490a;
                        }
                        j16 = j26;
                    }
                }
            }
            j2Var.a().putLong("TRANS_SELECTED_SHOP_" + z0Var.f147750a, j16);
            k2 k2Var = this.f148398h;
            if (k2Var != null) {
                ((HashMap) ((p5) k2Var).f148578a.O1).put(Integer.valueOf(z0Var.f147750a), Long.valueOf(j16));
            }
            if (z0Var.f147755f == 1) {
                com.tencent.mm.plugin.remittance.model.d1 d1Var3 = z0Var.f147768s;
                if (((d1Var3 == null || (arrayList = d1Var3.f147498d) == null) ? 0 : arrayList.size()) > 1 && j16 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "showing sub channel, type: " + z0Var.f147750a + ", defaultSubChannelId: " + j16, null);
                    if (!this.f148402o) {
                        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia("wxalite5902f97ca32a59d74355fc2e32843e79@pay", new w2(this));
                    }
                    int iA = A(z0Var, j16);
                    LinearLayout linearLayout = viewHolder.f148491r;
                    linearLayout.setVisibility(0);
                    K(viewHolder, z0Var.f147768s.f147495a + ((com.tencent.mm.plugin.remittance.model.c1) z0Var.f147768s.f147498d.get(iA)).f147491b);
                    linearLayout.setOnClickListener(new r2(z0Var, this, viewHolder));
                }
            }
        } else {
            textView = textView3;
        }
        TextView textView4 = viewHolder.f148486m;
        textView4.setVisibility(8);
        if (z0Var.f147761l != null) {
            textView4.setVisibility(0);
            ih5 ih5Var = new ih5();
            g86 g86Var2 = z0Var.f147761l;
            ih5Var.f401588e = g86Var2;
            if (g86Var2.f399719d.size() > 0) {
                z76 z76Var = (z76) z0Var.f147761l.f399719d.get(0);
                ih5Var.f401590g = z76Var.f415813p;
                if (z76Var.f415812o != null) {
                    bs4 bs4Var = new bs4();
                    bs4Var.f395899d = 1.0f;
                    bs4Var.f395901f = 4.0f;
                    bs4Var.f395900e = 1.0f;
                    bs4Var.f395902g = 4.0f;
                    ih5Var.f401589f = bs4Var;
                    ih5Var.f401592i = z76Var.f415812o;
                } else {
                    gc0 gc0Var2 = new gc0();
                    gc0Var2.f399786d = 0L;
                    gc0Var2.f399787e = 0L;
                    ih5Var.f401592i = gc0Var2;
                }
            }
            com.tencent.mm.plugin.wallet_core.utils.y1.i(textView4, ih5Var);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27731, 1, Integer.valueOf(z0Var.f147750a));
        int i19 = z0Var.f147755f;
        LinearLayout linearLayout2 = viewHolder.f148483g;
        WeImageView weImageView = viewHolder.f148489p;
        TextView textView5 = viewHolder.f148490q;
        if (i19 == 1) {
            cdnImageView.setAlpha(1.0f);
            textView2.setTextColor(context.getResources().getColor(com.tencent.mm.R.color.FG_0));
            textView5.setVisibility(8);
            if (z0Var.f147750a == this.f148399i) {
                weImageView.setVisibility(0);
                weImageView.post(new s2(this, viewHolder, viewHolder));
            } else {
                weImageView.setVisibility(8);
                M(linearLayout2, 0);
            }
            y(viewHolder, z0Var);
            if (!L()) {
                view.setBackgroundResource(com.tencent.mm.R.drawable.b_s);
            }
            view.setOnClickListener(new t2(this, z0Var));
            return;
        }
        if (i19 != 2) {
            View view16 = viewHolder.f148480d;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(view16, arrayList10.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view16.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view16, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "unknow type", null);
            return;
        }
        if (z0Var.f147767r != null) {
            cdnImageView.setAlpha(1.0f);
            textView2.setTextColor(context.getResources().getColor(com.tencent.mm.R.color.FG_0));
        } else {
            cdnImageView.setAlpha(0.3f);
            textView2.setTextColor(context.getResources().getColor(com.tencent.mm.R.color.FG_2));
        }
        String str2 = z0Var.f147758i.f147501a;
        if (str2 == null || str2.length() == 0) {
            r56 = 0;
        } else {
            textView5.setVisibility(0);
            weImageView.setVisibility(8);
            if (textView.getVisibility() == 0) {
                textView5.setVisibility(8);
            }
            Drawable drawable = oj.C() ? context.getDrawable(com.tencent.mm.R.drawable.cdx) : context.getDrawable(com.tencent.mm.R.drawable.cdw);
            int iQ = (int) (is4.a.q(context) * 16);
            if (drawable != null) {
                drawable.setBounds(0, 0, lk.a(context, iQ), lk.a(context, iQ));
            }
            j jVar = new j(drawable);
            com.tencent.mm.wallet_core.ui.a0 a0Var = new com.tencent.mm.wallet_core.ui.a0(context.getResources().getColor(com.tencent.mm.R.color.FG_2), context.getResources().getColor(com.tencent.mm.R.color.a9e), new v2(this, z0Var));
            a0Var.f200750e = false;
            textView5.setClickable(true);
            textView5.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(context));
            String str3 = z0Var.f147758i.f147501a + ' ';
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
            spannableStringBuilder.setSpan(jVar, str3.length() - 1, str3.length(), 17);
            int length = str3.length();
            r56 = 0;
            spannableStringBuilder.setSpan(a0Var, 0, length, 18);
            textView5.setText(spannableStringBuilder);
            textView5.setTextColor(context.getResources().getColor(com.tencent.mm.R.color.FG_2));
        }
        view.setOnClickListener(null);
        view.setClickable(r56);
        boolean zL2 = L();
        Button button = viewHolder.f148495v;
        if (!zL2) {
            view.setBackgroundResource(com.tencent.mm.R.color.a9e);
            button.setVisibility(8);
            return;
        }
        ko koVar = z0Var.f147767r;
        if (koVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "float_button is null", null);
            button.setVisibility(8);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "show float_button", null);
        button.setVisibility(r56);
        ViewGroup.LayoutParams layoutParams3 = linearLayout2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams3).rightMargin = is4.a.b(context, 68);
        button.setText(koVar.f403299h);
        if (koVar.f403305q != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "float_button text_color is " + koVar.f403305q, null);
            button.setTextColor((int) com.tencent.mm.wallet_core.ui.r1.x(koVar.f403305q));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "float_button text_color is null, use FG-2", null);
        }
        gc0 gc0Var3 = koVar.f403306r;
        long jX2 = gc0Var3 != null ? com.tencent.mm.wallet_core.ui.r1.x(gc0Var3) : context.getResources().getColor(com.tencent.mm.R.color.f35332c);
        long color2 = context.getResources().getColor(com.tencent.mm.R.color.f35600gi);
        float fB = is4.a.b(context, 6);
        button.setBackground(C(fB, fB, jX2, color2));
        button.setOnClickListener(new u2(this, koVar));
    }

    public final void H(com.tencent.mm.plugin.remittance.model.z0 accountChannelInfo) {
        kotlin.jvm.internal.o.g(accountChannelInfo, "accountChannelInfo");
        int i16 = accountChannelInfo.f147750a;
        this.f148399i = i16;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WX_PAY_REMITTANCE_RECV_ACCOUNT_LAST_CHOICE_INT_SYNC, Integer.valueOf(i16));
    }

    public final void I(l2 l2Var, com.tencent.mm.plugin.remittance.model.z0 z0Var, g86 g86Var, ko koVar) {
        bp3 bp3Var;
        if (g86Var != null) {
            l2Var.f148487n.setVisibility(0);
            com.tencent.mm.plugin.wallet_core.utils.y1.k(l2Var.f148487n, g86Var, new y2(this, z0Var), Boolean.TRUE);
        }
        if (koVar == null || koVar.f403297f != 0 || (bp3Var = koVar.f403298g) == null) {
            return;
        }
        String str = bp3Var.f395797d;
        if (oj.C()) {
            str = koVar.f403298g.f395802i;
        }
        if (str != null) {
            l2Var.f148488o.setCallback(new c3(g86Var, l2Var, koVar, this, z0Var));
            l2Var.f148488o.setUrl(str);
        }
    }

    public final void J(com.tencent.mm.plugin.remittance.model.w0 accountInfo) {
        boolean z16;
        kotlin.jvm.internal.o.g(accountInfo, "accountInfo");
        j2 j2Var = f148392r;
        int iB = j2Var.b();
        int size = accountInfo.f147735d.size();
        Context context = this.f148394d;
        if (size > 0) {
            Iterator it = accountInfo.f147735d.iterator();
            z16 = false;
            while (it.hasNext()) {
                com.tencent.mm.plugin.remittance.model.z0 z0Var = (com.tencent.mm.plugin.remittance.model.z0) it.next();
                int i16 = z0Var.f147750a;
                if (i16 == iB && z0Var.f147763n != null) {
                    int iH = rg0.j1.b().h();
                    if (!j2Var.a().getBoolean(iH + "once_usage_tips" + i16, false)) {
                        int i17 = z0Var.f147750a;
                        int iH2 = rg0.j1.b().h();
                        j2Var.a().putBoolean(iH2 + "once_usage_tips" + i17, true);
                        com.tencent.mm.plugin.remittance.model.f1 f1Var = z0Var.f147763n;
                        com.tencent.mm.wallet_core.ui.r1.C0(context, f1Var.f147505a, f1Var.f147506b, f1Var.f147507c, null);
                        z16 = true;
                    }
                }
            }
        } else {
            z16 = false;
        }
        com.tencent.mm.plugin.remittance.model.f1 f1Var2 = accountInfo.f147732a;
        if (f1Var2 != null) {
            String str = f1Var2.f147505a;
            if (!(str == null || str.length() == 0) && !z16) {
                com.tencent.mm.plugin.remittance.model.f1 f1Var3 = accountInfo.f147732a;
                com.tencent.mm.wallet_core.ui.r1.C0(context, f1Var3.f147505a, f1Var3.f147506b, f1Var3.f147507c, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28399, accountInfo.f147732a.f147505a + ';' + accountInfo.f147732a.f147506b, 2, 0, 1, 0);
                z16 = true;
            }
        }
        ArrayList arrayList = accountInfo.f147735d;
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it5 = arrayList.iterator();
        boolean z17 = false;
        while (it5.hasNext()) {
            com.tencent.mm.plugin.remittance.model.z0 z0Var2 = (com.tencent.mm.plugin.remittance.model.z0) it5.next();
            if (z0Var2.f147750a == this.f148399i) {
                H(z0Var2);
            }
            if (z0Var2.f147750a == iB && z0Var2.f147755f == 2 && !this.f148401n && this.f148400m != 0) {
                ArrayList arrayList2 = z0Var2.f147762m;
                if (arrayList2 != null && arrayList2.size() != 0) {
                    Iterator it6 = z0Var2.f147762m.iterator();
                    while (it6.hasNext()) {
                        com.tencent.mm.plugin.remittance.model.y0 y0Var = (com.tencent.mm.plugin.remittance.model.y0) it6.next();
                        if (y0Var.f147747a == this.f148400m) {
                            com.tencent.mm.plugin.remittance.model.f1 f1Var4 = y0Var.f147748b;
                            com.tencent.mm.wallet_core.ui.r1.C0(context, f1Var4.f147505a, f1Var4.f147506b, f1Var4.f147507c, new d3(this, z0Var2));
                            z17 = true;
                        }
                    }
                } else if (!z16) {
                    String str2 = z0Var2.f147759j.f147505a;
                    if (!(str2 == null || str2.length() == 0)) {
                        com.tencent.mm.plugin.remittance.model.f1 f1Var5 = z0Var2.f147759j;
                        com.tencent.mm.wallet_core.ui.r1.C0(context, f1Var5.f147505a, f1Var5.f147506b, f1Var5.f147507c, new e3(this, z0Var2));
                        z17 = true;
                    }
                }
                this.f148401n = true;
            }
            boolean z18 = (z16 || z17) ? false : true;
            if (z0Var2.f147750a == this.f148399i) {
                x(z0Var2, z18);
            }
        }
    }

    public final void K(l2 l2Var, String str) {
        int textSize = (int) l2Var.f148492s.getTextSize();
        Drawable drawable = l2Var.f148493t.getDrawable();
        if (drawable == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "Drawable is null, cannot set bounds", null);
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        Matrix matrix = new Matrix();
        matrix.postRotate(90.0f, drawable.getIntrinsicWidth() / 2.0f, drawable.getIntrinsicHeight() / 2.0f);
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(Boolean.TRUE);
        aVar.c(matrix);
        aVar.c(Integer.valueOf(height));
        aVar.c(Integer.valueOf(width));
        aVar.c(0);
        aVar.c(0);
        aVar.c(bitmap);
        Object obj = new Object();
        ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "setSubChannelSelectTextView", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter", "setSubChannelSelectTextView", "(Lcom/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$NormalViewHolder;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        TextView textView = l2Var.f148492s;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), bitmapCreateBitmap);
        bitmapDrawable.setBounds(0, 0, ((int) (textSize * (bitmapCreateBitmap.getWidth() / bitmapCreateBitmap.getHeight()))) / 2, textSize / 2);
        ImageSpan imageSpan = new ImageSpan(bitmapDrawable, 2);
        SpannableString spannableString = new SpannableString(str + "\u00a0 ");
        spannableString.setSpan(imageSpan, spannableString.length() - 1, spannableString.length(), 17);
        textView.setText(spannableString);
    }

    public final boolean L() {
        com.tencent.mm.plugin.remittance.model.w0 w0Var;
        com.tencent.mm.plugin.remittance.model.g1 g1Var = this.f148403p;
        if (g1Var == null || (w0Var = g1Var.D) == null) {
            return false;
        }
        return !com.tencent.mm.sdk.platformtools.x8.L0(w0Var.f147736e);
    }

    public final void M(LinearLayout linearLayout, int i16) {
        ViewGroup.LayoutParams layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.rightMargin = i16;
        }
        if (linearLayout == null) {
            return;
        }
        linearLayout.setLayoutParams(layoutParams2);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f148395e;
        kotlin.jvm.internal.o.d(list);
        return list.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(com.tencent.mm.R.layout.f45404ce4, viewGroup, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new l2(viewInflate);
    }

    public final boolean w(int i16) {
        String strValueOf = String.valueOf(i16);
        Map map = f148393s;
        if (map != null && (!map.isEmpty())) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                String str = (String) entry.getKey();
                if (kotlin.jvm.internal.o.b(str, strValueOf)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", i16 + " is clicked", null);
                    return true;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", i16 + " is not clicked", null);
        return false;
    }

    public final void x(com.tencent.mm.plugin.remittance.model.z0 accountChannelInfo, boolean z16) {
        kotlin.jvm.internal.o.g(accountChannelInfo, "accountChannelInfo");
        j2 j2Var = f148392r;
        int i16 = j2Var.a().getInt(String.valueOf(accountChannelInfo.f147750a), 0);
        if (z16 && i16 < accountChannelInfo.f147765p) {
            if (accountChannelInfo.f147764o != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27731, 6, Integer.valueOf(accountChannelInfo.f147750a));
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                iTransmitKvDataCreate.putBinary("route_info", accountChannelInfo.f147764o.initialProtobufBytes());
                mq4.p pVar = (mq4.p) bv4.n0.c(mq4.p.class);
                if (pVar != null) {
                    pVar.startUseCase("commonRoute", iTransmitKvDataCreate, new m2(accountChannelInfo));
                }
            } else {
                String str = accountChannelInfo.f147757h;
                if (!(str == null || str.length() == 0)) {
                    com.tencent.mm.wallet_core.ui.r1.A0(this.f148394d, accountChannelInfo.f147757h, new n2(accountChannelInfo));
                }
            }
        }
        j2Var.a().putInt(String.valueOf(accountChannelInfo.f147750a), i16 + 1);
    }

    public final void y(l2 viewHolder, com.tencent.mm.plugin.remittance.model.z0 accountChannelInfo) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(accountChannelInfo, "accountChannelInfo");
        int i16 = f148392r.a().getInt(String.valueOf(accountChannelInfo.f147750a), 0);
        CdnImageView cdnImageView = viewHolder.f148485i;
        if (i16 <= 1 && accountChannelInfo.f147752c != null) {
            int i17 = this.f148399i;
            int i18 = accountChannelInfo.f147750a;
            if (i17 != i18) {
                com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("remittance_recv_account_first_icon_time_setting");
                kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
                long j16 = r4VarH.getLong(String.valueOf(i18), 0L);
                long jCurrentTimeMillis = System.currentTimeMillis() - j16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "checkShowFirstLogo\uff0ctime check\uff1a" + j16 + '\u3001' + jCurrentTimeMillis, null);
                if (j16 > 0 && jCurrentTimeMillis > 604800000) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "overtime\uff0cnot show", null);
                    cdnImageView.setVisibility(8);
                    return;
                }
                if (j16 <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "first show\uff0cset time", null);
                    int i19 = accountChannelInfo.f147750a;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    com.tencent.mm.sdk.platformtools.r4 r4VarH2 = com.tencent.mm.sdk.platformtools.r4.H("remittance_recv_account_first_icon_time_setting");
                    kotlin.jvm.internal.o.f(r4VarH2, "getMMKV(...)");
                    r4VarH2.putLong(String.valueOf(i19), jCurrentTimeMillis2);
                }
                cdnImageView.setVisibility(0);
                com.tencent.mm.plugin.wallet_core.utils.y1.g(viewHolder.f148485i, accountChannelInfo.f147752c, -1, 0, 0, true, is4.a.q(this.f148394d));
                return;
            }
        }
        cdnImageView.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List payloads) throws Throwable {
        com.tencent.mm.plugin.remittance.model.z0 z0VarF;
        l2 viewHolder = (l2) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(viewHolder, i16);
            return;
        }
        List list = this.f148395e;
        if (list == null || i16 < 0 || i16 >= ((ArrayList) list).size()) {
            return;
        }
        if (L()) {
            z0VarF = F(i16);
            if (z0VarF == null) {
                return;
            }
        } else {
            List list2 = this.f148395e;
            kotlin.jvm.internal.o.d(list2);
            z0VarF = (com.tencent.mm.plugin.remittance.model.z0) ((ArrayList) list2).get(i16);
        }
        if (z0VarF.f147755f == 1) {
            int i17 = z0VarF.f147750a;
            int i18 = this.f148399i;
            WeImageView weImageView = viewHolder.f148489p;
            if (i17 == i18) {
                weImageView.setVisibility(0);
                weImageView.post(new o2(this, viewHolder));
            } else {
                weImageView.setVisibility(8);
                M(viewHolder.f148483g, 0);
            }
        }
        if (z0VarF.f147760k != null && w(z0VarF.f147750a) && z0VarF.f147760k.f147744c != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "used data, channel type is " + z0VarF.f147750a, null);
            com.tencent.mm.plugin.remittance.model.x0 x0Var = z0VarF.f147760k;
            I(viewHolder, z0VarF, x0Var.f147744c, x0Var.f147745d);
        }
        y(viewHolder, z0VarF);
    }
}
