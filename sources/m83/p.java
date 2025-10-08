package m83;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.xweb.p1;
import com.tencent.xweb.q1;
import com.tencent.xweb.r1;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes13.dex */
public final class p extends v0 {
    public FrameLayout G;
    public RelativeLayout H;
    public b1 I;

    /* renamed from: J, reason: collision with root package name */
    public p1 f303490J;
    public int K;
    public boolean L;
    public String M;
    public String N;
    public String P;
    public int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context) throws Resources.NotFoundException {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.K = -1;
        this.Q = -1;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(Integer.valueOf(new int[]{1}[0]));
        String string = getContext().getResources().getString(R.string.ibq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        hashSet2.add(new j[]{new j(string, 8)}[0]);
        int[] iArr = {9, 10};
        for (int i16 = 0; i16 < 2; i16++) {
            hashSet3.add(Integer.valueOf(iArr[i16]));
        }
        setScreenFuncConfig(new k(hashSet, hashSet2, hashSet3, 2));
        LayoutInflater.from(getContext()).inflate(getLayoutId(), this);
        this.H = (RelativeLayout) findViewById(R.id.mbm);
        setMReadyLayout((FrameLayout) findViewById(R.id.mbi));
        setMEditLayout((FrameLayout) findViewById(R.id.mbl));
        setBottomRoot((FrameLayout) findViewById(R.id.mbe));
        setTopRoot((FrameLayout) findViewById(R.id.mbj));
        setAvatarRoot((FrameLayout) findViewById(R.id.mbk));
        this.G = (FrameLayout) findViewById(R.id.mbn);
        RelativeLayout relativeLayout = this.H;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        FrameLayout mEditLayout = getMEditLayout();
        if (mEditLayout != null) {
            mEditLayout.setVisibility(8);
        }
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        setMultiTalkStrokeContext(new c(context2, this, getScreenFuncConfig()));
        c multiTalkStrokeContext = getMultiTalkStrokeContext();
        if (multiTalkStrokeContext != null) {
            multiTalkStrokeContext.f303406k = new l(this);
        }
        Context context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        setTopUiLayout(new f1(context3, this));
        Context context4 = getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        setAvatarLayout(new b0(context4, this));
        Context context5 = getContext();
        kotlin.jvm.internal.o.f(context5, "getContext(...)");
        setBottomUiLayout(new l0(context5, this, getScreenFuncConfig()));
        Context context6 = getContext();
        kotlin.jvm.internal.o.f(context6, "getContext(...)");
        this.I = new b1(context6, this);
        Context context7 = getContext();
        kotlin.jvm.internal.o.f(context7, "getContext(...)");
        setReadyUI(new j1(context7, this, getScreenFuncConfig()));
        setMScreenReportData(new k1());
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMCurrentIndex(int i16) {
        this.Q = i16;
        c multiTalkStrokeContext = getMultiTalkStrokeContext();
        if (multiTalkStrokeContext != null) {
            multiTalkStrokeContext.f303403h = i16;
            di5.l lVar = multiTalkStrokeContext.f303406k;
            if (lVar != null) {
            }
        }
        b1 b1Var = this.I;
        if (b1Var == null) {
            return;
        }
        y0 y0Var = b1Var.f303386j;
        if (y0Var != null) {
            y0Var.f303546h = i16;
        }
        b1Var.f303389m = i16;
    }

    private final void setMFilePath(String str) {
        c multiTalkStrokeContext = getMultiTalkStrokeContext();
        if (multiTalkStrokeContext != null) {
            multiTalkStrokeContext.f303402g = str;
        }
        this.N = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMMaxCount(int i16) {
        this.K = i16;
        c multiTalkStrokeContext = getMultiTalkStrokeContext();
        if (multiTalkStrokeContext != null) {
            multiTalkStrokeContext.f303404i = i16;
        }
        b1 b1Var = this.I;
        if (b1Var == null) {
            return;
        }
        y0 y0Var = b1Var.f303386j;
        if (y0Var != null) {
            y0Var.f303547i = i16;
        }
        b1Var.f303395s = (i16 / 10) + 1;
        b1Var.f303390n = i16;
    }

    private final void setMToken(String str) {
        c multiTalkStrokeContext = getMultiTalkStrokeContext();
        if (multiTalkStrokeContext != null) {
            multiTalkStrokeContext.f303401f = str;
        }
        this.M = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0097 A[Catch: all -> 0x009e, TRY_LEAVE, TryCatch #0 {all -> 0x009e, blocks: (B:19:0x0044, B:22:0x004c, B:26:0x0055, B:28:0x0065, B:29:0x006c, B:31:0x0074, B:32:0x008f, B:33:0x0097), top: B:72:0x0044 }] */
    @Override // m83.v0, m83.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(m83.a r7, android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m83.p.e(m83.a, android.os.Bundle):void");
    }

    @Override // m83.v0
    public View getBackgroundView() {
        return this.H;
    }

    @Override // m83.v0
    public String getCurrentFileMd5() {
        return w6.q(this.N);
    }

    @Override // m83.v0
    public int getLayoutId() {
        return R.layout.c3o;
    }

    public final p1 getMCurrentViewStatus() {
        return this.f303490J;
    }

    public final RelativeLayout getMReaderLayout() {
        return this.H;
    }

    public final b1 getThumbUiLayout() {
        return this.I;
    }

    public final FrameLayout getThumbnailRoot() {
        return this.G;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005c  */
    @Override // m83.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            r10 = this;
            android.widget.RelativeLayout r0 = r10.H
            if (r0 == 0) goto L87
            android.widget.RelativeLayout$LayoutParams r1 = new android.widget.RelativeLayout$LayoutParams
            r2 = -1
            r1.<init>(r2, r2)
            k83.n3 r2 = k83.o3.f287539e
            android.content.Context r3 = r10.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            int r3 = r2.a(r3)
            r5 = 90
            r6 = 2
            r7 = 17
            r8 = 3
            r9 = 16
            if (r3 == r5) goto L5c
            android.content.Context r3 = r10.getContext()
            kotlin.jvm.internal.o.f(r3, r4)
            int r2 = r2.a(r3)
            r3 = 270(0x10e, float:3.78E-43)
            if (r2 != r3) goto L33
            goto L5c
        L33:
            r1.removeRule(r9)
            r1.removeRule(r8)
            r1.removeRule(r7)
            r1.removeRule(r6)
            android.widget.FrameLayout r2 = r10.getTopRoot()
            kotlin.jvm.internal.o.d(r2)
            int r2 = r2.getId()
            r1.addRule(r8, r2)
            android.widget.FrameLayout r2 = r10.getBottomRoot()
            kotlin.jvm.internal.o.d(r2)
            int r2 = r2.getId()
            r1.addRule(r6, r2)
            goto L84
        L5c:
            r1.removeRule(r9)
            r1.removeRule(r8)
            r1.removeRule(r7)
            r1.removeRule(r6)
            android.widget.FrameLayout r2 = r10.getTopRoot()
            kotlin.jvm.internal.o.d(r2)
            int r2 = r2.getId()
            r1.addRule(r7, r2)
            android.widget.FrameLayout r2 = r10.getBottomRoot()
            kotlin.jvm.internal.o.d(r2)
            int r2 = r2.getId()
            r1.addRule(r9, r2)
        L84:
            r0.setLayoutParams(r1)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m83.p.h():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0068  */
    @Override // m83.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i() {
        /*
            Method dump skipped, instructions count: 500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m83.p.i():void");
    }

    @Override // m83.v0
    public void k() {
        super.k();
        r1.a(this.M, this.N);
        setMToken(null);
        setMFilePath(null);
    }

    @Override // m83.v0
    public void l() {
        setMToken(null);
        super.l();
    }

    @Override // m83.v0
    public void p() {
        this.L = false;
        super.p();
        b1 b1Var = this.I;
        if (b1Var != null) {
            b1Var.b();
        }
    }

    @Override // m83.v0
    public int q() {
        int iQ = super.q();
        FrameLayout frameLayout = this.G;
        if (frameLayout != null) {
            frameLayout.setVisibility(iQ);
        }
        return iQ;
    }

    @Override // m83.v0
    public void r(boolean z16) {
        super.r(z16);
        RelativeLayout relativeLayout = this.H;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(z16 ? 0 : 8);
    }

    public final void setMCurrentViewStatus(p1 p1Var) {
        c multiTalkStrokeContext = getMultiTalkStrokeContext();
        if (multiTalkStrokeContext != null) {
            multiTalkStrokeContext.f303400e = p1Var;
        }
        this.f303490J = p1Var;
    }

    public final void setMReaderLayout(RelativeLayout relativeLayout) {
        this.H = relativeLayout;
    }

    public final void setThumbUiLayout(b1 b1Var) {
        this.I = b1Var;
    }

    public final void setThumbnailRoot(FrameLayout frameLayout) {
        this.G = frameLayout;
    }

    public void x(Bundle bundle, int i16) {
        if (bundle != null) {
            setVisibility(0);
            setVisibility(0);
            if (this.M == null) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(hashCode());
                sb6.append(System.currentTimeMillis());
                setMToken(sb6.toString());
            }
            setMFilePath(bundle.getString("file_path"));
            String string = bundle.getString("file_ext");
            this.P = string;
            String str = this.N;
            if (str != null && string != null) {
                r6 r6Var = new r6(z7.a(str));
                if (r6Var.m() && r6Var.x()) {
                    k1 mScreenReportData = getMScreenReportData();
                    if (mScreenReportData != null) {
                        mScreenReportData.f303466g = this.P;
                    }
                    k1 mScreenReportData2 = getMScreenReportData();
                    if (mScreenReportData2 != null) {
                        mScreenReportData2.f303468i = this.N;
                    }
                    k1 mScreenReportData3 = getMScreenReportData();
                    if (mScreenReportData3 != null) {
                        mScreenReportData3.f303467h = w6.l(this.N);
                    }
                    HashMap map = new HashMap();
                    map.put("extra_param_disable_scale", "false");
                    map.put("extra_param_enable_receive_view_status_change", "true");
                    map.put("extra_param_bg_color", String.valueOf(getResources().getColor(R.color.f35355w)));
                    map.put("extra_param_disable_finish_activity", "true");
                    map.put("extra_param_disable_password", "true");
                    map.put("extra_param_set_max_scale", "3");
                    map.put("extra_param_can_download_when_plugin_error", "true");
                    map.put("extra_param_open_file_scene", "11");
                    String str2 = this.N;
                    String str3 = this.P;
                    String str4 = this.M;
                    q1 q1Var = q1.ReaderView;
                    Context context = getContext();
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                    r1.c(str2, str3, str4, true, map, q1Var, (Activity) context, this.H, new n(this), new o(this));
                }
            }
            r(true);
        }
    }
}
