package com.tencent.mm.plugin.sns.ui;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public class v7 extends com.tencent.mm.plugin.sns.model.f2 {

    /* renamed from: c, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.model.h8 f160754c;

    /* renamed from: d, reason: collision with root package name */
    public final List f160755d;

    /* renamed from: e, reason: collision with root package name */
    public final ProgressDialog f160756e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o7 f160757f;

    public v7(o7 o7Var, com.tencent.mm.plugin.sns.model.h8 h8Var, List list) {
        this.f160757f = o7Var;
        this.f160756e = null;
        this.f160754c = h8Var;
        this.f160755d = list;
        MMActivity mMActivity = o7Var.f159994d;
        this.f160756e = tw4.e1.P(mMActivity, mMActivity.getString(R.string.f46545yv), o7Var.f159994d.getString(R.string.f46440vy), false, false, new u7(this, o7Var));
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public Object a(Object[] objArr) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.PicWidget$CommitTask");
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.PicWidget$CommitTask");
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.plugin.sns.model.h8 h8Var = this.f160754c;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.PicWidget");
        this.f160757f.getClass();
        SnsMethodCalculate.markStartTimeMs("commitImp", "com.tencent.mm.plugin.sns.ui.PicWidget");
        h8Var.V(this.f160755d);
        SnsMethodCalculate.markEndTimeMs("commitImp", "com.tencent.mm.plugin.sns.ui.PicWidget");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.PicWidget");
        this.f160754c = h8Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAsyncTask", "commit imp time " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        Boolean bool = Boolean.TRUE;
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.PicWidget$CommitTask");
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.PicWidget$CommitTask");
        return bool;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public ExecutorService b() {
        SnsMethodCalculate.markStartTimeMs("getExecutor", "com.tencent.mm.plugin.sns.ui.PicWidget$CommitTask");
        ExecutorService executorServiceRd = com.tencent.mm.plugin.sns.model.l4.rd();
        SnsMethodCalculate.markEndTimeMs("getExecutor", "com.tencent.mm.plugin.sns.ui.PicWidget$CommitTask");
        return executorServiceRd;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public void c(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.PicWidget$CommitTask");
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.PicWidget$CommitTask");
        super.c((Boolean) obj);
        this.f160756e.dismiss();
        com.tencent.mm.plugin.sns.model.h8 h8Var = this.f160754c;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.PicWidget");
        this.f160757f.p(h8Var);
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.PicWidget");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.PicWidget$CommitTask");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.PicWidget$CommitTask");
    }
}
