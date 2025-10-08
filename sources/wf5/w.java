package wf5;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.text.TextUtils;
import gg5.w3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public class w implements eg5.a {

    /* renamed from: a */
    public final Context f391828a;

    /* renamed from: b */
    public final boolean f391829b;

    /* renamed from: c */
    public ProgressDialog f391830c;

    /* renamed from: d */
    public boolean f391831d = false;

    /* renamed from: e */
    public boolean f391832e = false;

    /* renamed from: f */
    public final List f391833f = new ArrayList();

    public w(Context context, boolean z16) {
        this.f391828a = context;
        this.f391829b = context instanceof Activity ? z16 : false;
        h("\u00b7 \u5f00\u59cb\u68c0\u67e5\u66f4\u65b0 (\u70b9\u7a7a\u767d\u533a\u57df\u53d6\u6d88)");
    }

    @Override // eg5.a
    public void a(boolean z16, int i16, int i17, HashMap map) {
        h("\u00b7 \u97f3\u9891\u52a9\u542c\u53c2\u6570\u66f4\u65b0\u5b8c\u6210");
    }

    @Override // eg5.a
    public void b(int i16) {
        try {
            if (!this.f391832e) {
                h("\u00b7 \u5185\u6838\u66f4\u65b0\u4e2d");
                this.f391832e = true;
            }
            ProgressDialog progressDialog = this.f391830c;
            if (progressDialog != null) {
                progressDialog.setCancelable(false);
                this.f391830c.setProgress(i16);
            }
        } catch (Exception e16) {
            w3.f("XWebDebugRuntimeHelper", "onUpdateProgressed error:" + e16);
        }
    }

    @Override // eg5.a
    public void c() {
        h("\u00b7 \u4e3b\u914d\u7f6e\u66f4\u65b0\u5b8c\u6210");
    }

    @Override // eg5.a
    public void d(int i16) {
        this.f391832e = false;
        if (i16 == 0) {
            h("\u00b7 \u5f00\u59cb\u66f4\u65b0\u5185\u6838");
        } else {
            h("\u00b7 \u5f00\u59cb\u66f4\u65b0\u5185\u6838(predown)");
        }
    }

    @Override // eg5.a
    public void e() {
        h("\u00b7 \u63d2\u4ef6\u914d\u7f6e\u66f4\u65b0\u5b8c\u6210");
    }

    @Override // eg5.a
    public void f(int i16, int i17) {
        try {
            if (i16 == 0) {
                h("\u00b7 \u66f4\u65b0\u5b8c\u6210\uff0c\u70b9\u51fb\u91cd\u542f\u751f\u6548");
                this.f391831d = true;
                ProgressDialog progressDialog = this.f391830c;
                if (progressDialog != null) {
                    progressDialog.setCancelable(true);
                    this.f391830c.setCanceledOnTouchOutside(true);
                    this.f391830c.setProgress(100);
                }
            } else if (i16 == -2) {
                h("\u00b7 \u66f4\u65b0\u53d6\u6d88(\u53ef\u80fd\u65e0\u65b0\u5185\u6838)");
                ProgressDialog progressDialog2 = this.f391830c;
                if (progressDialog2 != null) {
                    progressDialog2.setCancelable(true);
                    this.f391830c.setCanceledOnTouchOutside(true);
                }
            } else {
                h("\u00b7 \u66f4\u65b0\u5931\u8d25\uff0c\u9519\u8bef\u7801:" + i17);
                ProgressDialog progressDialog3 = this.f391830c;
                if (progressDialog3 != null) {
                    progressDialog3.setCancelable(true);
                    this.f391830c.setCanceledOnTouchOutside(true);
                }
            }
        } catch (Exception e16) {
            w3.f("XWebDebugRuntimeHelper", "onUpdateFinished error:" + e16);
        }
    }

    @Override // eg5.a
    public void g(boolean z16) {
        h("\u00b7 \u591aProfile\u5f00\u5173\u66f4\u65b0\u5b8c\u6210:" + z16);
    }

    public final void h(String str) {
        StringBuilder sb6 = new StringBuilder("showMessage, shouldAlert:");
        boolean z16 = this.f391829b;
        sb6.append(z16);
        sb6.append(", message:");
        sb6.append(str);
        w3.f("XWebDebugRuntimeHelper", sb6.toString());
        if (z16) {
            if (this.f391830c == null) {
                ProgressDialog progressDialog = new ProgressDialog(this.f391828a);
                this.f391830c = progressDialog;
                progressDialog.setProgressStyle(1);
                this.f391830c.setMessage(str);
                this.f391830c.setOnCancelListener(new v(this));
                this.f391830c.setCancelable(true);
                this.f391830c.show();
            }
            List list = this.f391833f;
            list.add(str);
            this.f391830c.setMessage(TextUtils.join("\n", list));
        }
    }
}
