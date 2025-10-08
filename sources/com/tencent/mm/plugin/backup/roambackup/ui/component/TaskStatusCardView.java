package com.tencent.mm.plugin.backup.roambackup.ui.component;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.a;
import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.plugin.backup.roambackup.u;
import com.tencent.mm.plugin.backup.roambackup.v1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.e2;
import com.tencent.wechat.aff.affroam.g;
import com.tencent.wechat.aff.affroam.o0;
import com.tencent.wechat.aff.affroam.r0;
import di5.l;
import ih1.d;
import io.flutter.embedding.android.KeyboardMap;
import java.util.Arrays;
import jh1.c1;
import jh1.f0;
import jh1.i0;
import jh1.i1;
import jh1.j0;
import jh1.v0;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph1.m1;
import ph1.n1;
import ph1.o1;
import ph1.z0;
import sh1.b4;
import tw4.h4;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/component/TaskStatusCardView;", "Lph1/z0;", "Landroid/view/View$OnClickListener;", "l", "Loh5/f0;", "setOnClickListener", "Lkotlin/Function1;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ldi5/l;", "getTaskChangeCallback", "()Ldi5/l;", "setTaskChangeCallback", "(Ldi5/l;)V", "taskChangeCallback", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TaskStatusCardView extends z0 {

    /* renamed from: A */
    public l taskChangeCallback;
    public String B;

    /* renamed from: v */
    public View.OnClickListener f87339v;

    /* renamed from: w */
    public b4 f87340w;

    /* renamed from: x */
    public final StatusWithIconView f87341x;

    /* renamed from: y */
    public final LinearLayout f87342y;

    /* renamed from: z */
    public boolean f87343z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskStatusCardView(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 0, 12, null);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }

    @Override // ph1.z0
    public void d(g pkgInfo, f0 task, d device, i0 error) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        o.g(error, "error");
        if (this.f87343z) {
            super.d(pkgInfo, task, device, error);
            return;
        }
        StatusWithIconView statusWithIconView = this.f87341x;
        StatusWithIconView.e(statusWithIconView, R.drawable.cwp, null, 2, null);
        statusWithIconView.setText(R.string.my_);
    }

    @Override // ph1.z0
    public void e(g pkgInfo, j0 task, d device, int i16) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        if (this.f87343z) {
            super.e(pkgInfo, task, device, i16);
            return;
        }
        r();
        StatusWithIconView statusWithIconView = this.f87341x;
        statusWithIconView.a();
        w(pkgInfo, statusWithIconView.getF87336e());
    }

    @Override // ph1.z0
    public void f(g pkgInfo, j0 task, d device, int i16) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        if (this.f87343z) {
            super.f(pkgInfo, task, device, i16);
            return;
        }
        StatusWithIconView statusWithIconView = this.f87341x;
        statusWithIconView.c();
        statusWithIconView.setText(R.string.mzo);
    }

    @Override // ph1.z0
    public void g(g pkgInfo, f0 task, d device, i0 error) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        o.g(error, "error");
        if (this.f87343z) {
            super.g(pkgInfo, task, device, error);
            return;
        }
        boolean z16 = task.f279943b == r0.AFFROAM_TASK_TYPE_AUTO_BACKUP;
        boolean z17 = (task instanceof v0) && ((v0) task).f280023x;
        boolean z18 = z16 && task.p();
        if (z16 && !z18 && !z17) {
            q(pkgInfo, task, device, -1);
            return;
        }
        if (!z16 || z18) {
            StatusWithIconView.e(this.f87341x, R.drawable.cwp, null, 2, null);
        } else {
            this.f87341x.d(R.raw.exclamation_mark_circle_regular, new PorterDuffColorFilter(getContext().getColor(R.color.FG_1), PorterDuff.Mode.SRC_IN));
        }
        if (z16) {
            this.f87341x.setText(R.string.mzm);
        } else {
            this.f87341x.setText(R.string.n03);
        }
    }

    public final l getTaskChangeCallback() {
        return this.taskChangeCallback;
    }

    @Override // ph1.z0
    public void h(g pkgInfo, f0 task, d device, i0 error) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        o.g(error, "error");
        if (this.f87343z) {
            super.h(pkgInfo, task, device, error);
            return;
        }
        StatusWithIconView statusWithIconView = this.f87341x;
        StatusWithIconView.e(statusWithIconView, R.drawable.cwp, null, 2, null);
        statusWithIconView.setText(R.string.a8c);
    }

    @Override // ph1.z0
    public void i(g pkgInfo, j0 task, d device, a extState, Object obj) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        o.g(extState, "extState");
        if (this.f87343z) {
            super.i(pkgInfo, task, device, extState, obj);
            return;
        }
        int iOrdinal = extState.ordinal();
        StatusWithIconView statusWithIconView = this.f87341x;
        if (iOrdinal == 0) {
            String strC = obj instanceof Boolean ? ((Boolean) obj).booleanValue() ? v1.f87494a : v1.f87495b : c(task);
            StatusWithIconView.e(statusWithIconView, R.drawable.cwp, null, 2, null);
            TextView textView = statusWithIconView.f87336e;
            textView.setText(statusWithIconView.getContext().getString(R.string.n08, Arrays.copyOf(new Object[]{strC}, 1)));
            textView.setVisibility(0);
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.backup.roambackup.listeners.DeleteParams");
        bh1.a aVar = (bh1.a) obj;
        if (aVar.f15869e) {
            statusWithIconView.a();
            statusWithIconView.setText(R.string.mvu);
            return;
        }
        String string = getContext().getString(R.string.mya);
        o.f(string, "getString(...)");
        this.B = string;
        int i16 = (int) (aVar.f15868d * 100);
        statusWithIconView.c();
        statusWithIconView.setText(this.B + ' ' + i16 + '%');
    }

    @Override // ph1.z0
    public void j(g pkgInfo, j0 task, d device, int i16) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        if (this.f87343z) {
            super.j(pkgInfo, task, device, i16);
            return;
        }
        StatusWithIconView statusWithIconView = this.f87341x;
        statusWithIconView.b();
        Context context = getContext();
        o.f(context, "getContext(...)");
        String string = context.getString(R.string.n0b);
        o.f(string, "getString(...)");
        statusWithIconView.setText(string);
        statusWithIconView.setTextColorRes(R.color.Brand_100);
    }

    @Override // ph1.z0
    public void k(g pkgInfo, j0 task, d device, int i16) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        if (this.f87343z) {
            super.k(pkgInfo, task, device, i16);
            return;
        }
        StatusWithIconView statusWithIconView = this.f87341x;
        statusWithIconView.a();
        w(pkgInfo, statusWithIconView.getF87336e());
    }

    @Override // ph1.z0
    public void l(g pkgInfo, f0 task, d device, i0 error) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        o.g(error, "error");
        if (this.f87343z) {
            super.l(pkgInfo, task, device, error);
            return;
        }
        r0 r0Var = r0.AFFROAM_TASK_TYPE_AUTO_BACKUP;
        StatusWithIconView statusWithIconView = this.f87341x;
        if (task.f279943b == r0Var) {
            statusWithIconView.d(R.raw.exclamation_mark_circle_regular, new PorterDuffColorFilter(getContext().getColor(R.color.FG_1), PorterDuff.Mode.SRC_IN));
        } else {
            StatusWithIconView.e(statusWithIconView, R.drawable.cwp, null, 2, null);
        }
        statusWithIconView.setText(R.string.mzl);
    }

    @Override // ph1.z0
    public void m(g pkgInfo, j0 task, d device, int i16) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        if (this.f87343z) {
            super.m(pkgInfo, task, device, i16);
            return;
        }
        StatusWithIconView statusWithIconView = this.f87341x;
        statusWithIconView.c();
        Context context = getContext();
        o.f(context, "getContext(...)");
        String string = context.getString(R.string.myb, ((f0) task) instanceof c1 ? v1.f87495b : v1.f87494a);
        o.f(string, "getString(...)");
        statusWithIconView.setText(string);
    }

    @Override // ph1.z0
    public void n(g pkgInfo, f0 task, d device, i0 error) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        o.g(error, "error");
        if (this.f87343z) {
            super.n(pkgInfo, task, device, error);
            return;
        }
        boolean z16 = task.f279943b == r0.AFFROAM_TASK_TYPE_AUTO_BACKUP;
        boolean z17 = (task instanceof v0) && ((v0) task).f280023x;
        boolean z18 = z16 && task.p();
        if (z16 && !z18 && !z17) {
            q(pkgInfo, task, device, -1);
            return;
        }
        if (!z16 || z18) {
            StatusWithIconView.e(this.f87341x, R.drawable.cwp, null, 2, null);
        } else {
            this.f87341x.d(R.raw.exclamation_mark_circle_regular, new PorterDuffColorFilter(getContext().getColor(R.color.FG_1), PorterDuff.Mode.SRC_IN));
        }
        StatusWithIconView statusWithIconView = this.f87341x;
        Object[] objArr = {c(task)};
        statusWithIconView.getClass();
        TextView textView = statusWithIconView.f87336e;
        textView.setText(statusWithIconView.getContext().getString(R.string.n08, Arrays.copyOf(objArr, 1)));
        textView.setVisibility(0);
    }

    @Override // ph1.z0
    public void o(g pkgInfo, j0 task, i0 error, d device, int i16) {
        String string;
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(error, "error");
        o.g(device, "device");
        if (this.f87343z) {
            super.o(pkgInfo, task, error, device, i16);
            return;
        }
        StatusWithIconView statusWithIconView = this.f87341x;
        statusWithIconView.b();
        Context context = getContext();
        o.f(context, "getContext(...)");
        f0 f0Var = (f0) task;
        if (f0Var instanceof c1) {
            string = context.getString(R.string.myc);
            o.d(string);
        } else if (f0Var.o()) {
            string = context.getString(R.string.my8);
            o.d(string);
        } else {
            string = context.getString(R.string.my9);
            o.d(string);
        }
        this.B = string;
        e2 e2Var = f0Var.f279946e;
        statusWithIconView.setText(this.B + ' ' + ((int) ((e2Var != null ? e2Var.b() : 0.0f) * 100)) + '%');
        statusWithIconView.setTextColorRes(R.color.Brand_100);
    }

    @Override // ph1.z0
    public void p(g pkgInfo, f0 task, d device) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        if (task.f279946e == null) {
            i1.f279987a.i(pkgInfo.f202440d);
            return;
        }
        String strB = device.b();
        m2.j("TaskStatusCardView", "popupConfirmStopMenu, taskType=" + task.f279943b + ", deviceName=" + strB, null);
        if (task.o()) {
            i1 i1Var = i1.f279987a;
            long j16 = task.f279950i;
            i1Var.i(j16);
            xg1.a.f423373a.b(j16, 86400000L);
            q0.f87256a.q(j16);
            return;
        }
        int i16 = task instanceof c1 ? R.string.ab0 : R.string.mwq;
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1(getContext(), 1, true);
        h4 h4Var = new h4(getContext(), 0, 0);
        int color = getContext().getColor(R.color.Red_100);
        h4Var.f367663s = i16;
        h4Var.f367657m = color;
        i1Var2.f198461i = new m1(h4Var);
        i1Var2.f198469q = new n1(h4Var, task);
        String string = task instanceof v0 ? getContext().getString(R.string.mws, strB) : getContext().getString(R.string.mwt);
        o.d(string);
        i1Var2.q(string, 17, 0);
        i1Var2.u();
    }

    @Override // ph1.z0
    public void q(g pkgInfo, j0 task, d device, int i16) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(device, "device");
        if (this.f87343z) {
            super.q(pkgInfo, task, device, i16);
            return;
        }
        StatusWithIconView statusWithIconView = this.f87341x;
        statusWithIconView.a();
        w(pkgInfo, statusWithIconView.getF87336e());
    }

    @Override // ph1.z0
    public void r() {
        boolean z16 = this.f87343z;
        LinearLayout linearLayout = this.f87342y;
        StatusWithIconView statusWithIconView = this.f87341x;
        if (z16) {
            linearLayout.setVisibility(0);
            statusWithIconView.setVisibility(8);
            statusWithIconView.a();
            super.r();
            return;
        }
        linearLayout.setVisibility(8);
        statusWithIconView.setVisibility(0);
        statusWithIconView.setTextColorRes(R.color.adg);
        getIconSquare().clearAnimation();
        setNeedRotateAnimation(false);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f87339v = onClickListener;
        super.setOnClickListener(new o1(this));
    }

    public final void setTaskChangeCallback(l lVar) {
        this.taskChangeCallback = lVar;
    }

    @Override // ph1.z0
    public void u(float f16, j0 task) {
        o.g(task, "task");
        if (this.f87343z) {
            super.u(f16, task);
            return;
        }
        this.f87341x.setText(this.B + ' ' + ((int) (f16 * 100)) + '%');
    }

    public final void w(g gVar, TextView textView) {
        long j16 = 1000;
        long j17 = (gVar.f202448o.f202452e & KeyboardMap.kValueMask) * j16;
        if (j17 <= 0) {
            textView.setText(R.string.mzz);
            return;
        }
        o0 o0VarH = u.f87310a.d().h(gVar.f202440d);
        long j18 = o0VarH.f202523g * j16;
        long j19 = o0VarH.f202521e;
        m2.j("TaskStatusCardView", "pkgId = " + gVar.f202440d + ",lastBackupUpdateTime=" + j18 + ", lastStopOrErrorTime=" + j19 + ", timestamp=" + j17, null);
        if (j18 <= 0) {
            textView.setText(textView.getContext().getString(R.string.o4z, qp4.m1.f(getContext(), j17, true)));
        } else if (j19 >= j18) {
            textView.setText(textView.getContext().getString(R.string.o4y, qp4.m1.f(getContext(), j19, true)));
        } else if (System.currentTimeMillis() - j18 < 60000) {
            textView.setText(R.string.mwa);
        } else {
            textView.setText(qp4.m1.f(getContext(), j18, true));
        }
    }

    public final void x(g pkgInfo, j0 task, com.tencent.wechat.aff.affroam.q0 state, i0 error, boolean z16) {
        o.g(pkgInfo, "pkgInfo");
        o.g(task, "task");
        o.g(state, "state");
        o.g(error, "error");
        this.f87343z = z16;
        v(pkgInfo, task, state, error);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskStatusCardView(Context context, AttributeSet attrs, int i16) {
        this(context, attrs, i16, 0, 8, null);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TaskStatusCardView(Context context, AttributeSet attrs, int i16, int i17, int i18, i iVar) {
        i16 = (i18 & 4) != 0 ? 0 : i16;
        i17 = (i18 & 8) != 0 ? 0 : i17;
        o.g(context, "context");
        o.g(attrs, "attrs");
        super(context, attrs, i16, i17);
        View viewFindViewById = findViewById(R.id.s85);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87341x = (StatusWithIconView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.s7u);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87342y = (LinearLayout) viewFindViewById2;
        this.B = "";
    }
}
