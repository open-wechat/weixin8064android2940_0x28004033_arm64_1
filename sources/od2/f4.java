package od2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import pp2.qa;
import wq4.a72;

/* loaded from: classes3.dex */
public final class f4 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f318120d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f318121e;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f318122f;

    /* renamed from: g, reason: collision with root package name */
    public di5.l f318123g;

    /* renamed from: h, reason: collision with root package name */
    public String f318124h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f318125i;

    /* renamed from: m, reason: collision with root package name */
    public String f318126m;

    public f4(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f318120d = context;
        this.f318121e = new ArrayList();
        this.f318125i = true;
    }

    public static final void v(f4 f4Var, b4 b4Var) {
        f4Var.getClass();
        if (b4Var != null) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Jd(2, 10, ph5.c1.j(new oh5.l("recommend_comment_type", String.valueOf(b4Var.a())), new oh5.l("recommend_comment", b4Var.f318010a), new oh5.l(oa.b.SOURCE, "2")));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318121e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws JSONException {
        a4 holder = (a4) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f318121e;
        int i17 = ((b4) arrayList.get(i16)).f318011b;
        FrameLayout frameLayout = holder.f317981f;
        WeImageView weImageView = holder.f317979d;
        if (i17 == 0) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.w4((qa) mVarC, yc2.r1.M, ph5.c1.k(new oh5.l("button_type", "0"), new oh5.l("quick_reply_index", String.valueOf(i16)), new oh5.l("quick_reply_content", ((b4) arrayList.get(i16)).f318010a)), null, null, null, null, false, 124, null);
            if (this.f318125i) {
                if (weImageView.getVisibility() == 8) {
                    weImageView.setVisibility(0);
                }
            } else if (weImageView.getVisibility() == 0) {
                weImageView.setVisibility(8);
            }
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((yc2.p0) mVarC2).Jd(1, 7, null);
            frameLayout.setOnClickListener(new c4(i16, this));
        } else {
            weImageView.setVisibility(8);
            bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            qa.w4((qa) mVarC3, yc2.r1.M, ph5.c1.k(new oh5.l("button_type", "1"), new oh5.l("quick_reply_index", String.valueOf(i16)), new oh5.l("quick_reply_content", ((b4) arrayList.get(i16)).f318010a)), null, null, null, null, false, 124, null);
            bv4.m mVarC4 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            ((yc2.p0) mVarC4).Jd(1, 8, null);
            frameLayout.setOnClickListener(new d4(i16, this));
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        Context context = this.f318120d;
        if (i16 == 0) {
            layoutParams2.setMarginStart(is4.a.b(context, 6));
        } else {
            layoutParams2.setMarginStart(is4.a.c(context, 0));
        }
        frameLayout.setLayoutParams(layoutParams2);
        holder.f317980e.setText(((b4) arrayList.get(i16)).f318010a);
        b4 b4Var = (b4) ph5.n0.Y(arrayList, i16);
        if (b4Var != null) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Jd(1, 10, ph5.c1.j(new oh5.l("recommend_comment_type", String.valueOf(b4Var.a())), new oh5.l("recommend_comment", b4Var.f318010a), new oh5.l(oa.b.SOURCE, "2")));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.asz, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        a4 a4Var = new a4(viewInflate);
        sj.a(a4Var.f317980e);
        return a4Var;
    }

    public final void w(String str) {
        Object next;
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        ArrayList arrayList = this.f318121e;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((b4) next).f318011b == 0) {
                    break;
                }
            }
        }
        if (((b4) next) != null) {
            int size = arrayList.size() - 1;
            if (size < 0) {
                size = 0;
            }
            this.f318124h = str;
            String str2 = this.f318126m;
            if (!(!(str2 == null || str2.length() == 0))) {
                str2 = null;
            }
            f0Var = oh5.f0.f319900a;
            if (str2 != null) {
                if (str == null) {
                    this.f318125i = true;
                    String str3 = ((b4) arrayList.get(size)).f318010a;
                    String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47405da0, str2);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    if (!kotlin.jvm.internal.o.b(str3, wk5.n0.q0(string).toString())) {
                        b4 b4Var = (b4) arrayList.get(size);
                        String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47405da0, str2);
                        kotlin.jvm.internal.o.f(string2, "getString(...)");
                        String string3 = wk5.n0.q0(string2).toString();
                        b4Var.getClass();
                        kotlin.jvm.internal.o.g(string3, "<set-?>");
                        b4Var.f318010a = string3;
                        notifyItemChanged(size);
                    }
                } else {
                    this.f318125i = false;
                    String strR = wk5.i0.r(str, "<%@>", str2, false);
                    if (!kotlin.jvm.internal.o.b(((b4) arrayList.get(size)).f318010a, strR)) {
                        b4 b4Var2 = (b4) arrayList.get(size);
                        b4Var2.getClass();
                        b4Var2.f318010a = strR;
                        notifyItemChanged(size);
                    }
                }
                f0Var2 = f0Var;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                this.f318125i = true;
                b4 b4Var3 = (b4) arrayList.get(size);
                String string4 = this.f318120d.getResources().getString(R.string.deu);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                b4Var3.getClass();
                b4Var3.f318010a = string4;
            }
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFastCommentAdapter", "no poi item", null);
        }
    }

    public final void x(a72 a72Var) {
        ArrayList arrayList = this.f318121e;
        int size = arrayList.size() - 1;
        if (size < 0) {
            size = 0;
        }
        if (a72Var != null) {
            String string = a72Var.getString(2);
            this.f318126m = string;
            if (string != null) {
                String str = this.f318124h;
                oh5.f0 f0Var = null;
                if (!(!(str == null || str.length() == 0))) {
                    str = null;
                }
                if (str != null) {
                    this.f318125i = false;
                    String strR = wk5.i0.r(str, "<%@>", string, false);
                    if (!kotlin.jvm.internal.o.b(((b4) arrayList.get(size)).f318010a, strR)) {
                        b4 b4Var = (b4) arrayList.get(size);
                        b4Var.getClass();
                        b4Var.f318010a = strR;
                        notifyItemChanged(size);
                    }
                    f0Var = oh5.f0.f319900a;
                }
                if (f0Var == null) {
                    this.f318125i = true;
                    String str2 = ((b4) arrayList.get(size)).f318010a;
                    String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47405da0, string);
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    if (kotlin.jvm.internal.o.b(str2, wk5.n0.q0(string2).toString())) {
                        return;
                    }
                    b4 b4Var2 = (b4) arrayList.get(size);
                    String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47405da0, string);
                    kotlin.jvm.internal.o.f(string3, "getString(...)");
                    String string4 = wk5.n0.q0(string3).toString();
                    b4Var2.getClass();
                    kotlin.jvm.internal.o.g(string4, "<set-?>");
                    b4Var2.f318010a = string4;
                    notifyItemChanged(size);
                }
            }
        }
    }
}
