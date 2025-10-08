package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Context f98239d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f98240e;

    /* renamed from: f */
    public final /* synthetic */ String f98241f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(Context context, BaseFinderFeed baseFinderFeed, String str) {
        super(1);
        this.f98239d = context;
        this.f98240e = baseFinderFeed;
        this.f98241f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g42.d dVarR;
        String txt = (String) obj;
        kotlin.jvm.internal.o.g(txt, "txt");
        n4 n4Var = w5.f99145h;
        if (!n4Var.k()) {
            Context context = this.f98239d;
            kotlin.jvm.internal.o.g(context, "context");
            boolean z16 = context instanceof MMFragmentActivity;
            jz jzVar = z16 ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            int i16 = jzVar != null ? jzVar.f126830m : 0;
            Intent intent = new Intent();
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            String str = this.f98241f;
            String strA = n4Var.a(str, 156, i16 + 10000, iCurrentTimeMillis);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "click linkLayout, url:" + str + ", urlWithReportParams:" + strA, null);
            intent.putExtra("rawUrl", strA);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            jz jzVar2 = z16 ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar2 != null && (dVarR = pp2.k9.R(jzVar2, 0, 1, null)) != null) {
                dVarR.a(new g42.a(19, this.f98240e.getItemId()));
            }
        }
        return oh5.f0.f319900a;
    }
}
