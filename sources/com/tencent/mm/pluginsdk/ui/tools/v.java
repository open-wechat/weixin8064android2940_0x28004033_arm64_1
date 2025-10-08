package com.tencent.mm.pluginsdk.ui.tools;

import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes6.dex */
public class v extends c75.r {

    /* renamed from: e */
    public final /* synthetic */ AppChooserUI f181464e;

    public v(AppChooserUI appChooserUI) {
        this.f181464e = appChooserUI;
    }

    @Override // c75.r
    public int e() {
        return R.layout.acr;
    }

    @Override // c75.r
    public void h(c75.s0 s0Var, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ResolveInfo resolveInfo;
        com.tencent.mm.pluginsdk.ui.otherway.v vVar = (com.tencent.mm.pluginsdk.ui.otherway.v) cVar;
        ImageView imageView = (ImageView) s0Var.n(R.id.e1s);
        TextView textView = (TextView) s0Var.n(R.id.e1t);
        TextView textView2 = (TextView) s0Var.n(R.id.e1r);
        Drawable drawable = vVar.f180593f;
        AppChooserUI appChooserUI = this.f181464e;
        if (drawable == null) {
            new c0(appChooserUI).execute(vVar);
        }
        imageView.setImageDrawable(vVar.f180593f);
        CharSequence charSequenceConcat = vVar.f180592e;
        if (appChooserUI.F && (resolveInfo = vVar.f180591d) != null && resolveInfo.activityInfo.packageName.equals(appChooserUI.G)) {
            charSequenceConcat = TextUtils.concat(charSequenceConcat, appChooserUI.getString(R.string.sy));
            if (appChooserUI.B == null) {
                appChooserUI.B = vVar;
            }
        }
        textView.setText(charSequenceConcat);
        boolean z17 = vVar.f180595h;
        if ((!z17 || vVar.f180596i || (z17 && vVar.f180598n && appChooserUI.I >= appChooserUI.f180897J)) && !vVar.f180597m) {
            textView2.setVisibility(8);
            return;
        }
        textView2.setVisibility(0);
        e0 e0Var = appChooserUI.P;
        if (e0Var == e0.UNINSTALL) {
            if (vVar.f180597m) {
                textView2.setText(R.string.wt);
            } else {
                textView2.setText(R.string.t8);
            }
            textView2.setEnabled(true);
            return;
        }
        if (e0Var == e0.DOWNLOADING) {
            textView2.setText(R.string.td);
            textView2.setEnabled(false);
        } else if (e0Var == e0.DOWNLOADED) {
            if (vVar.f180597m) {
                textView2.setText(R.string.yz);
            } else {
                textView2.setText(R.string.yy);
            }
            textView2.setEnabled(true);
        }
    }
}
