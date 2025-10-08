package xf4;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class a1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f423007d;

    /* renamed from: e, reason: collision with root package name */
    public List f423008e;

    /* renamed from: f, reason: collision with root package name */
    public int f423009f;

    /* renamed from: g, reason: collision with root package name */
    public int f423010g;

    /* renamed from: h, reason: collision with root package name */
    public int f423011h;

    /* renamed from: i, reason: collision with root package name */
    public final Map f423012i;

    /* renamed from: m, reason: collision with root package name */
    public int f423013m;

    /* renamed from: n, reason: collision with root package name */
    public final float f423014n;

    /* renamed from: o, reason: collision with root package name */
    public final int f423015o;

    /* renamed from: p, reason: collision with root package name */
    public w0 f423016p;

    public a1(Context context, List data) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        this.f423007d = context;
        this.f423008e = data;
        this.f423012i = new LinkedHashMap();
        this.f423014n = 48.0f;
        this.f423015o = com.tencent.mm.wallet_core.ui.r1.t(System.currentTimeMillis());
        int iC = is4.a.c(context, oj.g());
        float f16 = (iC - (2 * 22.0f)) / 7;
        this.f423014n = f16;
        m2.j("MicroMsg.WalletLedgerPersonAdapter", "screenWidth " + iC + " space 22.0 itemWidth " + f16, null);
        if (f16 > 48.0f) {
            this.f423014n = 48.0f;
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f423008e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((j1) this.f423008e.get(i16)).f423077a;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) throws Resources.NotFoundException {
        Iterator it;
        int i17;
        j1 j1Var;
        float f16;
        j1 j1Var2;
        String string;
        LinkedHashMap linkedHashMap;
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z16 = holder instanceof v0;
        float f17 = this.f423014n;
        Context context = this.f423007d;
        if (!z16) {
            if (holder instanceof x0) {
                ((x0) holder).f423195e.getLayoutParams().width = is4.a.a(context, f17) * 7;
                return;
            }
            if (holder instanceof t0) {
                j1 j1Var3 = (j1) this.f423008e.get(i16);
                t0 t0Var = (t0) holder;
                TextView textView = t0Var.f423179f;
                textView.setTextSize(1, 22.0f);
                Calendar calendar = Calendar.getInstance();
                int i18 = j1Var3.f423080d;
                calendar.set(i18 / 100, (i18 % 100) - 1, 1);
                String str = new SimpleDateFormat(context.getString(R.string.lgo)).format(new Date(calendar.getTimeInMillis()));
                kotlin.jvm.internal.o.d(str);
                textView.setText(wk5.i0.r(str, " ", "  ", false));
                t0Var.f423178e.setOnClickListener(new y0(this));
                return;
            }
            return;
        }
        j1 j1Var4 = (j1) this.f423008e.get(i16);
        v0 v0Var = (v0) holder;
        int size = this.f423008e.size() - 1;
        View view = v0Var.f423189d;
        if (i16 == size) {
            view.setPadding(0, 0, 0, is4.a.b(context, this.f423013m));
        } else {
            view.setPadding(0, 0, 0, 0);
        }
        Iterator it5 = j1Var4.f423081e.iterator();
        int i19 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i26 = i19 + 1;
            if (i19 < 0) {
                ph5.c0.p();
                throw null;
            }
            k1 k1Var = (k1) next;
            List list = v0Var.f423190e;
            u0 u0Var = (u0) ((ArrayList) list).get(i19);
            u0Var.f423182e.getLayoutParams().width = is4.a.a(context, f17);
            RelativeLayout relativeLayout = u0Var.f423182e;
            relativeLayout.getLayoutParams().height = is4.a.a(context, f17);
            TextView textView2 = u0Var.f423183f;
            v0 v0Var2 = v0Var;
            textView2.setTextSize(1, 17.0f);
            int i27 = k1Var.f423085a;
            if (i27 <= 0) {
                View view2 = u0Var.f423181d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter", "updateItem", "(Lcom/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter$ItemViewHolder;ILcom/tencent/mm/plugin/wallet_core/ui/view/WalletPickerDate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter", "updateItem", "(Lcom/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter$ItemViewHolder;ILcom/tencent/mm/plugin/wallet_core/ui/view/WalletPickerDate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f16 = f17;
                it = it5;
                i17 = i26;
                j1Var2 = j1Var4;
            } else {
                int i28 = this.f423011h;
                it = it5;
                Map map = this.f423012i;
                i17 = i26;
                if (i27 < i28) {
                    Calendar calendar2 = Calendar.getInstance();
                    int i29 = k1Var.f423085a;
                    f16 = f17;
                    calendar2.set(i29 / 10000, ((i29 % 10000) / 100) - 1, 1);
                    calendar2.add(2, -2);
                    int iT = com.tencent.mm.wallet_core.ui.r1.t(calendar2.getTimeInMillis());
                    w0 w0Var = this.f423016p;
                    if (w0Var != null) {
                        int i36 = this.f423011h;
                        j1Var = j1Var4;
                        m2.j("MicroMsg.WalletComplexDatePicker", "getDotMap start:" + iT + " end:" + i36, null);
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        y yVar = ((p0) w0Var).f423116a.L;
                        Map mapA = yVar != null ? yVar.a(iT, i36) : null;
                        if (mapA != null && (!mapA.isEmpty())) {
                            linkedHashMap2.putAll(mapA);
                        }
                        linkedHashMap = linkedHashMap2;
                    } else {
                        j1Var = j1Var4;
                        linkedHashMap = null;
                    }
                    this.f423011h = iT;
                    if (linkedHashMap != null) {
                        map.putAll(linkedHashMap);
                    }
                } else {
                    j1Var = j1Var4;
                    f16 = f17;
                }
                View view3 = ((u0) ((ArrayList) list).get(i19)).f423181d;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter", "updateItem", "(Lcom/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter$ItemViewHolder;ILcom/tencent/mm/plugin/wallet_core/ui/view/WalletPickerDate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter", "updateItem", "(Lcom/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter$ItemViewHolder;ILcom/tencent/mm/plugin/wallet_core/ui/view/WalletPickerDate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = u0Var.f423184g;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter", "updateItem", "(Lcom/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter$ItemViewHolder;ILcom/tencent/mm/plugin/wallet_core/ui/view/WalletPickerDate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter", "updateItem", "(Lcom/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter$ItemViewHolder;ILcom/tencent/mm/plugin/wallet_core/ui/view/WalletPickerDate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView3 = u0Var.f423185h;
                textView3.setVisibility(4);
                textView3.setTextSize(1, 10.0f);
                int i37 = k1Var.f423085a;
                int i38 = this.f423015o;
                if (i37 == i38) {
                    textView3.setText(context.getString(R.string.fd_));
                    textView3.setTextColor(context.getResources().getColor(R.color.FG_1));
                    textView3.setVisibility(0);
                }
                oj.o0(textView2.getPaint(), 0.8f);
                textView2.setText(String.valueOf(k1Var.f423085a % 100));
                if (k1Var.f423085a > i38) {
                    relativeLayout.setImportantForAccessibility(2);
                    textView2.setTextColor(context.getResources().getColor(R.color.FG_2));
                } else {
                    relativeLayout.setImportantForAccessibility(1);
                    textView2.setTextColor(context.getResources().getColor(R.color.FG_0));
                    if (map.containsKey(Integer.valueOf(k1Var.f423085a))) {
                        View view5 = u0Var.f423184g;
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(0);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter", "updateItem", "(Lcom/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter$ItemViewHolder;ILcom/tencent/mm/plugin/wallet_core/ui/view/WalletPickerDate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view5, "com/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter", "updateItem", "(Lcom/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter$ItemViewHolder;ILcom/tencent/mm/plugin/wallet_core/ui/view/WalletPickerDate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        View view6 = u0Var.f423184g;
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(8);
                        Collections.reverse(arrayList5);
                        ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter", "updateItem", "(Lcom/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter$ItemViewHolder;ILcom/tencent/mm/plugin/wallet_core/ui/view/WalletPickerDate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(view6, "com/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter", "updateItem", "(Lcom/tencent/mm/plugin/wallet_core/ui/view/WalletDatePickerAdapter$ItemViewHolder;ILcom/tencent/mm/plugin/wallet_core/ui/view/WalletPickerDate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                relativeLayout.setBackgroundResource(R.drawable.f38936b84);
                int i39 = this.f423009f;
                if (i39 > 0) {
                    int i46 = this.f423010g;
                    if (i46 > 0) {
                        int i47 = k1Var.f423085a;
                        if (i39 != i47) {
                            j1Var2 = j1Var;
                            if (i46 == i47) {
                                v(u0Var, 3, i19, j1Var2);
                            } else {
                                if (i39 + 1 <= i47 && i47 < i46) {
                                    v(u0Var, 5, i19, j1Var2);
                                }
                            }
                        } else if (i39 == i46) {
                            j1Var2 = j1Var;
                            v(u0Var, 4, i19, j1Var2);
                        } else {
                            j1Var2 = j1Var;
                            v(u0Var, 2, i19, j1Var2);
                        }
                    } else {
                        j1Var2 = j1Var;
                        if (i39 == k1Var.f423085a) {
                            v(u0Var, 1, i19, j1Var2);
                        }
                    }
                } else {
                    j1Var2 = j1Var;
                }
                if (map.containsKey(Integer.valueOf(k1Var.f423085a))) {
                    string = context.getString(R.string.m2c, textView2.getText());
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                } else {
                    string = context.getString(R.string.m2d, textView2.getText());
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
                relativeLayout.setContentDescription(string + ", " + ((Object) textView3.getText()));
                relativeLayout.setOnClickListener(new z0(k1Var, this, i16, u0Var));
            }
            j1Var4 = j1Var2;
            v0Var = v0Var2;
            it5 = it;
            i19 = i17;
            f17 = f16;
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dgq, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new t0(viewInflate);
        }
        if (i16 == 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.dgr, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            return new x0(viewInflate2);
        }
        if (i16 != 3) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddt, parent, false);
            kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
            return new v0(viewInflate3);
        }
        View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddt, parent, false);
        kotlin.jvm.internal.o.f(viewInflate4, "inflate(...)");
        return new v0(viewInflate4);
    }

    public final void v(u0 u0Var, int i16, int i17, j1 j1Var) throws Resources.NotFoundException {
        boolean z16 = false;
        Context context = this.f423007d;
        if (i16 == 1) {
            u0Var.f423182e.setBackgroundResource(R.drawable.ckp);
            String string = context.getString(R.string.lgp);
            TextView textView = u0Var.f423185h;
            textView.setText(string);
            textView.setTextColor(context.getResources().getColor(R.color.f35342m));
            textView.setVisibility(0);
            return;
        }
        if (i16 == 2) {
            if (i17 >= 6 || ((k1) j1Var.f423081e.get(i17 + 1)).f423085a == 0) {
                u0Var.f423182e.setBackgroundResource(R.drawable.ckp);
            } else {
                u0Var.f423182e.setBackgroundResource(R.drawable.cko);
            }
            u0Var.f423185h.setText(context.getString(R.string.lgp));
            int color = context.getResources().getColor(R.color.f35342m);
            TextView textView2 = u0Var.f423185h;
            textView2.setTextColor(color);
            textView2.setVisibility(0);
            return;
        }
        if (i16 == 3) {
            if (i17 <= 0 || ((k1) j1Var.f423081e.get(i17 - 1)).f423085a == 0) {
                u0Var.f423182e.setBackgroundResource(R.drawable.ckp);
            } else {
                u0Var.f423182e.setBackgroundResource(R.drawable.ckj);
            }
            u0Var.f423185h.setText(context.getString(R.string.lgm));
            int color2 = context.getResources().getColor(R.color.f35342m);
            TextView textView3 = u0Var.f423185h;
            textView3.setTextColor(color2);
            textView3.setVisibility(0);
            return;
        }
        if (i16 == 4) {
            u0Var.f423182e.setBackgroundResource(R.drawable.ckp);
            String string2 = context.getString(R.string.lgq);
            TextView textView4 = u0Var.f423185h;
            textView4.setText(string2);
            textView4.setTextColor(context.getResources().getColor(R.color.f35342m));
            textView4.setVisibility(0);
            return;
        }
        if (i16 != 5) {
            return;
        }
        if (i17 == 0) {
            if (((k1) j1Var.f423081e.get(i17 + 1)).f423085a == 0) {
                u0Var.f423182e.setBackgroundResource(R.drawable.ckp);
                return;
            } else {
                u0Var.f423182e.setBackgroundResource(R.drawable.cko);
                return;
            }
        }
        if (1 <= i17 && i17 < 6) {
            z16 = true;
        }
        if (!z16) {
            if (i17 == 6) {
                if (((k1) j1Var.f423081e.get(i17 - 1)).f423085a == 0) {
                    u0Var.f423182e.setBackgroundResource(R.drawable.ckp);
                    return;
                } else {
                    u0Var.f423182e.setBackgroundResource(R.drawable.ckj);
                    return;
                }
            }
            return;
        }
        if (((k1) j1Var.f423081e.get(i17 - 1)).f423085a == 0) {
            u0Var.f423182e.setBackgroundResource(R.drawable.cko);
        } else if (((k1) j1Var.f423081e.get(i17 + 1)).f423085a == 0) {
            u0Var.f423182e.setBackgroundResource(R.drawable.ckj);
        } else {
            u0Var.f423182e.setBackgroundResource(R.drawable.ckl);
        }
    }
}
