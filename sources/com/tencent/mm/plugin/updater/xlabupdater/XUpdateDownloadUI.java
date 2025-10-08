package com.tencent.mm.plugin.updater.xlabupdater;

import android.content.Context;
import android.text.TextPaint;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.r1;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ma4.e;
import oh5.h;
import pa4.c0;
import pa4.e0;
import pa4.i;
import pa4.k;
import pa4.l;
import pa4.m;
import pa4.n;
import pa4.p;
import s65.a1;
import tw4.a;
import wq4.c96;

@a(4)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/updater/xlabupdater/XUpdateDownloadUI;", "Lcom/tencent/mm/plugin/updater/xlabupdater/DialogDownloadUI;", "<init>", "()V", "plugin-updater_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class XUpdateDownloadUI extends DialogDownloadUI {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f165441r = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f165442i;

    /* renamed from: m, reason: collision with root package name */
    public g0 f165443m;

    /* renamed from: n, reason: collision with root package name */
    public g0 f165444n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f165445o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f165446p;

    /* renamed from: q, reason: collision with root package name */
    public ProgressBar f165447q;

    public XUpdateDownloadUI() {
        h.a(new p(this));
        h.a(new pa4.h(this));
        this.f165442i = -1;
    }

    @Override // com.tencent.mm.plugin.updater.xlabupdater.DialogDownloadUI
    public void N6(String msg) {
        o.g(msg, "msg");
        m2.j("MicroMsg.XUpdate.XUpdateDownloadUI", "onDownloadFail ", null);
        a1.f(new k(this));
    }

    @Override // com.tencent.mm.plugin.updater.xlabupdater.DialogDownloadUI
    public void O6(double d16) {
        m2.j("MicroMsg.XUpdate.XUpdateDownloadUI", "onDownloadProgress " + d16, null);
        ProgressBar progressBar = this.f165447q;
        if (progressBar != null) {
            progressBar.setProgress((int) d16, true);
        }
    }

    @Override // com.tencent.mm.plugin.updater.xlabupdater.DialogDownloadUI
    public void P6(c96 info) throws IOException {
        o.g(info, "info");
        m2.j("MicroMsg.XUpdate.XUpdateDownloadUI", "onDownloadSuccess ", null);
        c0 c0Var = c0.f326176a;
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        c0Var.k(context, info);
        T6();
        finish();
    }

    @Override // com.tencent.mm.plugin.updater.xlabupdater.DialogDownloadUI
    public void Q6() {
        int i16 = this.f165442i;
        c0 c0Var = c0.f326176a;
        String cdnUrl = M6().f396253p;
        o.f(cdnUrl, "cdnUrl");
        if (i16 == c0Var.e(cdnUrl)) {
            m2.j("MicroMsg.XUpdate.XUpdateDownloadUI", "curShowingStatus == XUpdateHelper.getCurStatus, dont need changeDialog " + this.f165442i, null);
            return;
        }
        String cdnUrl2 = M6().f396253p;
        o.f(cdnUrl2, "cdnUrl");
        boolean z16 = true;
        if (!(c0Var.e(cdnUrl2) == 0)) {
            String cdnUrl3 = M6().f396253p;
            o.f(cdnUrl3, "cdnUrl");
            if (c0Var.e(cdnUrl3) == 1) {
                this.f165442i = 1;
                U6();
                return;
            }
            return;
        }
        this.f165442i = 0;
        r1 r1Var = new r1(this);
        String string = M6().f396249i;
        if (string == null || string.length() == 0) {
            string = getString(R.string.k3v);
        }
        r1Var.g(string);
        String string2 = M6().f396251n;
        if (string2 == null || string2.length() == 0) {
            string2 = getString(R.string.f46346t8);
        }
        r1Var.n(string2);
        String string3 = M6().f396252o;
        if (string3 != null && string3.length() != 0) {
            z16 = false;
        }
        if (z16) {
            string3 = getString(R.string.f46319sg);
        }
        r1Var.j(string3);
        r1Var.l(new n(this));
        r1Var.i(new pa4.o(this));
        r1Var.o();
        this.f165443m = r1Var.f198589c;
    }

    @Override // com.tencent.mm.plugin.updater.xlabupdater.DialogDownloadUI
    public void R6(String mediaId, c96 info) {
        o.g(mediaId, "mediaId");
        o.g(info, "info");
        m2.j("MicroMsg.XUpdate.XUpdateDownloadUI", "onMergeSuccess ", null);
        ((la4.o) ((e) n0.c(e.class))).aa(this, e0.f326186d.b().f396247g);
    }

    public final void T6() {
        m2.j("MicroMsg.XUpdate.XUpdateDownloadUI", "hideDownloadingDialog: ", null);
        a1.f(new i(this));
    }

    public final void U6() {
        TextPaint paint;
        r1 r1Var = new r1(this);
        r1Var.d(ad.b(getContext()).inflate(R.layout.d2u, (ViewGroup) null));
        r1Var.n(getString(R.string.k3u));
        r1Var.l(new l(this));
        r1Var.j(getString(R.string.f46319sg));
        r1Var.i(new m(this));
        r1Var.o();
        g0 g0Var = r1Var.f198589c;
        this.f165444n = g0Var;
        this.f165445o = (TextView) g0Var.findViewById(R.id.otd);
        this.f165446p = (TextView) g0Var.findViewById(R.id.otb);
        ProgressBar progressBar = (ProgressBar) g0Var.findViewById(R.id.otc);
        this.f165447q = progressBar;
        if (progressBar != null) {
            progressBar.setProgress(this.f165438e, false);
        }
        TextView textView = this.f165445o;
        if (textView != null && (paint = textView.getPaint()) != null) {
            oj.p0(paint);
        }
        TextView textView2 = this.f165445o;
        if (textView2 != null) {
            String string = M6().f396263z;
            if (string == null || string.length() == 0) {
                string = getString(R.string.k3t);
            }
            textView2.setText(string);
        }
        TextView textView3 = this.f165446p;
        if (textView3 == null) {
            return;
        }
        String str = M6().f396263z;
        if (str == null || str.length() == 0) {
            str = getString(R.string.k3s) + x8.g0(M6().f396246f);
        }
        textView3.setText(str);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }
}
