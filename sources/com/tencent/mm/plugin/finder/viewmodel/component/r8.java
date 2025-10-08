package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class r8 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ b9 f127641d;

    public r8(b9 b9Var) {
        this.f127641d = b9Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "onItemClick: position:" + i16, null);
        qi2.m mVar = (qi2.m) holder.f20435i;
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", 16);
        String strK = mVar.k();
        long jM = mVar.m();
        mVar.g();
        intent.putExtra("key_topic_title", strK);
        intent.putExtra("KEY_TOPIC_ID", jM);
        intent.putExtra("KEY_FROM_PAID_COLLECTION", true);
        FinderContact finderContactB = mVar.b();
        intent.putExtra("paid_collection_username", finderContactB != null ? finderContactB.getUsername() : null);
        intent.putExtra("KEY_OPEN_PLAYLIST_DRAWER", true);
        intent.putExtra("key_ref_object_id", mVar.j());
        intent.putExtra("paid_collection_info", mVar.f337394d.toByteArray());
        fz fzVar = jz.f126821y1;
        b9 b9Var = this.f127641d;
        fz.e(fzVar, b9Var.getContext(), intent, 0L, null, 0, 0, false, 0, 252, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).kh(b9Var.getContext(), intent);
    }
}
