package com.tencent.mm.plugin.webview.luggage.ipc;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.m0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import kotlin.Metadata;
import lj4.c;
import o65.d;
import tw4.a;

@a(7)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/webview/luggage/ipc/GaussianBlurProxyUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "lj4/b", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class GaussianBlurProxyUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f172197e = 0;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        oj.h0(getWindow());
        if (getIntent() == null) {
            finish();
            return;
        }
        if (getIntent().getBooleanExtra("key_gaussian_ui_blurmask", true)) {
            Bundle extras = getIntent().getExtras();
            IBinder binder = extras != null ? extras.getBinder("key_gaussian_ui_scrrenshot") : null;
            m0 m0Var = binder instanceof m0 ? (m0) binder : null;
            Bitmap bitmap = m0Var != null ? m0Var.f175148d : null;
            if (bitmap == null) {
                getWindow().getDecorView().setBackgroundColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_4));
            } else {
                d dVar = new d();
                dVar.f316908e.f316957b.b().d(1.0f);
                dVar.b(bitmap);
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                dVar.f316905b = width;
                dVar.f316906c = height;
                dVar.a(new lj4.d(this, bitmap));
            }
        } else {
            getWindow().getDecorView().setBackgroundColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_4));
        }
        getWindow().getDecorView().post(new c(this));
    }
}
