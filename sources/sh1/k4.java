package sh1;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.component.ClickableLinearLayout;
import com.tencent.mm.plugin.backup.roambackup.ui.component.TaskStatusCardView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class k4 extends androidx.recyclerview.widget.c2 implements bh1.c {

    /* renamed from: i, reason: collision with root package name */
    public static TextAppearanceSpan f356285i = new TextAppearanceSpan(com.tencent.mm.sdk.platformtools.a3.f181960a, R.style.f50030yc);

    /* renamed from: m, reason: collision with root package name */
    public static final y3 f356286m = new y3();

    /* renamed from: n, reason: collision with root package name */
    public static TextAppearanceSpan f356287n = new TextAppearanceSpan(com.tencent.mm.sdk.platformtools.a3.f181960a, R.style.f50029yb);

    /* renamed from: o, reason: collision with root package name */
    public static final String f356288o;

    /* renamed from: p, reason: collision with root package name */
    public static final z3 f356289p;

    /* renamed from: d, reason: collision with root package name */
    public a4 f356290d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f356291e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public long f356292f = -1;

    /* renamed from: g, reason: collision with root package name */
    public long f356293g = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f356294h = -1;

    static {
        new PorterDuffColorFilter(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.FG_1), PorterDuff.Mode.SRC_IN);
        f356288o = com.tencent.mm.sdk.platformtools.a3.j(R.string.mvc);
        f356289p = new z3();
    }

    public final void A(b4 b4Var, com.tencent.wechat.aff.affroam.g gVar, com.tencent.wechat.aff.affroam.q0 q0Var) {
        if (q0Var != com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_DELETING) {
            oh5.l lVarA = com.tencent.mm.plugin.backup.roambackup.b.f87146a.a(gVar.f202440d);
            if ((lVarA != null ? (com.tencent.mm.plugin.backup.roambackup.a) lVarA.f319907d : null) != com.tencent.mm.plugin.backup.roambackup.a.f87139e) {
                b4Var.f356177h.setAlpha(1.0f);
                b4Var.f356177h.setInterceptTouch(false);
                return;
            }
        }
        b4Var.f356177h.setAlpha(0.5f);
        b4Var.f356177h.setInterceptTouch(true);
    }

    @Override // bh1.c
    public void E2(jh1.f0 task, float f16) {
        kotlin.jvm.internal.o.g(task, "task");
        ah0.v.V(new h4(this, task, f16));
    }

    @Override // bh1.c
    public void a2(jh1.j0 task, com.tencent.wechat.aff.affroam.q0 state, jh1.i0 error) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(error, "error");
        ah0.v.V(new i4(this, task, com.tencent.mm.plugin.backup.roambackup.q0.f87256a.k(task.a()), state, error));
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f356291e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.duu, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        b4 b4Var = new b4(viewInflate);
        viewInflate.setTag(b4Var);
        c4 c4Var = new c4(this);
        TaskStatusCardView taskStatusCardView = b4Var.f356178i;
        taskStatusCardView.setTaskChangeCallback(c4Var);
        taskStatusCardView.f87340w = b4Var;
        taskStatusCardView.setOnClickListener(null);
        b4Var.f356173d.setOnClickListener(new d4(b4Var, this));
        TextView textView = b4Var.f356175f;
        textView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        textView.getPaint().setStrokeWidth(1.25f);
        b4Var.f356179m.setOnClickListener(new e4(b4Var, this));
        b4Var.f356180n.setOnClickListener(new f4(b4Var, this));
        b4Var.f356181o.setOnClickListener(new g4(b4Var, this));
        return b4Var;
    }

    public final void v(long j16) {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "expand package by id=" + j16, null);
        Iterator it = this.f356291e.iterator();
        int i17 = 0;
        while (true) {
            i16 = -1;
            if (!it.hasNext()) {
                i17 = -1;
                break;
            } else {
                if (((com.tencent.wechat.aff.affroam.g) it.next()).f202440d == j16) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        if (i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectPackageUI", "Fail to get package by id=" + j16, null);
            return;
        }
        Iterator it5 = this.f356291e.iterator();
        int i18 = 0;
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            if (((com.tencent.wechat.aff.affroam.g) it5.next()).f202440d == this.f356294h) {
                i16 = i18;
                break;
            }
            i18++;
        }
        y(j16);
        if (i16 >= 0) {
            notifyItemChanged(i16);
        }
        notifyItemChanged(i17);
        a4 a4Var = this.f356290d;
        if (a4Var != null) {
            ((r4) a4Var).a(i17);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b4 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f356291e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        com.tencent.wechat.aff.affroam.g gVar = (com.tencent.wechat.aff.affroam.g) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "onBindViewHolder pkgId=" + gVar.f202440d + ", option=" + gVar.f202446m, null);
        ih1.c cVar = ih1.d.f270020i;
        com.tencent.wechat.aff.affroam.u uVar = gVar.f202443g;
        kotlin.jvm.internal.o.f(uVar, "getTargetDevice(...)");
        ih1.d dVarA = cVar.a(uVar);
        String strA = zg1.c.f444641a.a(gVar);
        SpannableString spannableString = new SpannableString(strA);
        spannableString.setSpan(f356285i, 0, strA.length(), 33);
        TextView textView = holder.f356175f;
        textView.setText(spannableString);
        if ((gVar.f202446m & 1) != 0) {
            textView.append(" ");
            String str = f356288o;
            SpannableString spannableString2 = new SpannableString(str);
            spannableString2.setSpan(f356287n, 0, str.length(), 33);
            spannableString2.setSpan(f356289p, 0, str.length(), 33);
            spannableString2.setSpan(f356286m, 0, str.length(), 33);
            textView.append(spannableString2);
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        int iOrdinal = dVarA.f270022b.ordinal();
        WeImageView weImageView = holder.f356174e;
        if (iOrdinal == 0 || iOrdinal == 1) {
            weImageView.setImageResource(R.raw.icons_outlined_display_backup);
        } else if (iOrdinal != 2) {
            weImageView.setImageResource(R.raw.icons_outlined_usb);
        } else {
            weImageView.setImageResource(R.raw.icons_outlined_usb);
        }
        jh1.j0 j0VarD = jh1.i1.f279987a.d(gVar.f202440d);
        oh5.l lVarD = j0VarD.d();
        com.tencent.wechat.aff.affroam.q0 q0Var = (com.tencent.wechat.aff.affroam.q0) lVarD.f319907d;
        jh1.i0 i0Var = (jh1.i0) lVarD.f319908e;
        long j16 = this.f356294h;
        long j17 = gVar.f202440d;
        ClickableLinearLayout clickableLinearLayout = holder.f356177h;
        if (j16 == j17) {
            clickableLinearLayout.setVisibility(0);
            holder.f356178i.x(gVar, j0VarD, q0Var, i0Var, true);
            A(holder, gVar, q0Var);
        } else {
            clickableLinearLayout.setVisibility(8);
            holder.f356178i.x(gVar, j0VarD, q0Var, i0Var, false);
        }
        int itemCount = getItemCount();
        WeImageView weImageView2 = holder.f356176g;
        if (itemCount == 1) {
            weImageView2.setVisibility(8);
            this.f356292f = -1L;
            this.f356293g = -1L;
            return;
        }
        weImageView2.setVisibility(0);
        long j18 = this.f356292f;
        long j19 = gVar.f202440d;
        if (j18 == j19) {
            this.f356292f = -1L;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = weImageView2.animate();
            viewPropertyAnimatorAnimate.cancel();
            weImageView2.setRotation(0.0f);
            viewPropertyAnimatorAnimate.rotation(180.0f);
            viewPropertyAnimatorAnimate.setDuration(300L);
            viewPropertyAnimatorAnimate.start();
            return;
        }
        if (this.f356293g != j19) {
            weImageView2.setRotation(this.f356294h != j19 ? 0.0f : 180.0f);
            return;
        }
        this.f356293g = -1L;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = weImageView2.animate();
        viewPropertyAnimatorAnimate2.cancel();
        weImageView2.setRotation(180.0f);
        viewPropertyAnimatorAnimate2.rotation(0.0f);
        viewPropertyAnimatorAnimate2.setDuration(300L);
        viewPropertyAnimatorAnimate2.start();
    }

    public final void x(long j16) {
        Iterator it = this.f356291e.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((com.tencent.wechat.aff.affroam.g) it.next()).f202440d == j16) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        if (i16 >= 0) {
            this.f356291e.remove(i16);
            notifyItemRemoved(i16);
            if (this.f356291e.size() == 1) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                j4 j4Var = new j4(this);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(j4Var, 150L, false);
            }
        }
    }

    public final void y(long j16) {
        long j17 = this.f356294h;
        if (j16 != j17) {
            if (j17 >= 0) {
                this.f356293g = j17;
            }
            if (j16 >= 0) {
                this.f356292f = j16;
            }
        }
        this.f356294h = j16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.tencent.mm.plugin.backup.roambackup.ui.component.TaskStatusCardView, ph1.z0] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [jh1.j0] */
    /* JADX WARN: Type inference failed for: r8v14 */
    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List payloads) {
        b4 holder = (b4) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        Object[] objArr = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "onBindViewHolder, payload.size = " + payloads.size(), null);
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i16);
            return;
        }
        Object obj = this.f356291e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        com.tencent.wechat.aff.affroam.g gVar = (com.tencent.wechat.aff.affroam.g) obj;
        for (Object obj2 : payloads) {
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "onBindViewHolder, notifyType=" + list.get(0), objArr);
            Object obj3 = list.get(0);
            boolean zB = kotlin.jvm.internal.o.b(obj3, 1);
            ?? r132 = holder.f356178i;
            if (zB) {
                Object obj4 = list.get(2);
                ?? r86 = obj4 instanceof jh1.f0 ? (jh1.f0) obj4 : objArr;
                if (r86 == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectPackageUI", "onBindViewHolder with payloads, Fail to get task by pkgId=" + gVar.f202440d, objArr);
                    return;
                } else {
                    Object obj5 = list.get(1);
                    kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.Float");
                    r132.u(((Float) obj5).floatValue(), r86);
                }
            } else if (kotlin.jvm.internal.o.b(obj3, 0)) {
                boolean z16 = this.f356294h == gVar.f202440d;
                TaskStatusCardView taskStatusCardView = holder.f356178i;
                Object obj6 = list.get(3);
                kotlin.jvm.internal.o.e(obj6, "null cannot be cast to non-null type com.tencent.mm.plugin.backup.roambackup.task.IRoamTask");
                jh1.j0 j0Var = (jh1.j0) obj6;
                Object obj7 = list.get(1);
                kotlin.jvm.internal.o.e(obj7, "null cannot be cast to non-null type com.tencent.wechat.aff.affroam.AffRoamTaskState");
                com.tencent.wechat.aff.affroam.q0 q0Var = (com.tencent.wechat.aff.affroam.q0) obj7;
                Object obj8 = list.get(2);
                kotlin.jvm.internal.o.e(obj8, "null cannot be cast to non-null type com.tencent.mm.plugin.backup.roambackup.task.IRoamTask.ErrorType");
                taskStatusCardView.x(gVar, j0Var, q0Var, (jh1.i0) obj8, z16);
                if (z16) {
                    Object obj9 = list.get(1);
                    kotlin.jvm.internal.o.e(obj9, "null cannot be cast to non-null type com.tencent.wechat.aff.affroam.AffRoamTaskState");
                    A(holder, gVar, (com.tencent.wechat.aff.affroam.q0) obj9);
                }
            } else if (!kotlin.jvm.internal.o.b(obj3, 2)) {
                onBindViewHolder(holder, i16);
            } else {
                if (this.f356294h != gVar.f202440d) {
                    return;
                }
                Object obj10 = list.get(1);
                kotlin.jvm.internal.o.e(obj10, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) obj10).floatValue();
                if (r132.f87343z) {
                    r132.f327313g.setProgress((int) (fFloatValue * 100));
                } else {
                    r132.f87341x.setText(r132.B + ' ' + ((int) (fFloatValue * 100)) + '%');
                }
            }
            objArr = null;
        }
    }
}
