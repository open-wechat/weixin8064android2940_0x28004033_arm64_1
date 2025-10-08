package wf5;

import android.app.ProgressDialog;
import android.content.Context;
import android.webkit.ValueCallback;
import android.widget.Toast;
import gg5.w3;

/* loaded from: classes6.dex */
public class r implements hg5.o {

    /* renamed from: a, reason: collision with root package name */
    public boolean f391809a = false;

    /* renamed from: b, reason: collision with root package name */
    public ProgressDialog f391810b = null;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f391811c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f391812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f391813e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hg5.p f391814f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f391815g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f391816h;

    public r(String str, boolean z16, Context context, hg5.p pVar, boolean z17, ValueCallback valueCallback) {
        this.f391811c = str;
        this.f391812d = z16;
        this.f391813e = context;
        this.f391814f = pVar;
        this.f391815g = z17;
        this.f391816h = valueCallback;
    }

    @Override // hg5.o
    public void a() {
        d(this.f391811c + " \u4e0b\u8f7d\u66f4\u65b0\u4e2d");
    }

    @Override // hg5.o
    public void b(int i16) {
        ProgressDialog progressDialog;
        if (this.f391809a || (progressDialog = this.f391810b) == null) {
            return;
        }
        progressDialog.setProgress(i16);
    }

    @Override // hg5.o
    public void c(int i16) {
        this.f391809a = true;
        String str = this.f391811c;
        hg5.h hVarD = hg5.m.d(str);
        int iF = hVarD != null ? hVarD.f(true) : -1;
        boolean z16 = this.f391815g;
        switch (i16) {
            case -11:
                d(str + " \u66f4\u65b0\u5931\u8d25\uff0c\u63d2\u4ef6\u5b89\u88c5\u5931\u8d25\uff0cErrCode = " + i16);
                break;
            case -10:
                d(str + " \u66f4\u65b0\u5931\u8d25\uff0c\u63d2\u4ef6\u4e0b\u8f7d\u5931\u8d25\uff0cErrCode = " + i16);
                break;
            case -9:
                d(str + " \u66f4\u65b0\u5931\u8d25\uff0c\u63d2\u4ef6\u4e0b\u8f7d\u6216\u5b89\u88c5\u5931\u8d25\uff0cErrCode = " + i16);
                break;
            case -8:
                d(str + " \u66f4\u65b0\u5931\u8d25\uff0c\u672a\u627e\u5230\u53ef\u7528\u66f4\u65b0\uff0c\u5f53\u524d\u5df2\u5b89\u88c5\u7248\u672c" + iF + "\uff0cErrCode = " + i16);
                ProgressDialog progressDialog = this.f391810b;
                if (progressDialog != null && z16) {
                    progressDialog.dismiss();
                    break;
                }
                break;
            case -7:
                d(str + " \u66f4\u65b0\u5931\u8d25\uff0c\u914d\u7f6e\u4e2d\u672a\u5305\u542b\u63d2\u4ef6\u4fe1\u606f\uff0cErrCode = " + i16);
                break;
            case -6:
                d(str + " \u66f4\u65b0\u5931\u8d25\uff0c\u914d\u7f6e\u89e3\u6790\u5931\u8d25\uff0cErrCode = " + i16);
                break;
            case -5:
                d(str + " \u66f4\u65b0\u5931\u8d25\uff0c\u914d\u7f6e\u4e0b\u8f7d\u5931\u8d25\uff0cErrCode = " + i16);
                break;
            case -4:
                d(str + " \u66f4\u65b0\u5931\u8d25\uff0c\u5176\u5b83\u4efb\u52a1\u6b63\u5728\u66f4\u65b0\u63d2\u4ef6\uff0cErrCode = " + i16);
                break;
            case -3:
                d(str + " \u66f4\u65b0\u5931\u8d25\uff0c\u672a\u5230\u68c0\u67e5\u65f6\u95f4\uff0cErrCode = " + i16);
                break;
            case -2:
                d(str + " \u66f4\u65b0\u5931\u8d25\uff0c\u65e0\u7f51\u7edc\uff0cErrCode = " + i16);
                break;
            case -1:
                d(str + " \u66f4\u65b0\u88ab\u53d6\u6d88\uff0cErrCode = " + i16);
                break;
            case 0:
                d(str + " \u66f4\u65b0\u5b8c\u6210\uff0c\u5df2\u5b89\u88c5\u7248\u672c" + iF);
                ProgressDialog progressDialog2 = this.f391810b;
                if (progressDialog2 != null) {
                    progressDialog2.setProgress(100);
                    this.f391810b.getButton(-2).setVisibility(8);
                    this.f391810b.getButton(-1).setVisibility(0);
                    if (z16) {
                        this.f391810b.dismiss();
                        break;
                    }
                }
                break;
            default:
                d(str + " \u66f4\u65b0\u5931\u8d25\uff0c\u672a\u77e5\u9519\u8bef\uff0cErrCode = " + i16);
                break;
        }
        ValueCallback valueCallback = this.f391816h;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(Integer.valueOf(i16));
        }
    }

    public final void d(String str) {
        StringBuilder sb6 = new StringBuilder("showMessage, shouldAlert:");
        boolean z16 = this.f391812d;
        sb6.append(z16);
        sb6.append(", message:");
        sb6.append(str);
        w3.f("XWebDebugPluginHelper", sb6.toString());
        Context context = this.f391813e;
        if (!z16) {
            Toast.makeText(context, str, 0).show();
            return;
        }
        if (this.f391810b == null) {
            ProgressDialog progressDialog = new ProgressDialog(context);
            this.f391810b = progressDialog;
            progressDialog.setProgressStyle(1);
            this.f391810b.setMessage(str);
            this.f391810b.setCancelable(false);
            this.f391810b.setCanceledOnTouchOutside(false);
            this.f391810b.setButton(-2, "\u53d6\u6d88", new p(this));
            this.f391810b.setButton(-1, "\u5b8c\u6210", new q(this));
            this.f391810b.show();
            this.f391810b.getButton(-1).setVisibility(8);
        }
        this.f391810b.setMessage(str);
    }
}
