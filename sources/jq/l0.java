package jq;

import android.os.Bundle;
import com.tencent.mm.emoji.sync.EmojiSyncLoaderIPC$EmojiSyncData;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class l0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ q0 f281965d;

    public l0(q0 q0Var) {
        this.f281965d = q0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        q0 q0Var = this.f281965d;
        m2.j(q0Var.f281988b, "init data callback: " + bundle, null);
        q0Var.h(bundle != null ? (EmojiSyncLoaderIPC$EmojiSyncData) bundle.getParcelable("data") : null);
    }
}
