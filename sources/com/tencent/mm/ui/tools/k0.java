package com.tencent.mm.ui.tools;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragment;

/* loaded from: classes7.dex */
public class k0 extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public String f197195a;

    /* renamed from: b, reason: collision with root package name */
    public ProgressDialog f197196b;

    /* renamed from: c, reason: collision with root package name */
    public Uri f197197c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f197198d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f197199e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMFragment f197200f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f197201g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o0 f197202h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Intent f197203i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f197204j;

    public k0(Intent intent, MMFragment mMFragment, String str, o0 o0Var, Intent intent2, int i16) {
        this.f197199e = intent;
        this.f197200f = mMFragment;
        this.f197201g = str;
        this.f197202h = o0Var;
        this.f197203i = intent2;
        this.f197204j = i16;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        try {
            Uri uri = this.f197197c;
            if (uri == null) {
                return null;
            }
            this.f197195a = p0.c(this.f197201g, com.tencent.mm.sdk.platformtools.x.a0(0, null, null, uri, false, 0.0f, 0, 0));
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AsyncObtainImage", e16, "", new Object[0]);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        if (!this.f197198d && !com.tencent.mm.sdk.platformtools.x8.K0(this.f197195a)) {
            Intent intent = this.f197203i;
            o0 o0Var = this.f197202h;
            if (o0Var != null) {
                intent.putExtra("CropImage_OutputPath", o0Var.a(this.f197195a));
            }
            intent.putExtra("CropImage_ImgPath", this.f197195a);
            this.f197200f.startActivityForResult(intent, this.f197204j);
        }
        this.f197196b.dismiss();
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        MMFragment mMFragment = this.f197200f;
        try {
            this.f197197c = this.f197199e.getData();
            this.f197198d = false;
            this.f197196b = tw4.e1.P(mMFragment.getContext(), mMFragment.getString(R.string.f46545yv), mMFragment.getString(R.string.f46422vf), true, true, new j0(this));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AsyncObtainImage", e16, "", new Object[0]);
        }
    }
}
