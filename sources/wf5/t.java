package wf5;

import android.app.ProgressDialog;
import android.content.Context;
import android.webkit.ValueCallback;
import gg5.n0;
import gg5.o0;
import gg5.v0;
import gg5.w3;
import java.io.File;

/* loaded from: classes6.dex */
public class t extends v0 {

    /* renamed from: f, reason: collision with root package name */
    public ProgressDialog f391818f = null;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f391819g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ hg5.h f391820h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f391821i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f391822j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f391823k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f391824l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f391825m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f391826n;

    public t(Context context, hg5.h hVar, int i16, boolean z16, String str, String str2, boolean z17, ValueCallback valueCallback) {
        this.f391819g = context;
        this.f391820h = hVar;
        this.f391821i = i16;
        this.f391822j = z16;
        this.f391823k = str;
        this.f391824l = str2;
        this.f391825m = z17;
        this.f391826n = valueCallback;
    }

    @Override // gg5.v0
    public Object d(Object[] objArr) {
        File file;
        hg5.h hVar = this.f391820h;
        boolean z16 = true;
        try {
            int iF = hVar.f(true);
            int i16 = this.f391821i;
            if (i16 <= 0) {
                i16 = 99999;
                if (iF >= 99999) {
                    i16 = iF + 1;
                }
            } else if (iF > 0) {
                String strO = hVar.o(iF);
                hVar.u(-1, true);
                if (strO != null && !strO.isEmpty()) {
                    gg5.v.h(strO);
                }
            }
            o0 o0Var = new o0();
            n0 n0Var = o0Var.f247046m;
            n0Var.f247011e = i16;
            o0Var.f247043j = false;
            n0Var.f247029w = hVar.g(i16, false);
            file = new File(n0Var.f247029w);
            try {
                if (this.f391822j) {
                    gg5.v.f(this.f391819g.getAssets().open(this.f391823k), file);
                } else {
                    gg5.v.d(this.f391824l, file.getPath());
                }
                o0Var.f247039f = gg5.y.c(file.getPath());
                o0Var.f247045l = true;
                if (hVar.s(o0Var) != 0) {
                    z16 = false;
                }
                return Boolean.valueOf(z16);
            } catch (Exception e16) {
                e = e16;
                w3.c("XWebDebugPluginHelper", "loadZipFormatPluginFromLocal error: " + e);
                if (file != null) {
                    gg5.v.h(file.getAbsolutePath());
                }
                return Boolean.FALSE;
            }
        } catch (Exception e17) {
            e = e17;
            file = null;
        }
    }

    @Override // gg5.v0
    public void g(Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            this.f391818f.setMessage("\u5b89\u88c5\u5b8c\u6210");
        } else {
            String str = this.f391822j ? "asset/" : "sdcard/apkxwebtest/";
            this.f391818f.setMessage("\u5b89\u88c5\u5931\u8d25\uff0c\u8bf7\u786e\u4fdd\u6587\u4ef6\u5b58\u5728: " + str + this.f391823k);
        }
        this.f391818f.getButton(-1).setVisibility(0);
        if (this.f391825m) {
            this.f391818f.hide();
        }
        ValueCallback valueCallback = this.f391826n;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(bool);
        }
    }

    @Override // gg5.v0
    public void h() {
        ProgressDialog progressDialog = new ProgressDialog(this.f391819g);
        this.f391818f = progressDialog;
        progressDialog.setProgressStyle(0);
        this.f391818f.setMessage("\u5b89\u88c5\u4e2d");
        this.f391818f.setCancelable(false);
        this.f391818f.setCanceledOnTouchOutside(false);
        this.f391818f.setButton(-1, "\u5b8c\u6210", new s(this));
        this.f391818f.show();
        this.f391818f.getButton(-1).setVisibility(8);
    }
}
