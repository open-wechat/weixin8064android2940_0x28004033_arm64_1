package d12;

import b45.j2;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;
import com.tencent.mm.plugin.favorite.ui.FavOpenApiEntry;
import com.tencent.mm.pluginsdk.model.app.d5;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public class d implements j2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f207454a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WXMusicVideoObject f207455b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FavOpenApiEntry f207456c;

    public d(FavOpenApiEntry favOpenApiEntry, WXMediaMessage wXMediaMessage, WXMusicVideoObject wXMusicVideoObject) {
        this.f207456c = favOpenApiEntry;
        this.f207454a = wXMediaMessage;
        this.f207455b = wXMusicVideoObject;
    }

    @Override // b45.j2
    public void a(String str, boolean z16) throws NoSuchAlgorithmException {
        FavOpenApiEntry favOpenApiEntry = this.f207456c;
        if (!z16) {
            m2.e("MicroMsg.FavOpenApiEntry", "thumb img CDN upload fail!", null);
            d5.c(favOpenApiEntry, d5.a(favOpenApiEntry.getIntent().getExtras(), -1), true, false);
            favOpenApiEntry.finish();
        } else {
            WXMusicVideoObject wXMusicVideoObject = this.f207455b;
            WXMediaMessage wXMediaMessage = this.f207454a;
            wXMediaMessage.mediaObject = wXMusicVideoObject;
            int i16 = FavOpenApiEntry.f95973p;
            favOpenApiEntry.L6(wXMediaMessage, str);
        }
    }
}
