package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.n0;
import com.tencent.mm.plugin.downloader_app.model.q0;
import com.tencent.mm.plugin.downloader_app.model.x;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import je0.c;
import ks1.r;
import os1.a;
import r75.a0;
import ss1.n;
import ys1.d0;
import ys1.e0;
import ys1.f0;
import ys1.g0;
import ys1.h0;
import ys1.i0;
import ys1.j0;
import ys1.k0;
import ys1.m0;
import zs1.i;

/* loaded from: classes9.dex */
public class TaskItemView extends LinearLayout implements a0 {
    public static final /* synthetic */ int H = 0;
    public TextView A;
    public q0 B;
    public boolean C;
    public m0 D;
    public i E;
    public boolean F;
    public Rect G;

    /* renamed from: d */
    public ImageView f92023d;

    /* renamed from: e */
    public AppIconView f92024e;

    /* renamed from: f */
    public TextView f92025f;

    /* renamed from: g */
    public TextView f92026g;

    /* renamed from: h */
    public TextView f92027h;

    /* renamed from: i */
    public FrameLayout f92028i;

    /* renamed from: m */
    public ProgressImageView f92029m;

    /* renamed from: n */
    public FrameLayout f92030n;

    /* renamed from: o */
    public Button f92031o;

    /* renamed from: p */
    public Button f92032p;

    /* renamed from: q */
    public DownloadUpdateDescView f92033q;

    /* renamed from: r */
    public LinearLayout f92034r;

    /* renamed from: s */
    public ImageView f92035s;

    /* renamed from: t */
    public TextView f92036t;

    /* renamed from: u */
    public View f92037u;

    /* renamed from: v */
    public TextView f92038v;

    /* renamed from: w */
    public TextView f92039w;

    /* renamed from: x */
    public TextView f92040x;

    /* renamed from: y */
    public TextView f92041y;

    /* renamed from: z */
    public TextView f92042z;

    public TaskItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.C = false;
        this.E = null;
        this.F = false;
    }

    private long getFileSize() {
        a aVarD = com.tencent.mm.plugin.downloader.model.m0.d(this.B.f91945f);
        if (aVarD != null) {
            long j16 = aVarD.field_fileSize;
            if (j16 > 0) {
                return j16;
            }
        }
        return this.B.f91952m.f293868f;
    }

    private void setButtonText(int i16) {
        if (i16 == R.string.g1c) {
            this.f92031o.setVisibility(8);
            this.f92032p.setVisibility(0);
        } else {
            this.f92032p.setVisibility(8);
            this.f92031o.setVisibility(0);
            this.f92031o.setText(i16);
        }
        this.f92030n.setVisibility(0);
    }

    private void setTaskSize(long j16) {
        b(j16, false);
    }

    public void a(boolean z16) {
        i iVar = this.E;
        if (iVar != null) {
            iVar.dismiss();
            this.E = null;
            q0 q0Var = this.B;
            m2.j("MicroMsg.TaskItemView", "dismissDownloadTipBubble appName = %s , appid = %s ,  detached = %b", q0Var.f91946g, q0Var.f91945f, Boolean.valueOf(z16));
            if (z16) {
                this.F = false;
            }
        }
    }

    public final void b(long j16, boolean z16) {
        long fileSize = getFileSize();
        float f16 = fileSize;
        float f17 = f16 / 1.0737418E9f;
        float f18 = f16 / 1048576.0f;
        if (j16 >= fileSize) {
            if (f17 >= 1.0f) {
                this.f92027h.setText(String.format("%.1fGB", Float.valueOf(f17)));
                return;
            } else {
                this.f92027h.setText(String.format("%.1fMB", Float.valueOf(f18)));
                return;
            }
        }
        this.f92027h.setText(String.format("%.1fMB / %.1fMB", Float.valueOf(j16 / 1048576.0f), Float.valueOf(f18)));
        if (z16) {
            this.f92029m.setProgress((int) ((j16 * 100) / fileSize));
        }
    }

    public final void c() {
        int i16;
        String str = this.B.f91945f;
        this.f92030n.setVisibility(8);
        a aVarD = com.tencent.mm.plugin.downloader.model.m0.d(this.B.f91945f);
        if (aVarD == null || (i16 = aVarD.field_status) == 5) {
            setTaskSize(getFileSize());
            this.f92028i.setVisibility(8);
            setButtonText(R.string.bqh);
            return;
        }
        boolean z16 = false;
        if (i16 == 3) {
            this.f92028i.setVisibility(8);
            setButtonText(R.string.g1c);
            a(false);
        } else if (i16 == 6) {
            this.f92028i.setVisibility(8);
            if (((HashSet) n0.f91725a).contains(Long.valueOf(aVarD.field_downloadId))) {
                setButtonText(R.string.gtk);
            } else {
                setButtonText(R.string.g1c);
            }
            a(false);
        } else {
            this.f92028i.setVisibility(0);
            if (this.C) {
                ProgressImageView progressImageView = this.f92029m;
                progressImageView.f92018h = true;
                if (oj.C()) {
                    progressImageView.setImageResource(R.drawable.avt);
                } else {
                    progressImageView.setImageResource(R.drawable.avu);
                }
            } else {
                if (aVarD.field_status == 1) {
                    this.C = false;
                    this.f92029m.setProgressColor(R.color.m);
                    this.f92029m.setImageResource(R.raw.downloading);
                    if (this.F) {
                        this.f92029m.post(new Runnable() { // from class: ys1.a0$$a
                            @Override // java.lang.Runnable
                            public final void run() {
                                zs1.i iVar;
                                int i17 = TaskItemView.H;
                                TaskItemView taskItemView = this.f439147d;
                                taskItemView.getClass();
                                Rect rect = new Rect();
                                taskItemView.f92029m.getGlobalVisibleRect(rect);
                                if (rect.equals(taskItemView.G) || (iVar = taskItemView.E) == null) {
                                    return;
                                }
                                iVar.a(taskItemView.f92029m);
                            }
                        });
                    } else {
                        if (this.E == null) {
                            this.E = new i(getContext());
                        }
                        this.f92029m.post(new k0(this));
                        vs1.a.b(18, 1801, 1, 1, this.B.f91945f, "", "");
                    }
                } else if (aVarD.field_reserveInWifi && !w4.y(getContext())) {
                    this.f92028i.setVisibility(0);
                    this.f92029m.setProgressColor(R.color.FG_1);
                    ProgressImageView progressImageView2 = this.f92029m;
                    progressImageView2.f92018h = false;
                    progressImageView2.setImageResource("download_wait_wifi");
                } else if (aVarD.field_status == 4) {
                    this.f92028i.setVisibility(8);
                    setButtonText(R.string.bs4);
                    a(false);
                } else {
                    this.f92029m.setProgressColor(R.color.FG_1);
                    this.f92029m.setImageResource("download_app_pause");
                    a(false);
                }
                z16 = true;
            }
        }
        b(aVarD.field_downloadedSize, z16);
    }

    public int getIconPaddingLeft() {
        return this.f92023d.getVisibility() == 0 ? (getResources().getDimensionPixelSize(R.dimen.dv) * 2) + getResources().getDimensionPixelSize(R.dimen.sg) : getResources().getDimensionPixelSize(R.dimen.dv) * 2;
    }

    public int getNamePaddingLeft() {
        return this.f92023d.getVisibility() == 0 ? getResources().getDimensionPixelSize(R.dimen.sh) : getResources().getDimensionPixelSize(R.dimen.sf);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a(true);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f92023d = (ImageView) findViewById(R.id.bsc);
        this.f92024e = (AppIconView) findViewById(R.id.h5n);
        this.f92025f = (TextView) findViewById(R.id.hiq);
        this.f92026g = (TextView) findViewById(R.id.hir);
        this.f92027h = (TextView) findViewById(R.id.hjf);
        this.f92028i = (FrameLayout) findViewById(R.id.lbn);
        ProgressImageView progressImageView = (ProgressImageView) findViewById(R.id.nyx);
        this.f92029m = progressImageView;
        progressImageView.setOnClickListener(new d0(this));
        this.f92030n = (FrameLayout) findViewById(R.id.b41);
        Button button = (Button) findViewById(R.id.kil);
        this.f92031o = button;
        button.setOnClickListener(new e0(this));
        Button button2 = (Button) findViewById(R.id.hdz);
        this.f92032p = button2;
        button2.setOnClickListener(new f0(this));
        this.f92033q = (DownloadUpdateDescView) findViewById(R.id.ot5);
        this.f92034r = (LinearLayout) findViewById(R.id.d2q);
        this.f92035s = (ImageView) findViewById(R.id.d2s);
        this.f92036t = (TextView) findViewById(R.id.d2r);
        this.f92034r.setOnClickListener(new g0(this));
        this.f92037u = findViewById(R.id.giv);
        this.f92038v = (TextView) findViewById(R.id.gkx);
        this.f92039w = (TextView) findViewById(R.id.go0);
        this.f92040x = (TextView) findViewById(R.id.gpg);
        this.f92041y = (TextView) findViewById(R.id.l5k);
        this.f92042z = (TextView) findViewById(R.id.l5w);
        this.A = (TextView) findViewById(R.id.qeu);
    }

    public void setData(q0 q0Var) throws Resources.NotFoundException {
        int i16;
        this.B = q0Var;
        if (q0Var == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f92028i.setVisibility(8);
        this.f92030n.setVisibility(8);
        this.f92033q.setVisibility(8);
        this.f92034r.setVisibility(8);
        vu0.a.b().g(this.B.f91947h, this.f92024e);
        this.f92025f.setText(this.B.f91946g);
        a aVarD = com.tencent.mm.plugin.downloader.model.m0.d(this.B.f91945f);
        if (aVarD == null || !aVarD.field_autoDownload) {
            this.f92026g.setVisibility(8);
        } else {
            this.f92026g.setVisibility(0);
        }
        if (this.B.f91940a) {
            if (this.f92023d.getVisibility() != 0) {
                this.f92023d.setVisibility(0);
                this.f92023d.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.dr));
            }
            setSelected(this.B.f91941b);
            setTaskSize(getFileSize());
            View view = this.f92037u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/downloader_app/ui/TaskItemView", "setData", "(Lcom/tencent/mm/plugin/downloader_app/model/TaskInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView", "setData", "(Lcom/tencent/mm/plugin/downloader_app/model/TaskInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            a(false);
            return;
        }
        this.f92023d.setVisibility(8);
        if (this.B.f91954o != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f92034r.getLayoutParams();
            if (this.B.f91940a) {
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.sh);
            } else {
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.sf);
            }
            this.f92034r.setLayoutParams(layoutParams);
            this.f92034r.setVisibility(0);
            vu0.a.b().g(this.B.f91954o.f293862d, this.f92035s);
            r rVar = this.B.f91954o.f293863e;
            if (rVar != null) {
                this.f92036t.setText(rVar.f293948e);
            }
            q0 q0Var2 = this.B;
            if (!q0Var2.f91944e) {
                q0Var2.f91944e = true;
                vs1.a.b(10, 1006, q0Var2.f91943d, 1, q0Var2.f91945f, "", "");
            }
        } else {
            this.f92034r.setVisibility(8);
        }
        setTaskSize(getFileSize());
        this.f92033q.setVisibility(8);
        q0 q0Var3 = this.B;
        int i17 = q0Var3.f91942c;
        if (i17 == 4) {
            a aVarD2 = com.tencent.mm.plugin.downloader.model.m0.d(q0Var3.f91945f);
            if (aVarD2 == null || (i16 = aVarD2.field_status) == 0 || i16 == 5) {
                this.f92028i.setVisibility(8);
                setButtonText(R.string.k3g);
                this.f92033q.setData(this.B);
            } else {
                c();
            }
        } else if (i17 == 6) {
            this.f92028i.setVisibility(8);
            setButtonText(R.string.gax);
        } else {
            c();
        }
        if (this.B.f91952m == null) {
            View view2 = this.f92037u;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/downloader_app/ui/TaskItemView", "initBrandInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView", "initBrandInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f92037u;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/downloader_app/ui/TaskItemView", "initBrandInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView", "initBrandInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f92038v.setText(getResources().getString(R.string.t5) + this.B.f91952m.f293881v);
        this.f92039w.setText(getResources().getString(R.string.x3) + this.B.f91952m.f293884y);
        this.f92040x.setText(this.B.f91946g + " " + this.B.f91952m.f293878s);
        this.f92041y.setOnClickListener(new h0(this));
        this.A.setOnClickListener(new i0(this));
        this.f92042z.setOnClickListener(new j0(this));
    }

    public void setOnItemOpButtonClickListener(m0 m0Var) {
        this.D = m0Var;
    }

    @Override // android.view.View
    public void setSelected(boolean z16) {
        q0 q0Var = this.B;
        String str = q0Var.f91945f;
        q0Var.f91941b = z16;
        if (z16) {
            n.a(this.f92023d, "checkbox_cell_on");
        } else {
            n.a(this.f92023d, "checkbox_cell_off");
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TaskListView) {
                TaskListView taskListView = (TaskListView) parent;
                Iterator it = taskListView.Y1.f439187d.iterator();
                boolean z17 = true;
                boolean z18 = false;
                while (it.hasNext()) {
                    q0 q0Var2 = (q0) it.next();
                    int i16 = q0Var2.f91942c;
                    if (i16 == 2 || i16 == 4 || i16 == 6) {
                        if (q0Var2.f91941b) {
                            z18 = true;
                        } else {
                            z17 = false;
                        }
                    }
                }
                x.b(z18);
                if (!z17) {
                    DeleteTaskFooterView deleteTaskFooterView = ((DownloadMainUI) taskListView.getContext()).f91999f;
                    deleteTaskFooterView.f91995m = false;
                    n.a(deleteTaskFooterView.f91990e, "checkbox_cell_off");
                    return;
                } else {
                    if (taskListView.getContext() instanceof DownloadMainUI) {
                        DeleteTaskFooterView deleteTaskFooterView2 = ((DownloadMainUI) taskListView.getContext()).f91999f;
                        deleteTaskFooterView2.f91995m = true;
                        n.a(deleteTaskFooterView2.f91990e, "checkbox_cell_on");
                        return;
                    }
                    return;
                }
            }
        }
    }
}
