package tc1;

import android.app.Dialog;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.privacy.revoke.AppBrandUserInfoRevokePage;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.wi5;

/* loaded from: classes4.dex */
public final class k0 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandUserInfoRevokePage f363519d;

    /* renamed from: e, reason: collision with root package name */
    public p f363520e;

    /* renamed from: f, reason: collision with root package name */
    public final i0 f363521f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f363522g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f363523h;

    /* renamed from: i, reason: collision with root package name */
    public Dialog f363524i;

    public k0(AppBrandUserInfoRevokePage host, q titleHeightMeasureListener) {
        kotlin.jvm.internal.o.g(host, "host");
        kotlin.jvm.internal.o.g(titleHeightMeasureListener, "titleHeightMeasureListener");
        this.f363519d = host;
        this.f363521f = new i0(titleHeightMeasureListener);
        host.O().f363556f.observe(host.getViewLifecycleOwner(), new r(this));
        host.O().f363558h.observe(host.getViewLifecycleOwner(), new s(this));
        host.O().f363560m.observe(host.getViewLifecycleOwner(), new t(this));
    }

    public static final void v(k0 k0Var, MenuItem menuItem, di5.a aVar) {
        k0Var.getClass();
        if ((menuItem != null && menuItem.getGroupId() == 0) && menuItem.getItemId() == 0) {
            aVar.invoke();
        } else {
            m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onRevokeMenuClick, not revoke menu", null);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        p pVar = this.f363520e;
        if (pVar != null) {
            return pVar.f363541a;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        try {
            p pVar = this.f363520e;
            if (pVar == null) {
                m2.s("MicroMsg.AppBrandUserInfoRevokePage", "getItemViewType, curUsageInfo is null", null);
                return super.getItemViewType(i16);
            }
            Object obj = pVar.f363542b.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            o oVar = (o) obj;
            if (oVar instanceof l) {
                return 0;
            }
            if (oVar instanceof n) {
                return 1;
            }
            if (oVar instanceof m) {
                return 2;
            }
            throw new oh5.j();
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrandUserInfoRevokePage", "getItemViewType, position: " + i16 + " fail since " + e16, null);
            return super.getItemViewType(i16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Enum, tc1.l0] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v15, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v20, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Enum, tc1.l0] */
    /* JADX WARN: Type inference failed for: r1v28, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v32, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v38, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object, o55.r, tc1.w] */
    /* JADX WARN: Type inference failed for: r3v20, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Runnable, tc1.g0] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v10, types: [wt0.b] */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v4, types: [tc1.v, tw4.t4] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Runnable, tc1.a0] */
    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        int i17 = i16;
        y0 holder = (y0) h3Var;
        ?? r36 = "MicroMsg.AppBrandUserInfoRevokePage";
        kotlin.jvm.internal.o.g(holder, "holder");
        Object[] objArr = null;
        objArr = null;
        objArr = null;
        Object[] objArr2 = null;
        objArr = null;
        objArr = null;
        objArr = null;
        objArr = null;
        objArr = null;
        objArr = null;
        objArr = null;
        objArr = null;
        objArr = null;
        objArr = null;
        try {
            p pVar = this.f363520e;
            if (pVar == null) {
                m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onBindViewHolder, curUsageInfo is null", null);
                i17 = i17;
                r36 = r36;
            } else {
                Object obj = pVar.f363542b.get(i17);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                o oVar = (o) obj;
                if (!(holder instanceof u0)) {
                    boolean z16 = holder instanceof x0;
                    AppBrandUserInfoRevokePage appBrandUserInfoRevokePage = this.f363519d;
                    if (!z16) {
                        int i18 = R.string.a5c;
                        if (!(holder instanceof w0)) {
                            ?? r16 = holder instanceof v0;
                            i17 = r16;
                            r36 = r36;
                            if (r16 != 0) {
                                ?? r17 = (l0) appBrandUserInfoRevokePage.O().f363558h.getValue();
                                if (r17 == 0) {
                                    m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onBindViewHolder, pageMode is null", null);
                                    i17 = r17;
                                    r36 = r36;
                                } else {
                                    Button button = ((v0) holder).f363572d;
                                    if (button != null) {
                                        int iOrdinal = r17.ordinal();
                                        if (iOrdinal == 0) {
                                            i18 = R.string.a5b;
                                        } else if (iOrdinal != 1) {
                                            throw new oh5.j();
                                        }
                                        button.setText(i18);
                                    }
                                    if (button != null) {
                                        button.setOnClickListener(new f0(this));
                                    }
                                    ?? r18 = this.f363522g;
                                    ?? r46 = this.f363523h;
                                    i17 = r18;
                                    i17 = r18;
                                    r36 = button;
                                    r36 = button;
                                    objArr = r46;
                                    objArr = r46;
                                    if (r46 == 0 && r18 != 0) {
                                        ?? BooleanValue = r18.booleanValue();
                                        int i19 = BooleanValue;
                                        Button button2 = button;
                                        if (BooleanValue != 0) {
                                            ?? r19 = holder.itemView;
                                            ?? g0Var = new g0(holder, this);
                                            r19.post(g0Var);
                                            i19 = r19;
                                            button2 = g0Var;
                                        } else if (button != null) {
                                            button.setVisibility(0);
                                            i19 = BooleanValue;
                                            button2 = button;
                                        }
                                        this.f363523h = true;
                                        i17 = i19;
                                        r36 = button2;
                                        objArr = r46;
                                    }
                                }
                            }
                        } else if (oVar instanceof m) {
                            ?? r110 = ((w0) holder).f363574d;
                            i17 = r110;
                            r36 = r36;
                            if (r110 != 0) {
                                r36 = 2131756630;
                                r110.setText(appBrandUserInfoRevokePage.getString(R.string.a5d, ((m) oVar).f363529a));
                                i17 = r110;
                            }
                        } else {
                            m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onBindViewHolder, flattenedItem is not PluginTitle", null);
                            i17 = "onBindViewHolder, flattenedItem is not PluginTitle";
                            r36 = r36;
                        }
                    } else if (oVar instanceof n) {
                        ?? r111 = (l0) appBrandUserInfoRevokePage.O().f363558h.getValue();
                        if (r111 == 0) {
                            m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onBindViewHolder, pageMode is null", null);
                            i17 = r111;
                            r36 = r36;
                        } else {
                            h0 h0Var = new h0(this, oVar);
                            x0 x0Var = (x0) holder;
                            TextView textView = x0Var.f363577e;
                            if (textView != null) {
                                textView.setText(((n) oVar).f363534a.f363564c.f413456e);
                            }
                            t0 t0Var = ((n) oVar).f363534a;
                            String str = t0Var.f363564c.f413460i;
                            boolean z17 = str == null || str.length() == 0;
                            wi5 wi5Var = t0Var.f363564c;
                            TextView textView2 = x0Var.f363578f;
                            if (!z17) {
                                if (textView2 != null) {
                                    textView2.setText(wi5Var.f413460i);
                                }
                                if (textView2 != null) {
                                    textView2.setVisibility(0);
                                }
                            } else if (textView2 != null) {
                                textView2.setVisibility(8);
                            }
                            TextView textView3 = x0Var.f363579g;
                            if (textView3 != null) {
                                textView3.setVisibility(7 == wi5Var.f413457f ? 0 : 8);
                            }
                            ImageView imageView = x0Var.f363576d;
                            if (imageView != null) {
                                imageView.setPadding(0, 0, 0, 0);
                                kotlinx.coroutines.l.d(androidx.lifecycle.z.a(appBrandUserInfoRevokePage), null, null, new d0(oVar, holder, null), 3, null);
                                imageView.setImportantForAccessibility(2);
                            }
                            l0 l0Var = (l0) appBrandUserInfoRevokePage.O().f363558h.getValue();
                            if (l0Var == null) {
                                m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onBindViewHolder, pageMode is null", null);
                            } else {
                                Button button3 = appBrandUserInfoRevokePage.f84718f;
                                if (button3 != null) {
                                    button3.setVisibility(0);
                                }
                                int iOrdinal2 = l0Var.ordinal();
                                if (iOrdinal2 == 0) {
                                    Button button4 = appBrandUserInfoRevokePage.f84718f;
                                    if (button4 != null) {
                                        button4.setText(R.string.a5b);
                                    }
                                    Button button5 = appBrandUserInfoRevokePage.f84718f;
                                    if (button5 != null) {
                                        button5.setBackgroundResource(R.drawable.f37871jy);
                                    }
                                    Button button6 = appBrandUserInfoRevokePage.f84718f;
                                    if (button6 != null) {
                                        button6.setTextColor(u3.j.b(rc1.c.d(appBrandUserInfoRevokePage), R.color.aax));
                                    }
                                } else if (iOrdinal2 == 1) {
                                    Button button7 = appBrandUserInfoRevokePage.f84718f;
                                    if (button7 != null) {
                                        button7.setText(R.string.a5c);
                                    }
                                    Button button8 = appBrandUserInfoRevokePage.f84718f;
                                    if (button8 != null) {
                                        button8.setBackgroundResource(R.drawable.f37860jk);
                                    }
                                    Button button9 = appBrandUserInfoRevokePage.f84718f;
                                    if (button9 != null) {
                                        button9.setTextColor(u3.j.b(rc1.c.d(appBrandUserInfoRevokePage), R.color.f35675io));
                                    }
                                }
                                Button button10 = appBrandUserInfoRevokePage.f84718f;
                                if (button10 != null) {
                                    button10.setOnClickListener(new j0(this));
                                }
                            }
                            int iOrdinal3 = r111.ordinal();
                            String str2 = "itemView";
                            LinearLayout linearLayout = x0Var.f363580h;
                            i17 = iOrdinal3;
                            r36 = str2;
                            if (iOrdinal3 == 0) {
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                }
                                ?? itemView = holder.itemView;
                                kotlin.jvm.internal.o.f(itemView, "itemView");
                                ?? wVar = new w(itemView, itemView.getContext());
                                u uVar = new u(this);
                                ?? vVar = new v(this, h0Var);
                                wVar.j(itemView, uVar, vVar);
                                itemView.setTag(wVar);
                                i17 = itemView;
                                r36 = wVar;
                                objArr = vVar;
                            } else if (iOrdinal3 == 1) {
                                if (7 != wi5Var.f413457f) {
                                    if (linearLayout != null) {
                                        linearLayout.setVisibility(0);
                                    }
                                    Button button11 = x0Var.f363581i;
                                    if (button11 != null) {
                                        button11.setOnClickListener(new e0(h0Var));
                                    }
                                } else if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                }
                                ?? itemView2 = holder.itemView;
                                kotlin.jvm.internal.o.f(itemView2, "itemView");
                                boolean z18 = itemView2.getTag() instanceof o55.r;
                                i17 = itemView2;
                                r36 = str2;
                                if (z18) {
                                    itemView2.setOnTouchListener(null);
                                    itemView2.setOnLongClickListener(null);
                                    itemView2.setLongClickable(false);
                                    i17 = itemView2;
                                    r36 = str2;
                                }
                            }
                        }
                    } else {
                        m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onBindViewHolder, flattenedItem is not UserInfo", null);
                        i17 = "onBindViewHolder, flattenedItem is not UserInfo";
                        r36 = r36;
                    }
                } else if (oVar instanceof l) {
                    u0 u0Var = (u0) holder;
                    ImageView imageView2 = u0Var.f363567e;
                    if (imageView2 != null) {
                        ?? r47 = wt0.d0.f417016a;
                        r47.b(imageView2, ((l) oVar).f363525a.f403728f, wt0.a.h(), wt0.q0.f417042d);
                        objArr2 = r47;
                    }
                    ?? r37 = u0Var.f363568f;
                    Object[] objArr3 = objArr2;
                    if (r37 != 0) {
                        r37.setText(((l) oVar).f363525a.f403727e);
                        ?? a0Var = new a0(holder);
                        r37.post(a0Var);
                        objArr3 = a0Var;
                    }
                    ?? r112 = u0Var.f363569g;
                    i17 = r112;
                    r36 = r37;
                    objArr = objArr3;
                    if (r112 != 0) {
                        c0 c0Var = new c0(this, holder);
                        r112.post(c0Var);
                        i17 = r112;
                        r36 = c0Var;
                        objArr = objArr3;
                    }
                } else {
                    m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onBindViewHolder, flattenedItem is not header", null);
                    i17 = "onBindViewHolder, flattenedItem is not header";
                    r36 = r36;
                }
            }
        } catch (Exception unused) {
            m2.s(r36, "onBindViewHolder, position: " + i17 + ", flattenedItem is null", objArr);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 0) {
            return new u0(parent);
        }
        if (i16 == 1) {
            return new x0(parent);
        }
        if (i16 == 2) {
            return new w0(parent);
        }
        if (i16 == 3) {
            return new v0(parent);
        }
        m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onCreateViewHolder, viewType: " + i16 + ", are you kidding me?", null);
        return new x0(parent);
    }
}
