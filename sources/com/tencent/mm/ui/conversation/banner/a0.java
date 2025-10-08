package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;
import java.util.Collections;
import nt0.a9;
import nt0.c9;
import nt0.d9;

/* loaded from: classes7.dex */
public class a0 extends yp4.b {

    /* renamed from: m */
    public a9 f194592m;

    /* renamed from: n */
    public View f194593n;

    /* renamed from: o */
    public View f194594o;

    /* renamed from: p */
    public TextView f194595p;

    public a0(Context context) {
        super(context);
        this.f194592m = null;
        d9.e().f314175a = new r(this);
        c9 c9Var = d9.e().f314175a;
        if (c9Var != null) {
            ((r) c9Var).a();
        }
    }

    public static void m(a0 a0Var, Context context, boolean z16) {
        a0Var.getClass();
        if (context == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClass(context, BindMContactIntroUI.class);
        intent.putExtra("key_upload_scene", 8);
        if (z16) {
            intent.putExtra("bind_scene", 2);
        }
        intent.putExtra("KEnterFromBanner", true);
        MMWizardActivity.O6(context, intent);
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 3, 1);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 1, 1);
        }
    }

    @Override // yp4.b
    public void a() {
        d9.e().f314175a = null;
    }

    @Override // yp4.b
    public int c() {
        return R.layout.bvr;
    }

    @Override // yp4.b
    public void i(View view) {
        this.f194594o = view.findViewById(R.id.aey);
        this.f194593n = view.findViewById(R.id.af3);
        this.f194595p = (TextView) view.findViewById(R.id.j9d);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0005  */
    @Override // yp4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j() {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.banner.a0.j():boolean");
    }

    @Override // yp4.b
    public void l(int i16) {
        if (!this.f438414i) {
            if (i16 == 0) {
                m2.e("MicroMsg.MainFrameBanner", "isViewInitialized() should not be false!", null);
                return;
            }
            return;
        }
        View view = this.f194594o;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/banner/MainFrameBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/conversation/banner/MainFrameBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
