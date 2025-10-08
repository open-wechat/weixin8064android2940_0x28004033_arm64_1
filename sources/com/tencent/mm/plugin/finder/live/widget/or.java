package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class or implements View.OnClickListener {
    public boolean A;
    public int B;
    public long C;

    /* renamed from: d */
    public final ViewGroup f112734d;

    /* renamed from: e */
    public final String f112735e;

    /* renamed from: f */
    public int f112736f;

    /* renamed from: g */
    public String f112737g;

    /* renamed from: h */
    public String f112738h;

    /* renamed from: i */
    public di5.p f112739i;

    /* renamed from: m */
    public di5.l f112740m;

    /* renamed from: n */
    public Button f112741n;

    /* renamed from: o */
    public TextView f112742o;

    /* renamed from: p */
    public WeImageView f112743p;

    /* renamed from: q */
    public TextView f112744q;

    /* renamed from: r */
    public WeImageView f112745r;

    /* renamed from: s */
    public View f112746s;

    /* renamed from: t */
    public TextView f112747t;

    /* renamed from: u */
    public TextView f112748u;

    /* renamed from: v */
    public WeImageView f112749v;

    /* renamed from: w */
    public boolean f112750w;

    /* renamed from: x */
    public boolean f112751x;

    /* renamed from: y */
    public boolean f112752y;

    /* renamed from: z */
    public boolean f112753z;

    public or(ViewGroup root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f112734d = root;
        this.f112735e = "FinderLivePrecheckWidget";
        this.f112737g = "";
        this.f112738h = "";
        this.f112751x = true;
        this.f112753z = true;
        this.A = true;
    }

    public final void a(String str, int i16) {
        if (i16 != 4) {
            if (str == null || str.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e(this.f112735e, "gotoFaceVerify error url is empty!", null);
                md2.k4 k4Var = md2.k4.f304092a;
                Context context = this.f112734d.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                k4Var.e3(context, "\u68c0\u6d4b\u5730\u5740\u4e3a\u7a7a");
                return;
            }
        }
        ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).Pa(7, this.B, this.C, ph5.b1.d(new oh5.l("certification_type", Integer.valueOf(i16))));
        di5.p pVar = this.f112739i;
        if (pVar != null) {
            pVar.invoke(str, Integer.valueOf(i16));
        }
    }

    public final void b() {
        this.f112751x = ah0.v.y(this.f112736f, 4);
        boolean zY = ah0.v.y(this.f112736f, 32);
        this.f112752y = zY;
        this.f112753z = zY | this.f112751x | ah0.v.y(this.f112736f, 8);
        this.A = ah0.v.y(this.f112736f, 16);
    }

    public final void c() {
        if (this.f112753z) {
            TextView textView = this.f112744q;
            if (textView != null) {
                textView.setText(R.string.e5w);
            }
            TextView textView2 = this.f112744q;
            if (textView2 != null) {
                textView2.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.ac));
            }
            WeImageView weImageView = this.f112745r;
            if (weImageView != null) {
                weImageView.setVisibility(4);
            }
            TextView textView3 = this.f112744q;
            if (textView3 == null) {
                return;
            }
            textView3.setEnabled(true);
            return;
        }
        TextView textView4 = this.f112744q;
        if (textView4 != null) {
            textView4.setText(R.string.e5x);
        }
        TextView textView5 = this.f112744q;
        if (textView5 != null) {
            textView5.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.Brand_100));
        }
        WeImageView weImageView2 = this.f112745r;
        if (weImageView2 != null) {
            weImageView2.setVisibility(4);
        }
        TextView textView6 = this.f112744q;
        if (textView6 == null) {
            return;
        }
        textView6.setEnabled(false);
    }

    public final void d() {
        if (this.f112750w) {
            Button button = this.f112741n;
            if (button != null) {
                button.setText(R.string.e5s);
            }
        } else {
            Button button2 = this.f112741n;
            if (button2 != null) {
                button2.setText(R.string.e5r);
            }
        }
        boolean z16 = (this.f112751x || this.f112753z || this.A || this.f112752y) ? false : true;
        Button button3 = this.f112741n;
        if (button3 == null) {
            return;
        }
        button3.setEnabled(z16);
    }

    public final void e(String str) {
        boolean z16 = true;
        if (this.A) {
            View view = this.f112746s;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePrecheckWidget", "setOthers", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLivePrecheckWidget", "setOthers", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView = this.f112748u;
            if (textView != null) {
                textView.setText(R.string.e5w);
            }
            TextView textView2 = this.f112748u;
            if (textView2 != null) {
                textView2.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.ac));
            }
            TextView textView3 = this.f112747t;
            if (textView3 != null) {
                textView3.setText(str);
            }
            WeImageView weImageView = this.f112749v;
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
            TextView textView4 = this.f112748u;
            if (textView4 == null) {
                return;
            }
            textView4.setEnabled(true);
            return;
        }
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            View view2 = this.f112746s;
            if (view2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePrecheckWidget", "setOthers", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLivePrecheckWidget", "setOthers", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f112746s;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePrecheckWidget", "setOthers", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLivePrecheckWidget", "setOthers", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView5 = this.f112748u;
        if (textView5 != null) {
            textView5.setText(R.string.e5x);
        }
        TextView textView6 = this.f112748u;
        if (textView6 != null) {
            textView6.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.Brand_100));
        }
        TextView textView7 = this.f112747t;
        if (textView7 != null) {
            textView7.setText(str);
        }
        WeImageView weImageView2 = this.f112749v;
        if (weImageView2 != null) {
            weImageView2.setVisibility(4);
        }
        TextView textView8 = this.f112748u;
        if (textView8 == null) {
            return;
        }
        textView8.setEnabled(false);
    }

    public final void f() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f112735e, "setRealname realnameCheckFail" + this.f112751x + ", finderRealNameCheckFail:" + this.f112752y, null);
        boolean z16 = this.f112751x;
        if (!z16 && !this.f112752y) {
            TextView textView = this.f112742o;
            if (textView != null) {
                textView.setText(R.string.e5x);
            }
            TextView textView2 = this.f112742o;
            if (textView2 != null) {
                textView2.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.Brand_100));
            }
            WeImageView weImageView = this.f112743p;
            if (weImageView != null) {
                weImageView.setVisibility(4);
            }
            TextView textView3 = this.f112742o;
            if (textView3 == null) {
                return;
            }
            textView3.setEnabled(false);
            return;
        }
        if (z16) {
            TextView textView4 = this.f112742o;
            if (textView4 != null) {
                textView4.setText(R.string.e5w);
            }
        } else {
            TextView textView5 = this.f112742o;
            if (textView5 != null) {
                textView5.setText(R.string.e6b);
            }
        }
        TextView textView6 = this.f112742o;
        if (textView6 != null) {
            textView6.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.ac));
        }
        WeImageView weImageView2 = this.f112743p;
        if (weImageView2 != null) {
            weImageView2.setVisibility(0);
        }
        TextView textView7 = this.f112742o;
        if (textView7 == null) {
            return;
        }
        textView7.setEnabled(true);
    }

    public final void g(boolean z16, int i16) {
        String str = this.f112735e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "updatePrecheck precheckType:" + i16 + ", " + z16, null);
        if (i16 == 1) {
            if (z16) {
                this.f112751x = false;
            }
            f();
        } else if (i16 == 2) {
            if (z16) {
                this.f112753z = false;
            }
            c();
        } else if (i16 == 3) {
            if (z16) {
                this.A = false;
            }
            e(this.f112738h);
        } else if (i16 == 4) {
            if (z16) {
                this.f112752y = false;
            }
            f();
        }
        d();
        com.tencent.mm.sdk.platformtools.m2.j(str, "updatePrecheck realnameCheckFail:" + this.f112751x + ", finderRealNameCheckFail:" + this.f112752y + ", ageCheckFail:" + this.f112753z + ", othersCheckFail:" + this.A, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        di5.l lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePrecheckWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z16 = false;
        if (!((numValueOf != null && numValueOf.intValue() == R.id.l2m) || (numValueOf != null && numValueOf.intValue() == R.id.l2k))) {
            if (!((numValueOf != null && numValueOf.intValue() == R.id.l2b) || (numValueOf != null && numValueOf.intValue() == R.id.l2_))) {
                if ((numValueOf != null && numValueOf.intValue() == R.id.l2h) || (numValueOf != null && numValueOf.intValue() == R.id.l2f)) {
                    a(this.f112737g, 3);
                } else if (numValueOf != null && numValueOf.intValue() == R.id.l2d) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - q52.i.f333220a < 500) {
                        com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
                        z16 = true;
                    }
                    q52.i.f333220a = jCurrentTimeMillis;
                    if (z16) {
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePrecheckWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        return;
                    }
                    if (this.f112750w) {
                        di5.l lVar2 = this.f112740m;
                        if (lVar2 != null) {
                            lVar2.invoke(Boolean.TRUE);
                        }
                    } else {
                        Context context = this.f112734d.getContext();
                        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                        Intent intent = new Intent();
                        intent.putExtra("KEY_PATH", "https://weixin.qq.com/cgi-bin/readtemplate?t=finder_live_privacy");
                        intent.putExtra("KEY_TYPE", "TYPE_LICENSE");
                        intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_TYPE", this.B);
                        intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_ID", this.C);
                        ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).Nc((Activity) context, intent, 10123);
                    }
                } else if (numValueOf != null && numValueOf.intValue() == R.id.ofa && (lVar = this.f112740m) != null) {
                    lVar.invoke(Boolean.FALSE);
                }
            }
        } else if (this.f112751x) {
            a(this.f112737g, 1);
        } else {
            a("", 4);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePrecheckWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
