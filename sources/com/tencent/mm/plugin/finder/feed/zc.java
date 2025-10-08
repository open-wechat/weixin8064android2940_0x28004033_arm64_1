package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class zc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ hd f105383d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(hd hdVar) {
        super(0);
        this.f105383d = hdVar;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent;
        Context context = this.f105383d.f101034d;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        boolean booleanExtra = false;
        if (activity != null && (intent = activity.getIntent()) != null) {
            booleanExtra = intent.getBooleanExtra("key_show_first_like_tag", false);
        }
        return Boolean.valueOf(booleanExtra);
    }
}
