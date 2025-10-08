package com.tencent.mm.plugin.webview.luggage;

import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.app.p7;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public class v3 implements lj4.h {
    private v3() {
    }

    @Override // lj4.h
    public void a(Context context, Bundle bundle, lj4.e eVar) {
        String string = bundle.getString("img_path");
        if (!com.tencent.mm.sdk.platformtools.y1.c(string)) {
            Intent intent = new Intent();
            intent.putExtra("Retr_File_Name", string);
            intent.putExtra("Retr_Compress_Type", 0);
            intent.putExtra("Retr_Msg_Type", 0);
            intent.addFlags(268435456);
            ((p7) wi4.a.f392260a).s(intent, context);
            eVar.f(null);
            return;
        }
        IEmojiInfo iEmojiInfoGa = ((com.tencent.mm.feature.emoji.q0) ((z5) bv4.n0.c(z5.class))).ga(rj.k.e(string));
        if (iEmojiInfoGa == null || !((EmojiInfo) iEmojiInfoGa).H0()) {
            iEmojiInfoGa = ((com.tencent.mm.feature.emoji.q0) ((z5) bv4.n0.c(z5.class))).ga(((com.tencent.mm.feature.emoji.q0) ((z5) bv4.n0.c(z5.class))).da(com.tencent.mm.sdk.platformtools.a3.f181960a, string));
        }
        long jL = iEmojiInfoGa == null ? 0L : w6.l(((EmojiInfo) iEmojiInfoGa).X0());
        if (iEmojiInfoGa != null) {
            string = ((EmojiInfo) iEmojiInfoGa).X0();
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        boolean z16 = (com.tencent.mm.sdk.platformtools.x.F(string, options) != null && options.outHeight > ho.c.c()) || options.outWidth > ho.c.c();
        if (jL > ho.c.a() || z16) {
            tw4.e1.x(context, context.getString(R.string.bvm), "", context.getString(R.string.f48130fz1), null);
            tw4.e1.B(context, context.getString(R.string.bvm), "", context.getString(R.string.f48130fz1), "", false, new t3(this, eVar), new u3(this, eVar));
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("Retr_File_Name", iEmojiInfoGa != null ? ((EmojiInfo) iEmojiInfoGa).getMd5() : "");
        intent2.putExtra("Retr_Msg_Type", 5);
        intent2.putExtra("Retr_MsgImgScene", 1);
        ((p7) wi4.a.f392260a).s(intent2, context);
        eVar.f(null);
    }
}
