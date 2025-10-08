package ph1;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.v1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.loading.MMProgressLoading;
import com.tencent.wechat.aff.affroam.e2;

/* loaded from: classes7.dex */
public abstract class z0 extends FrameLayout {

    /* renamed from: d */
    public boolean f327310d;

    /* renamed from: e */
    public final ImageView f327311e;

    /* renamed from: f */
    public final ImageView f327312f;

    /* renamed from: g */
    public final MMProgressLoading f327313g;

    /* renamed from: h */
    public final TextView f327314h;

    /* renamed from: i */
    public final ProgressBar f327315i;

    /* renamed from: m */
    public final TextView f327316m;

    /* renamed from: n */
    public final TextView f327317n;

    /* renamed from: o */
    public final Button f327318o;

    /* renamed from: p */
    public final Button f327319p;

    /* renamed from: q */
    public final Button f327320q;

    /* renamed from: r */
    public boolean f327321r;

    /* renamed from: s */
    public final oh5.g f327322s;

    /* renamed from: t */
    public ValueAnimator f327323t;

    /* renamed from: u */
    public ObjectAnimator f327324u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Context context, AttributeSet attrs, int i16, int i17) {
        super(context, attrs, i16, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f327322s = oh5.h.a(new y(context));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, yi.t.f437017c);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId == 0) {
            throw new IllegalArgumentException("BaseTaskStatusView must have a valid layoutResource");
        }
        View viewInflate = LayoutInflater.from(context).inflate(resourceId, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.s7y);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f327311e = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.s7z);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f327312f = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.s81);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f327313g = (MMProgressLoading) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.s84);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f327314h = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.s82);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f327315i = (ProgressBar) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.s83);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f327316m = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.s7x);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById7;
        this.f327317n = textView;
        View viewFindViewById8 = viewInflate.findViewById(R.id.s7v);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f327318o = (Button) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.s7w);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f327319p = (Button) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.s80);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f327320q = (Button) viewFindViewById10;
        textView.setMovementMethod(new LinkMovementMethod());
        textView.setHighlightColor(0);
    }

    private final Animation getInfiniteRotate() {
        return (Animation) ((oh5.n) this.f327322s).getValue();
    }

    public final oh5.l a(com.tencent.wechat.aff.affroam.g pkgInfo, ih1.d device, boolean z16) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(device, "device");
        m2.j("MicroMsg.BaseTaskStatusView", "checkPermissionAndStartTask, pkgId=" + pkgInfo.f202440d + ", isBackup=" + z16, null);
        yg1.q qVar = yg1.q.f436621a;
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        if (!qVar.a((MMFragmentActivity) context, device, new x(pkgInfo, z16))) {
            m2.s("MicroMsg.BaseTaskStatusView", "[checkPermissionAndStartTask] permission denied. pkgId=" + pkgInfo.f202440d + ", isBackup=" + z16, null);
            return new oh5.l(null, Boolean.TRUE);
        }
        jh1.d1 d1VarG = z16 ? jh1.i1.f279987a.g(pkgInfo) : jh1.i1.f279987a.h(pkgInfo, ph5.p0.f327427d);
        m2.j("MicroMsg.BaseTaskStatusView", "[checkPermissionAndStartTask] result = " + d1VarG + '.', null);
        int iOrdinal = d1VarG.ordinal();
        if (iOrdinal == 0) {
            jh1.j0 j0VarD = jh1.i1.f279987a.d(pkgInfo.f202440d);
            if (j0VarD instanceof jh1.v0) {
                jh1.v0 v0Var = (jh1.v0) j0VarD;
                if (v0Var.f279943b == com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_AUTO_BACKUP) {
                    v0Var.f280023x = true;
                }
            }
            return new oh5.l(d1VarG, Boolean.FALSE);
        }
        int i16 = R.string.n0p;
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                i16 = R.string.n0q;
            } else if (iOrdinal != 3) {
                throw new oh5.j();
            }
        }
        Context context2 = getContext();
        int i17 = c4.f198366n;
        b4 b4Var = new b4(context2);
        b4Var.d(i16);
        b4Var.b(R.raw.icons_filled_info);
        b4Var.c();
        return new oh5.l(d1VarG, Boolean.FALSE);
    }

    public final int b(ih1.d dVar, jh1.j0 j0Var) {
        int iOrdinal = dVar.f270022b.ordinal();
        return (iOrdinal == 0 || iOrdinal == 1) ? ((j0Var instanceof jh1.c1) || (this.f327310d && (j0Var instanceof jh1.g0))) ? j0Var.b() ? R.drawable.icon_restore_from_computer_doing : R.drawable.icon_restore_from_computer_default : j0Var.b() ? R.drawable.icon_backup_to_computer_doing : R.drawable.icon_backup_to_computer_default : iOrdinal != 2 ? ((j0Var instanceof jh1.c1) || (this.f327310d && (j0Var instanceof jh1.g0))) ? j0Var.b() ? R.drawable.icon_restore_from_cloud_doing : R.drawable.icon_restore_from_cloud_default : j0Var.b() ? R.drawable.icon_backup_to_cloud_doing : R.drawable.icon_backup_to_cloud_default : ((j0Var instanceof jh1.c1) || (this.f327310d && (j0Var instanceof jh1.g0))) ? j0Var.b() ? R.drawable.icon_restore_from_usb_doing : R.drawable.icon_restore_from_usb_default : j0Var.b() ? R.drawable.icon_backup_to_usb_doing : R.drawable.icon_backup_to_usb_default;
    }

    public final String c(jh1.j0 task) {
        kotlin.jvm.internal.o.g(task, "task");
        if ((task instanceof jh1.g0) && this.f327310d) {
            String str = v1.f87494a;
            return v1.f87495b;
        }
        if (task instanceof jh1.c1) {
            String str2 = v1.f87494a;
            return v1.f87495b;
        }
        String str3 = v1.f87494a;
        return v1.f87494a;
    }

    public void d(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.f0 task, ih1.d device, jh1.i0 error) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(device, "device");
        kotlin.jvm.internal.o.g(error, "error");
        m2.j("MicroMsg.BaseTaskStatusView", "[onAutoBackupConsecutiveFail] pkgId=" + task.f279950i + ", error=" + error, null);
        ImageView imageView = this.f327312f;
        imageView.setVisibility(0);
        imageView.setImageResource(R.drawable.cwp);
        this.f327314h.setText(R.string.n00);
        TextView textView = this.f327317n;
        textView.setVisibility(0);
        t(textView, pkgInfo);
        Button button = this.f327319p;
        button.setVisibility(0);
        button.setText(R.string.mwo);
        button.setOnClickListener(new z(this, pkgInfo, device));
        Button button2 = this.f327320q;
        button2.setVisibility(0);
        button2.setText(R.string.a72);
        button2.setOnClickListener(new a0(task, this, pkgInfo, device));
    }

    public void e(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.j0 task, ih1.d device, int i16) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(device, "device");
        ImageView imageView = this.f327312f;
        imageView.setVisibility(0);
        imageView.setImageResource(R.raw.checkbox_selected_filled);
        this.f327314h.setText(getContext().getString(R.string.mzy, c(task)));
        if (task instanceof jh1.c1) {
            long jM = ((jh1.c1) task).m();
            m2.j("MicroMsg.BaseTaskStatusView", "onCompletedState failConvCount=" + jM, null);
            if (jM > 0) {
                TextView textView = this.f327317n;
                textView.setVisibility(0);
                textView.setText(getContext().getString(R.string.o5n, Long.valueOf(jM)));
            }
        }
    }

    public void f(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.j0 task, ih1.d device, int i16) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(device, "device");
        ImageView imageView = this.f327312f;
        imageView.setVisibility(0);
        imageView.setImageResource(R.raw.spinner_48_outer_holo);
        imageView.startAnimation(getInfiniteRotate());
        this.f327321r = true;
        this.f327314h.setText(R.string.mzo);
        TextView textView = this.f327317n;
        textView.setVisibility(0);
        textView.setText(getContext().getString(R.string.mzq, c(task)));
        Button button = this.f327320q;
        button.setVisibility(0);
        button.setText(R.string.mvh);
        button.setOnClickListener(new b0(this, pkgInfo, task, device));
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0299  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(com.tencent.wechat.aff.affroam.g r18, jh1.f0 r19, ih1.d r20, jh1.i0 r21) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ph1.z0.g(com.tencent.wechat.aff.affroam.g, jh1.f0, ih1.d, jh1.i0):void");
    }

    public final boolean getDummyAsRestore() {
        return this.f327310d;
    }

    public final Button getGreenBtn() {
        return this.f327318o;
    }

    public final Button getGreyBtn() {
        return this.f327319p;
    }

    public final TextView getHintTv() {
        return this.f327317n;
    }

    public final ImageView getIconRectangle() {
        return this.f327311e;
    }

    public final ImageView getIconSquare() {
        return this.f327312f;
    }

    public final Button getLinkBtn() {
        return this.f327320q;
    }

    public final MMProgressLoading getLoadingProgress() {
        return this.f327313g;
    }

    public final boolean getNeedRotateAnimation() {
        return this.f327321r;
    }

    public final ProgressBar getProgressBar() {
        return this.f327315i;
    }

    public final TextView getProgressHintTv() {
        return this.f327316m;
    }

    public final TextView getTitleTv() {
        return this.f327314h;
    }

    public void h(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.f0 task, ih1.d device, jh1.i0 error) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(device, "device");
        kotlin.jvm.internal.o.g(error, "error");
        ImageView imageView = this.f327312f;
        imageView.setVisibility(0);
        imageView.setImageResource(R.drawable.cwp);
        int iOrdinal = task.f279943b.ordinal();
        if (iOrdinal == 0) {
            m2.e("MicroMsg.BaseTaskStatusView", "Task type error.", null);
            return;
        }
        if (iOrdinal == 1) {
            q(pkgInfo, task, device, -1);
            return;
        }
        TextView textView = this.f327314h;
        Button button = this.f327319p;
        if (iOrdinal == 2) {
            textView.setText(getContext().getString(R.string.n04, device.b()));
            if (task.f279946e == null) {
                string = getContext().getString(R.string.aby);
            } else {
                Context context = getContext();
                String str = v1.f87494a;
                string = context.getString(R.string.mwj, v1.f87494a);
            }
            button.setText(string);
        } else if (iOrdinal == 3) {
            textView.setText(R.string.n06);
            TextView textView2 = this.f327317n;
            textView2.setVisibility(0);
            textView2.setText(R.string.mvx);
            if (task.f279946e == null) {
                string2 = getContext().getString(R.string.aby);
            } else {
                Context context2 = getContext();
                String str2 = v1.f87494a;
                string2 = context2.getString(R.string.mwj, v1.f87495b);
            }
            button.setText(string2);
        }
        if (task.f279946e != null) {
            ProgressBar progressBar = this.f327315i;
            progressBar.setVisibility(0);
            e2 e2Var = task.f279946e;
            progressBar.setProgress((int) ((e2Var != null ? e2Var.b() : 0.0f) * 100));
            progressBar.setProgressDrawable(getResources().getDrawable(R.drawable.aow));
        }
        button.setVisibility(0);
        button.setOnClickListener(new i0(this, pkgInfo, device, task));
        Button button2 = this.f327320q;
        button2.setVisibility(0);
        button2.setText(R.string.mvh);
        button2.setOnClickListener(new j0(this, pkgInfo, task, device));
    }

    public void i(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.j0 task, ih1.d device, com.tencent.mm.plugin.backup.roambackup.a extState, Object obj) {
        String strC;
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(device, "device");
        kotlin.jvm.internal.o.g(extState, "extState");
        int iOrdinal = extState.ordinal();
        TextView textView = this.f327314h;
        ImageView imageView = this.f327312f;
        TextView textView2 = this.f327317n;
        if (iOrdinal == 0) {
            if (!(obj instanceof Boolean)) {
                strC = c(task);
            } else if (((Boolean) obj).booleanValue()) {
                String str = v1.f87494a;
                strC = v1.f87494a;
            } else {
                String str2 = v1.f87494a;
                strC = v1.f87495b;
            }
            imageView.setVisibility(0);
            imageView.setImageResource(R.drawable.cwp);
            textView.setText(getContext().getString(R.string.n08, strC));
            textView2.setVisibility(0);
            textView2.setText(R.string.myl);
            Button button = this.f327319p;
            button.setVisibility(0);
            button.setText(R.string.aby);
            button.setOnClickListener(new k0(this, pkgInfo, device, task));
            Button button2 = this.f327320q;
            button2.setVisibility(0);
            button2.setText(R.string.mvh);
            button2.setOnClickListener(new l0(extState, pkgInfo));
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.backup.roambackup.listeners.DeleteParams");
        bh1.a aVar = (bh1.a) obj;
        boolean z16 = aVar.f15869e;
        bh1.b bVar = aVar.f15866b;
        if (z16) {
            imageView.setVisibility(0);
            imageView.setImageResource(R.raw.checkbox_selected_filled);
            textView.setText(R.string.mvu);
            if (bVar == bh1.b.f15871d && aVar.f15870f == -1) {
                textView2.setText(getContext().getString(R.string.mxa, aVar.f15867c.f270025e));
                return;
            }
            return;
        }
        MMProgressLoading mMProgressLoading = this.f327313g;
        mMProgressLoading.setVisibility(0);
        ValueAnimator valueAnimator = this.f327323t;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        int i16 = (int) (aVar.f15868d * 100);
        if (i16 > mMProgressLoading.getProgress()) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(mMProgressLoading.getProgress(), i16);
            valueAnimatorOfInt.setDuration(500L);
            valueAnimatorOfInt.addUpdateListener(new m0(this));
            valueAnimatorOfInt.start();
            this.f327323t = valueAnimatorOfInt;
        } else {
            mMProgressLoading.setProgress(i16);
        }
        if (bVar == bh1.b.f15871d) {
            textView.setText(R.string.mvt);
        } else {
            textView.setText(R.string.mzp);
        }
        textView2.setVisibility(0);
        String string = getContext().getString(R.string.mvr);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        textView2.setText(getContext().getString(R.string.mzq, string));
    }

    public void j(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.j0 task, ih1.d device, int i16) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(device, "device");
        ImageView imageView = this.f327312f;
        imageView.setVisibility(0);
        imageView.setImageResource(R.raw.spinner_green_48_outer_holo);
        imageView.startAnimation(getInfiniteRotate());
        this.f327321r = true;
        this.f327314h.setText(R.string.n0b);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(com.tencent.wechat.aff.affroam.g r8, jh1.j0 r9, ih1.d r10, int r11) {
        /*
            r7 = this;
            java.lang.String r0 = "pkgInfo"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "task"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "device"
            kotlin.jvm.internal.o.g(r10, r0)
            android.widget.ImageView r0 = r7.f327311e
            r1 = 0
            r0.setVisibility(r1)
            r0.setImageResource(r11)
            boolean r11 = r9 instanceof jh1.f0
            android.widget.TextView r0 = r7.f327314h
            r2 = 1
            if (r11 == 0) goto L29
            r11 = r9
            jh1.f0 r11 = (jh1.f0) r11
            com.tencent.wechat.aff.affroam.r0 r3 = com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_AUTO_BACKUP
            com.tencent.wechat.aff.affroam.r0 r11 = r11.f279943b
            if (r11 == r3) goto L37
        L29:
            boolean r11 = r9 instanceof jh1.g0
            if (r11 == 0) goto L76
            int r11 = r8.f202446m
            r11 = r11 & r2
            if (r11 == 0) goto L34
            r11 = r2
            goto L35
        L34:
            r11 = r1
        L35:
            if (r11 == 0) goto L76
        L37:
            xg1.a r11 = xg1.a.f423373a
            long r3 = r8.f202440d
            monitor-enter(r11)
            long r3 = r11.a(r3)     // Catch: java.lang.Throwable -> L73
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L73
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L49
            goto L4a
        L49:
            r2 = r1
        L4a:
            monitor-exit(r11)
            if (r2 == 0) goto L6a
            long r2 = r8.f202440d
            long r2 = r11.a(r2)
            android.content.Context r11 = r7.getContext()
            java.lang.String r2 = yg1.s.a(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131774251(0x7f104b2b, float:1.9179913E38)
            java.lang.String r11 = r11.getString(r3, r2)
            r0.setText(r11)
            goto L70
        L6a:
            r11 = 2131774252(0x7f104b2c, float:1.9179915E38)
            r0.setText(r11)
        L70:
            android.widget.Button r11 = r7.f327319p
            goto Lbb
        L73:
            r8 = move-exception
            monitor-exit(r11)
            throw r8
        L76:
            ih1.a r11 = com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo.CREATOR
            com.tencent.wechat.aff.affroam.i r2 = r8.f202445i
            java.lang.String r3 = "getBackupRange(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo r11 = r11.a(r2)
            ih1.b r11 = r11.f87303d
            ih1.b r2 = ih1.b.f270015d
            if (r11 != r2) goto L95
            android.content.Context r11 = r7.getContext()
            r2 = 2131774267(0x7f104b3b, float:1.9179945E38)
            java.lang.String r11 = r11.getString(r2)
            goto La0
        L95:
            android.content.Context r11 = r7.getContext()
            r2 = 2131774396(0x7f104bbc, float:1.9180207E38)
            java.lang.String r11 = r11.getString(r2)
        La0:
            kotlin.jvm.internal.o.d(r11)
            android.content.Context r2 = r7.getContext()
            java.lang.String r3 = r10.b()
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r3}
            r3 = 2131774489(0x7f104c19, float:1.9180395E38)
            java.lang.String r11 = r2.getString(r3, r11)
            r0.setText(r11)
            android.widget.Button r11 = r7.f327318o
        Lbb:
            android.widget.TextView r0 = r7.f327317n
            r7.t(r0, r8)
            r11.setVisibility(r1)
            r0 = 2131774308(0x7f104b64, float:1.9180028E38)
            r11.setText(r0)
            ph1.n0 r0 = new ph1.n0
            r0.<init>(r8, r9, r10, r7)
            r11.setOnClickListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ph1.z0.k(com.tencent.wechat.aff.affroam.g, jh1.j0, ih1.d, int):void");
    }

    public void l(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.f0 task, ih1.d device, jh1.i0 error) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(device, "device");
        kotlin.jvm.internal.o.g(error, "error");
        ImageView imageView = this.f327312f;
        imageView.setVisibility(0);
        if (task.o()) {
            imageView.setImageResource(R.raw.exclamation_mark_circle_regular);
            imageView.setColorFilter(new PorterDuffColorFilter(getResources().getColor(R.color.FG_2), PorterDuff.Mode.SRC_IN));
        } else {
            imageView.setImageResource(R.drawable.cwp);
        }
        this.f327314h.setText(R.string.mzl);
        Button button = this.f327319p;
        button.setVisibility(0);
        button.setText(getContext().getString(R.string.aby));
        button.setOnClickListener(new o0(this, pkgInfo, device, task));
        Button button2 = this.f327320q;
        button2.setVisibility(0);
        button2.setText(R.string.mvh);
        button2.setOnClickListener(new p0(this, pkgInfo, task, device));
    }

    public void m(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.j0 task, ih1.d device, int i16) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(device, "device");
        this.f327312f.setVisibility(0);
        this.f327312f.setImageResource(R.raw.spinner_48_outer_holo);
        this.f327312f.startAnimation(getInfiniteRotate());
        this.f327321r = true;
        this.f327314h.setText(R.string.n0h);
        if (task instanceof jh1.f0) {
            int i17 = ((jh1.f0) task).f279954m;
            m2.j("MicroMsg.BaseTaskStatusView", "[onPreparingState] prepareState=" + i17, null);
            if (i17 == 1) {
                this.f327314h.setText(R.string.mzx);
            } else if (i17 == 2) {
                this.f327314h.setText(R.string.mzw);
            }
        }
        this.f327317n.setVisibility(0);
        this.f327317n.setText(getContext().getString(R.string.mzq, c(task)));
        this.f327320q.setVisibility(0);
        this.f327320q.setText(R.string.mvh);
        this.f327320q.setOnClickListener(new q0(this, pkgInfo, task, device));
    }

    public void n(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.f0 task, ih1.d device, jh1.i0 error) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(device, "device");
        kotlin.jvm.internal.o.g(error, "error");
        m2.e("MicroMsg.BaseTaskStatusView", "onRestError, pkgId=" + task.f279950i + " taskType=" + task.f279943b + ", error=" + error, null);
        boolean zO = task.o();
        boolean z16 = (task instanceof jh1.v0) && ((jh1.v0) task).f280023x;
        m2.s("MicroMsg.BaseTaskStatusView", "pkgId=" + task.f279950i + " isAutoBackup=" + zO + ", needShowError=" + z16, null);
        if (zO && !z16) {
            q(pkgInfo, task, device, -1);
            return;
        }
        String strC = c(task);
        this.f327312f.setVisibility(0);
        if (zO) {
            this.f327312f.setImageResource(R.raw.exclamation_mark_circle_regular);
            this.f327312f.setColorFilter(new PorterDuffColorFilter(getResources().getColor(R.color.FG_2), PorterDuff.Mode.SRC_IN));
        } else {
            this.f327312f.setImageResource(R.drawable.cwp);
        }
        this.f327314h.setText(getContext().getString(R.string.n08, strC));
        if (task.f279946e == null) {
            this.f327319p.setText(R.string.aby);
        } else {
            this.f327315i.setVisibility(0);
            ProgressBar progressBar = this.f327315i;
            e2 e2Var = task.f279946e;
            kotlin.jvm.internal.o.d(e2Var);
            progressBar.setProgress((int) (e2Var.b() * 100));
            this.f327315i.setProgressDrawable(getResources().getDrawable(R.drawable.aow));
            this.f327319p.setText(getContext().getString(R.string.mwj, strC));
        }
        this.f327319p.setVisibility(0);
        this.f327319p.setOnClickListener(new r0(this, pkgInfo, device, task));
        this.f327320q.setVisibility(0);
        this.f327320q.setText(R.string.mvh);
        this.f327320q.setOnClickListener(new s0(this, pkgInfo, task, device));
    }

    public void o(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.j0 task, jh1.i0 error, ih1.d device, int i16) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(error, "error");
        kotlin.jvm.internal.o.g(device, "device");
        jh1.f0 f0Var = (jh1.f0) task;
        String strC = c(task);
        ImageView imageView = this.f327311e;
        imageView.setVisibility(0);
        imageView.setImageResource(i16);
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        String str = pkgInfo.f202443g.f202604e;
        kotlin.jvm.internal.o.f(str, "getDeviceId(...)");
        com.tencent.mm.plugin.backup.roambackup.n nVar = (com.tencent.mm.plugin.backup.roambackup.n) com.tencent.mm.plugin.backup.roambackup.q0.f87260e.get(str);
        if (nVar == null) {
            nVar = com.tencent.mm.plugin.backup.roambackup.n.f87233d;
        }
        int iOrdinal = nVar.ordinal();
        this.f327314h.setText(getContext().getString(iOrdinal != 1 ? iOrdinal != 2 ? R.string.n0i : R.string.n0m : R.string.n0n, strC));
        TextView textView = this.f327317n;
        textView.setVisibility(0);
        if (nVar == com.tencent.mm.plugin.backup.roambackup.n.f87234e && f0Var.f279949h) {
            String string = getContext().getString(R.string.n0o);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = getContext().getString(R.string.mw_);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            s(textView, string, string2, new t0(this, task, device));
        } else {
            textView.setText(getContext().getString(R.string.mzq, strC));
        }
        ProgressBar progressBar = this.f327315i;
        progressBar.setVisibility(0);
        this.f327316m.setVisibility(0);
        progressBar.setProgressDrawable(getResources().getDrawable(R.drawable.aoy));
        u(-1.0f, task);
        Button button = this.f327320q;
        button.setVisibility(0);
        button.setText(R.string.mwr);
        button.setOnClickListener(new u0(this, pkgInfo, task, device));
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z16) {
        super.onVisibilityAggregated(z16);
        if (this.f327321r && z16) {
            ImageView imageView = this.f327312f;
            imageView.clearAnimation();
            imageView.startAnimation(getInfiniteRotate());
        }
    }

    public abstract void p(com.tencent.wechat.aff.affroam.g gVar, jh1.f0 f0Var, ih1.d dVar);

    public void q(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.j0 task, ih1.d device, int i16) {
        boolean z16;
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(device, "device");
        e2 e2VarC = task.c();
        if (e2VarC == null) {
            m2.j("MicroMsg.BaseTaskStatusView", "Task failed before enter sdk. pkgId=" + task.a(), null);
            if (i16 <= 0) {
                i16 = b(device, task);
            }
            k(pkgInfo, task, device, i16);
            return;
        }
        String strC = c(task);
        ImageView imageView = this.f327312f;
        imageView.setVisibility(0);
        long j16 = e2VarC.c().f202583e;
        boolean z17 = task instanceof jh1.f0;
        TextView textView = this.f327314h;
        if (z17) {
            if (((jh1.f0) task).f279943b == com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_AUTO_BACKUP) {
                TextView textView2 = this.f327317n;
                textView2.setVisibility(0);
                if (((com.tencent.wechat.aff.affroam.q0) task.d().f319907d) == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_STOPPED) {
                    xg1.a aVar = xg1.a.f423373a;
                    long j17 = pkgInfo.f202440d;
                    synchronized (aVar) {
                        z16 = aVar.a(j17) > System.currentTimeMillis();
                    }
                    if (z16) {
                        imageView.setImageResource(R.raw.checkbox_selected_filled);
                        textView.setText(R.string.o4x);
                        textView2.setText(R.string.mwp);
                        return;
                    }
                }
                imageView.setImageResource(R.raw.clock_filled);
                imageView.setColorFilter(new PorterDuffColorFilter(getResources().getColor(R.color.Blue_100), PorterDuff.Mode.SRC_IN));
                textView.setText(getContext().getString(R.string.n0k, x8.S1(j16)));
                textView2.setText(R.string.mzm);
                return;
            }
        }
        imageView.setImageResource(R.raw.checkbox_selected_filled);
        textView.setText(getContext().getString(R.string.n0l, strC));
    }

    public void r() {
        this.f327321r = false;
        ImageView imageView = this.f327312f;
        imageView.clearAnimation();
        imageView.setVisibility(8);
        imageView.clearColorFilter();
        this.f327313g.setVisibility(8);
        this.f327311e.setVisibility(8);
        this.f327315i.setVisibility(8);
        this.f327316m.setVisibility(8);
        this.f327317n.setVisibility(8);
        this.f327318o.setVisibility(8);
        this.f327319p.setVisibility(8);
        this.f327320q.setVisibility(8);
    }

    public final void s(TextView textView, String hintStr, String linkStr, di5.a cb6) {
        kotlin.jvm.internal.o.g(textView, "textView");
        kotlin.jvm.internal.o.g(hintStr, "hintStr");
        kotlin.jvm.internal.o.g(linkStr, "linkStr");
        kotlin.jvm.internal.o.g(cb6, "cb");
        textView.setText(hintStr);
        textView.append(" ");
        SpannableString spannableString = new SpannableString(linkStr);
        spannableString.setSpan(new y0(this, cb6), 0, linkStr.length(), 33);
        textView.append(spannableString);
    }

    public final void setDummyAsRestore(boolean z16) {
        this.f327310d = z16;
    }

    public final void setNeedRotateAnimation(boolean z16) {
        this.f327321r = z16;
    }

    public final void t(TextView view, com.tencent.wechat.aff.affroam.g pkgInfo) {
        String string;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        view.setVisibility(0);
        if (pkgInfo.f202448o.f202452e > 0) {
            com.tencent.wechat.aff.affroam.o0 o0VarH = com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().h(pkgInfo.f202440d);
            long j16 = 1000;
            long j17 = pkgInfo.f202448o.f202452e * j16;
            long j18 = o0VarH.f202523g * j16;
            long j19 = o0VarH.f202521e;
            m2.j("MicroMsg.BaseTaskStatusView", "pkgId = " + pkgInfo.f202440d + ", lastBackupUpdateTime = " + j18 + ", lastStopOrErrorTime = " + j19 + ", timestamp = " + j17, null);
            if (j18 <= 0) {
                string = getContext().getString(R.string.n0f, qp4.m1.f(getContext(), j17, true));
            } else if (j19 >= j18) {
                string = getContext().getString(R.string.n0j, qp4.m1.f(getContext(), j19, true));
            } else {
                string = getContext().getString(R.string.n0e, qp4.m1.f(getContext(), j18, true));
            }
        } else {
            string = getContext().getString(R.string.mzz);
        }
        view.setText(string);
    }

    public void u(float f16, jh1.j0 task) {
        kotlin.jvm.internal.o.g(task, "task");
        e2 e2VarC = task.c();
        if (e2VarC == null) {
            StringBuilder sb6 = new StringBuilder("fail to get roamTask by pkgId=");
            jh1.f0 f0Var = task instanceof jh1.f0 ? (jh1.f0) task : null;
            sb6.append(f0Var != null ? Long.valueOf(f0Var.f279950i) : null);
            m2.j("MicroMsg.BaseTaskStatusView", sb6.toString(), null);
            return;
        }
        com.tencent.wechat.aff.affroam.s0 s0VarC = e2VarC.c();
        if (f16 < 0.0f) {
            f16 = e2VarC.b();
        }
        int i16 = (int) (f16 * 100);
        kotlin.jvm.internal.o.d(s0VarC);
        String strB = yg1.s.b(s0VarC);
        m2.j("MicroMsg.BaseTaskStatusView", "updateProgress, progress = " + i16 + ", hint = " + strB, null);
        this.f327316m.setText(strB);
        ObjectAnimator objectAnimator = this.f327324u;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            objectAnimator.cancel();
        }
        ProgressBar progressBar = this.f327315i;
        if (progressBar.getProgress() <= 0 || i16 - progressBar.getProgress() <= 2.0f) {
            progressBar.setProgress(i16);
            return;
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(progressBar, "progress", progressBar.getProgress(), i16);
        if (i16 < 90) {
            objectAnimatorOfInt.setDuration(1000L);
        } else {
            objectAnimatorOfInt.setDuration((Math.max(100 - i16, 0) * 50) + 100);
        }
        objectAnimatorOfInt.start();
        this.f327324u = objectAnimatorOfInt;
    }

    public final void v(com.tencent.wechat.aff.affroam.g pkgInfo, jh1.j0 task, com.tencent.wechat.aff.affroam.q0 state, jh1.i0 error) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(error, "error");
        m2.j("MicroMsg.BaseTaskStatusView", "updateStatus state = " + state + ", error=" + error + ", pkgId=" + pkgInfo.f202440d, null);
        ih1.c cVar = ih1.d.f270020i;
        com.tencent.wechat.aff.affroam.u uVar = pkgInfo.f202443g;
        kotlin.jvm.internal.o.f(uVar, "getTargetDevice(...)");
        ih1.d dVarA = cVar.a(uVar);
        int iB = b(dVarA, task);
        r();
        oh5.l lVarA = com.tencent.mm.plugin.backup.roambackup.b.f87146a.a(pkgInfo.f202440d);
        if (lVarA != null) {
            StringBuilder sb6 = new StringBuilder("Intercept normal state=");
            sb6.append(state);
            sb6.append(" and show extState=");
            Object obj = lVarA.f319907d;
            sb6.append(obj);
            sb6.append(", extra=");
            sb6.append(lVarA.f319908e);
            m2.j("MicroMsg.BaseTaskStatusView", sb6.toString(), null);
            i(pkgInfo, task, dVarA, (com.tencent.mm.plugin.backup.roambackup.a) obj, lVarA.f319908e);
        }
        switch (state) {
            case AFFROAM_TASK_STATE_INITED:
                k(pkgInfo, task, dVarA, iB);
                break;
            case AFFROAM_TASK_STATE_PREPARING:
                m(pkgInfo, task, dVarA, iB);
                break;
            case AFFROAM_TASK_STATE_RUNNING:
                o(pkgInfo, task, error, dVarA, iB);
                break;
            case AFFROAM_TASK_STATE_PAUSED:
                g(pkgInfo, (jh1.f0) task, dVarA, jh1.i0.f279976p);
                break;
            case AFFROAM_TASK_STATE_COMPLETED:
                e(pkgInfo, task, dVarA, iB);
                break;
            case AFFROAM_TASK_STATE_STOPPED:
                q(pkgInfo, task, dVarA, iB);
                break;
            case AFFROAM_TASK_STATE_QUIT:
                g(pkgInfo, (jh1.f0) task, dVarA, jh1.i0.f279976p);
                break;
            case AFFROAM_TASK_STATE_ERROR:
                if (!(task instanceof jh1.f0)) {
                    m2.s("MicroMsg.BaseTaskStatusView", "Task type error", null);
                    break;
                } else {
                    jh1.f0 f0Var = (jh1.f0) task;
                    if (!f0Var.o() || !f0Var.p()) {
                        switch (error.ordinal()) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 6:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                                n(pkgInfo, f0Var, dVarA, error);
                                break;
                            case 4:
                                h(pkgInfo, f0Var, dVarA, error);
                                break;
                            case 5:
                            case 7:
                                g(pkgInfo, f0Var, dVarA, error);
                                break;
                            case 8:
                                l(pkgInfo, f0Var, dVarA, error);
                                break;
                            case 9:
                                m2.j("MicroMsg.BaseTaskStatusView", "Error state, pkgId=" + pkgInfo.f202440d, null);
                                break;
                        }
                    } else {
                        d(pkgInfo, f0Var, dVarA, error);
                        break;
                    }
                }
                break;
            case AFFROAM_TASK_STATE_IMPORTING:
                j(pkgInfo, task, dVarA, iB);
                break;
            case AFFROAM_TASK_STATE_DELETING:
                f(pkgInfo, task, dVarA, iB);
                break;
            case AFFROAM_TASK_STATE_CONNECTING:
                m(pkgInfo, task, dVarA, iB);
                break;
        }
    }
}
