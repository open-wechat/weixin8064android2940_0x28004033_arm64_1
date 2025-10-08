package com.tencent.mm.plugin.finder.drama.detail;

import android.app.Activity;
import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.Arrays;
import tw4.t4;
import wq4.tb2;
import wq4.yw3;
import y42.l0;
import y42.t2;

/* loaded from: classes2.dex */
public final class f implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f99464d;

    public f(h hVar) {
        this.f99464d = hVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            h hVar = this.f99464d;
            Activity context = hVar.getContext();
            long j16 = hVar.f99480u;
            tb2 tb2Var = hVar.f99466d;
            long j17 = tb2Var != null ? tb2Var.getLong(0) : 0L;
            kotlin.jvm.internal.o.g(context, "context");
            String str = String.format("t=weixin_report/w_type&scene=%s&wechat_real_lang=%s&feed_id=%s&topic_id=%s", Arrays.copyOf(new Object[]{Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_CODEC_EXCEPTION), k2.d(), ah0.v.t(j16), ah0.v.t(j17)}, 4));
            kotlin.jvm.internal.o.f(str, "format(...)");
            t2 t2Var = t2.f429717a;
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            yw3 yw3Var = new yw3();
            yw3Var.set(0, "wxalite949d20096e938e0a9b88fb5793431a26");
            yw3Var.set(2, str);
            finderJumpInfo.setLite_app_info(yw3Var);
            t2.I(t2Var, context, new l0(finderJumpInfo), null, null, null, 28, null);
        }
    }
}
