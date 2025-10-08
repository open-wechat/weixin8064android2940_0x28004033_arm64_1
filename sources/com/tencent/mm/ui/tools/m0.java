package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class m0 extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public String f197242a;

    /* renamed from: b, reason: collision with root package name */
    public ProgressDialog f197243b;

    /* renamed from: c, reason: collision with root package name */
    public Uri f197244c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f197245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f197246e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f197247f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f197248g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o0 f197249h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Intent f197250i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f197251j;

    public m0(Intent intent, Activity activity, String str, o0 o0Var, Intent intent2, int i16) {
        this.f197246e = intent;
        this.f197247f = activity;
        this.f197248g = str;
        this.f197249h = o0Var;
        this.f197250i = intent2;
        this.f197251j = i16;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        try {
            Uri uri = this.f197244c;
            if (uri == null) {
                return null;
            }
            this.f197242a = p0.c(this.f197248g, com.tencent.mm.sdk.platformtools.x.a0(0, null, null, uri, false, 0.0f, 0, 0));
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AsyncObtainImage", e16, "doInBackground", new Object[0]);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        if (this.f197245d || com.tencent.mm.sdk.platformtools.x8.K0(this.f197242a)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AsyncObtainImage", "onPostExecute error, filePath:%s", this.f197242a);
        } else {
            Intent intent = this.f197250i;
            o0 o0Var = this.f197249h;
            if (o0Var != null) {
                intent.putExtra("CropImage_OutputPath", o0Var.a(this.f197242a));
            }
            intent.putExtra("CropImage_ImgPath", this.f197242a);
            Activity activity = this.f197247f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(this.f197251j));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/ui/tools/AsyncObtainImage$2", "onPostExecute", "(Ljava/lang/Integer;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
        this.f197243b.dismiss();
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        try {
            this.f197244c = this.f197246e.getData();
            this.f197245d = false;
            Activity activity = this.f197247f;
            this.f197243b = tw4.e1.P(activity, activity.getString(R.string.f46545yv), this.f197247f.getString(R.string.f46422vf), true, true, new l0(this));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AsyncObtainImage", e16, "onPreExecute", new Object[0]);
        }
    }
}
