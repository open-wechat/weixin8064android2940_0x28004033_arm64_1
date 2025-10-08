package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.sdk.platformtools.z9;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public class l0 implements Continuation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseSearchWebViewUI f174467d;

    public l0(BaseSearchWebViewUI baseSearchWebViewUI) {
        this.f174467d = baseSearchWebViewUI;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return th5.m.f364638d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        if (obj instanceof e80.g1) {
            e80.g1 g1Var = (e80.g1) obj;
            if (g1Var.f219659b == -1 && g1Var.f219660c == 0) {
                boolean zE9 = this.f174467d.E9();
                e80.f1 f1VarA = g1Var.a();
                int i16 = 0;
                boolean z16 = 1;
                RecordMediaReportInfo recordMediaReportInfo = g1Var.f219663f;
                if (recordMediaReportInfo != null) {
                    int iIntValue = ((Integer) recordMediaReportInfo.b("KEY_MEDIA_SOURCE_INT", -1)).intValue();
                    if (iIntValue != 1 && iIntValue != 2) {
                        i16 = 1;
                    }
                    z16 = i16;
                    i16 = iIntValue;
                }
                int i17 = zE9 ? z16 != 0 ? 21 : 20 : z16 != 0 ? 19 : 18;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "isSearchState = %b, source = %d, isFromAlbum = %b, model.getReportInfo() = %s, type = %d.", Boolean.valueOf(zE9), Integer.valueOf(i17), Boolean.valueOf(z16), recordMediaReportInfo, Integer.valueOf(i16));
                String str = f1VarA.f219648b;
                Bundle bundle = new Bundle();
                bundle.putString("key_image_path", str);
                bundle.putInt("key_img_source", i17);
                com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, bundle, BaseSearchWebViewUI$$d.class, null);
            }
        }
    }
}
