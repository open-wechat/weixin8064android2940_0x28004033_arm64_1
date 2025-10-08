package com.tencent.mm.plugin.topstory.ui.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.feature.emoji.q0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import tw4.e1;

/* loaded from: classes6.dex */
public class w implements d30.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f165273a;

    public w(l lVar, WeakReference weakReference) {
        this.f165273a = weakReference;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        Context context = (Context) this.f165273a.get();
        if (context == null || TextUtils.isEmpty(str2) || !w6.k(str2)) {
            return;
        }
        if (!y1.c(str2)) {
            Intent intent = new Intent();
            intent.putExtra("Retr_File_Name", str2);
            intent.putExtra("Retr_Compress_Type", 0);
            intent.putExtra("Retr_Msg_Type", 0);
            intent.addFlags(268435456);
            oq4.l.u(context, ".ui.transmit.MsgRetransmitUI", intent, null);
            return;
        }
        IEmojiInfo iEmojiInfoGa = ((q0) ((z5) bv4.n0.c(z5.class))).ga(rj.k.e(str2));
        if (iEmojiInfoGa == null || !((EmojiInfo) iEmojiInfoGa).H0()) {
            iEmojiInfoGa = ((q0) ((z5) bv4.n0.c(z5.class))).ga(((q0) ((z5) bv4.n0.c(z5.class))).da(a3.f181960a, str2));
        }
        long jL = iEmojiInfoGa == null ? 0L : w6.l(((EmojiInfo) iEmojiInfoGa).X0());
        if (iEmojiInfoGa != null) {
            str2 = ((EmojiInfo) iEmojiInfoGa).X0();
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        boolean z16 = (com.tencent.mm.sdk.platformtools.x.F(str2, options) != null && options.outHeight > ho.c.c()) || options.outWidth > ho.c.c();
        if (jL > ho.c.a() || z16) {
            e1.x(context, context.getString(R.string.bvm), "", context.getString(R.string.f48130fz1), null);
            e1.B(context, context.getString(R.string.bvm), "", context.getString(R.string.f48130fz1), "", false, new u(this), new v(this));
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("Retr_File_Name", iEmojiInfoGa != null ? ((EmojiInfo) iEmojiInfoGa).getMd5() : "");
        intent2.putExtra("Retr_Msg_Type", 5);
        intent2.putExtra("Retr_MsgImgScene", 1);
        oq4.l.u(context, ".ui.transmit.MsgRetransmitUI", intent2, null);
    }
}
