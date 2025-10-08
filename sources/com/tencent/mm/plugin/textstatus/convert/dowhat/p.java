package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class p implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f163342a;

    public p(u uVar) {
        this.f163342a = uVar;
    }

    @Override // com.tencent.mm.plugin.textstatus.convert.dowhat.u
    public void a(View v16, String iconId) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(iconId, "iconId");
        m2.j("MicroMsg.TextStatus.DoWhatItemGroupConvert", "onItemClick: iconId:".concat(iconId), null);
        this.f163342a.a(v16, iconId);
    }
}
