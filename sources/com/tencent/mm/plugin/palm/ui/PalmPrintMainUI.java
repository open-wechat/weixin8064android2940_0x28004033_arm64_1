package com.tencent.mm.plugin.palm.ui;

import ae3.k;
import androidx.appcompat.app.AppCompatActivity;
import be3.f;
import be3.q0;
import be3.y;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.z;
import tw4.a;
import wq4.at4;
import wv.l;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/palm/ui/PalmPrintMainUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "plugin-face_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class PalmPrintMainUI extends VASActivity {

    /* renamed from: e */
    public k f144069e;

    /* renamed from: m */
    public boolean f144074m;

    /* renamed from: n */
    public Integer f144075n;

    /* renamed from: r */
    public f f144079r;

    /* renamed from: f */
    public String f144070f = "";

    /* renamed from: g */
    public String f144071g = "";

    /* renamed from: h */
    public String f144072h = "";

    /* renamed from: i */
    public String f144073i = "";

    /* renamed from: o */
    public String f144076o = "";

    /* renamed from: p */
    public String f144077p = "";

    /* renamed from: q */
    public final at4 f144078q = new at4();

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dmr;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{q0.class, y.class});
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m2.j("MicroMsg.palmPrintMainUI", "[onBackPressed]", null);
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        y yVar = (y) d05.z.f207384a.a(context).a(y.class);
        yVar.getClass();
        m2.j("MicroMsg.PalmPrintCameraSettingUIC", "[onCancel]", null);
        yVar.D3(1, "cancel", "");
    }

    /* JADX WARN: Removed duplicated region for block: B:247:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0515  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r26) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 1384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.palm.ui.PalmPrintMainUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        k kVar = this.f144069e;
        if (kVar != null) {
            String str = kVar.f2723e;
            if (str == null || str.length() == 0) {
                return;
            }
            m2.j("MicroMsg.PalmPrintLogic", "[release] currentCdnMediaId \uff1a" + kVar.f2723e, null);
            ((l) ((xv.z) n0.c(xv.z.class))).ma(kVar.f2723e);
            kVar.f2723e = "";
        }
    }
}
