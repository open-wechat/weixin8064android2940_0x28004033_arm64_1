package da3;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class r1 implements y50.l0 {

    /* renamed from: b */
    public p1 f209513b;

    /* renamed from: c */
    public y50.k0 f209514c;

    /* renamed from: d */
    public final xu0.h f209515d = new o1(this);

    /* renamed from: e */
    public final q3 f209516e = new q3(Looper.getMainLooper());

    /* renamed from: a */
    public final rj.j f209512a = new mn0.h(5, r1.class);

    /* JADX WARN: Removed duplicated region for block: B:114:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(ia3.a r23, com.tencent.mm.pluginsdk.ui.applet.CdnImageView r24, android.content.Context r25, boolean r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: da3.r1.a(ia3.a, com.tencent.mm.pluginsdk.ui.applet.CdnImageView, android.content.Context, boolean, boolean):void");
    }

    public void b(iv0.r rVar, CdnImageView cdnImageView, Context context, boolean z16, boolean z17) {
        if (rVar == null || cdnImageView == null) {
            return;
        }
        ia3.a aVar = new ia3.a();
        String str = rVar.f272608e;
        aVar.field_musicId = str;
        aVar.field_originMusicId = str;
        aVar.field_musicType = rVar.f272607d;
        aVar.field_songAlbum = rVar.f272612i;
        aVar.field_songAlbumType = rVar.f272621u;
        aVar.field_songAlbumLocalPath = rVar.f272618r;
        aVar.field_songAlbumUrl = rVar.f272613m;
        if (TextUtils.isEmpty(aVar.field_songLyric) && !TextUtils.isEmpty(rVar.f272617q)) {
            aVar.field_songLyric = rVar.f272617q;
        }
        aVar.field_songSnsShareUser = rVar.f272626z;
        if (TextUtils.isEmpty(aVar.field_songHAlbumUrl) && !x8.K0(rVar.f272624x)) {
            aVar.field_songHAlbumUrl = rVar.f272624x;
        }
        a(aVar, cdnImageView, context, z16, z17);
    }

    public final void c(ia3.a aVar, Bitmap bitmap) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.MusicImageLoader", "putBitmapToCache %s", aVar.field_musicId);
        ((mn0.h) this.f209512a).put(aVar.field_musicId, bitmap);
    }
}
