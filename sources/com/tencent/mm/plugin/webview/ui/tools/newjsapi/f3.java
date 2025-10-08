package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import com.tencent.mm.plugin.fav.api.DoFavoriteData;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/f3;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/plugin/fav/api/DoFavoriteData;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
final class f3 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        DoFavoriteData doFavoriteData = (DoFavoriteData) obj;
        if (doFavoriteData == null) {
            Bundle bundle = new Bundle();
            bundle.putInt("key_result_code", 2);
            return bundle;
        }
        String str = doFavoriteData.f94685d;
        if (str == null) {
            kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            throw null;
        }
        String str2 = doFavoriteData.f94686e;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("excerptJson");
            throw null;
        }
        String str3 = doFavoriteData.f94687f;
        if (str3 == null) {
            kotlin.jvm.internal.o.o("cover");
            throw null;
        }
        String str4 = doFavoriteData.f94688g;
        if (str4 == null) {
            kotlin.jvm.internal.o.o("initUrl");
            throw null;
        }
        String str5 = doFavoriteData.f94689h;
        if (str5 == null) {
            kotlin.jvm.internal.o.o("pageKey");
            throw null;
        }
        String str6 = doFavoriteData.f94690i;
        if (str6 == null) {
            kotlin.jvm.internal.o.o("displayName");
            throw null;
        }
        String str7 = doFavoriteData.f94691m;
        if (str7 == null) {
            kotlin.jvm.internal.o.o("itemShowTypeStr");
            throw null;
        }
        String str8 = doFavoriteData.f94692n;
        if (str8 == null) {
            kotlin.jvm.internal.o.o("srcUserName");
            throw null;
        }
        String str9 = doFavoriteData.f94693o;
        if (str9 == null) {
            kotlin.jvm.internal.o.o("jsUserName");
            throw null;
        }
        int iM = n4.f176254d.m(str, str2, str3, str4, str5, str6, str7, str8, str9);
        vz1.b4 b4Var = (vz1.b4) bv4.n0.c(vz1.b4.class);
        String str10 = doFavoriteData.f94689h;
        if (str10 == null) {
            kotlin.jvm.internal.o.o("pageKey");
            throw null;
        }
        ((com.tencent.mm.plugin.fav.ui.z9) b4Var).getClass();
        vz1.d2 d2VarW6 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().w6(str10);
        long j16 = d2VarW6 != null ? d2VarW6.field_localId : -1L;
        Bundle bundle2 = new Bundle();
        bundle2.putInt("key_result_code", iM);
        bundle2.putLong("key_result_id", j16);
        return bundle2;
    }
}
