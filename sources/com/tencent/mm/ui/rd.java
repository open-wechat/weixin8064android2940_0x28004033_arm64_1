package com.tencent.mm.ui;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.platformtools.ExportFileUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes13.dex */
public class rd implements vj.s7 {

    /* renamed from: a */
    public final /* synthetic */ int f196436a;

    /* renamed from: b */
    public final /* synthetic */ MMNewPhotoEditUI f196437b;

    public rd(MMNewPhotoEditUI mMNewPhotoEditUI, int i16) {
        this.f196437b = mMNewPhotoEditUI;
        this.f196436a = i16;
    }

    @Override // vj.s7
    public void a(Exception exc) {
        int i16 = MMNewPhotoEditUI.f185326u;
        MMNewPhotoEditUI mMNewPhotoEditUI = this.f196437b;
        mMNewPhotoEditUI.N6(false);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNewPhotoEditUI", "[onRefreshed] %s", exc);
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, mMNewPhotoEditUI.getResources().getString(R.string.c1s), 1).show();
        mMNewPhotoEditUI.setResult(0);
        mMNewPhotoEditUI.finish();
    }

    @Override // vj.s7
    public void b(Bitmap bitmap, boolean z16) {
        MMNewPhotoEditUI mMNewPhotoEditUI = this.f196437b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNewPhotoEditUI", "[onSuccess] w:%s h:%s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        try {
            String strL = vj0.b.L();
            if (!com.tencent.mm.vfs.w6.k(strL)) {
                com.tencent.mm.vfs.w6.v(strL);
            }
            String str = strL + String.format(Locale.US, "%s%d.%s", "mmexport", Long.valueOf(System.currentTimeMillis()), "jpg");
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, str, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNewPhotoEditUI", "[onSuccess] photoPath:%s", str);
            PhotoEditProxy photoEditProxy = mMNewPhotoEditUI.f185336q;
            String str2 = mMNewPhotoEditUI.f185328f;
            long j16 = mMNewPhotoEditUI.f185329g;
            ((fs4.n) mMNewPhotoEditUI.f185327e.b()).getClass();
            ArtistCacheManager artistCacheManagerA = ArtistCacheManager.a();
            gk.a aVar = gk.a.EMOJI_AND_TEXT;
            String str3 = ((ul.g) artistCacheManagerA.c(aVar)).d(true, ",")[0];
            ((fs4.n) mMNewPhotoEditUI.f185327e.b()).getClass();
            photoEditProxy.recordImage(str2, str, j16, str3, ((ul.g) ArtistCacheManager.a().c(aVar)).d(true, "||")[1]);
            mMNewPhotoEditUI.f185331i = str;
            if (mMNewPhotoEditUI.f185332m) {
                mt4.c.f(str, mMNewPhotoEditUI);
            }
            int i16 = this.f196436a;
            if (i16 == 2) {
                n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
                AppCompatActivity context = mMNewPhotoEditUI.getContext();
                ((m70.g) b0Var).getClass();
                ExportFileUtil.b(context, str, null);
                ((ArrayList) mMNewPhotoEditUI.f185337r).add(str);
            }
            if (i16 != 0 && !bitmap.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNewPhotoEditUI", "bitmap recycle %s", bitmap.toString());
                bitmap.recycle();
            }
            int i17 = mMNewPhotoEditUI.f185333n;
            if (i17 != 291 && i17 != 293) {
                MMNewPhotoEditUI.M6(mMNewPhotoEditUI, str);
                return;
            }
            if (i16 == 0) {
                MMNewPhotoEditUI.K6(mMNewPhotoEditUI, str);
                mMNewPhotoEditUI.N6(false);
                MMNewPhotoEditUI.L6(mMNewPhotoEditUI, 1);
            } else {
                if (i16 == 1) {
                    mMNewPhotoEditUI.f185336q.doFav(str);
                    MMNewPhotoEditUI.L6(mMNewPhotoEditUI, 2);
                    co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, mMNewPhotoEditUI.getString(R.string.c9o), 1).show();
                    mMNewPhotoEditUI.N6(false);
                    mMNewPhotoEditUI.finish();
                    return;
                }
                if (i16 == 2) {
                    co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, mMNewPhotoEditUI.getString(R.string.c62, mt4.c.d()), 1).show();
                    MMNewPhotoEditUI.L6(mMNewPhotoEditUI, 3);
                    mMNewPhotoEditUI.N6(false);
                    mMNewPhotoEditUI.finish();
                }
            }
        } catch (IOException e16) {
            a(e16);
        }
    }
}
