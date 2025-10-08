package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.util.Log;
import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.tencentmap.mapsdk.maps.model.Language;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaSource;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaTileProvider;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes11.dex */
public final class sq extends OverSeaTileProvider {

    /* renamed from: a */
    private sx f32941a;

    /* renamed from: b */
    private hg f32942b;

    /* renamed from: c */
    private Language f32943c;

    /* renamed from: d */
    private OverSeaSource f32944d;

    /* renamed from: com.tencent.mapsdk.internal.sq$1 */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f32945a;

        static {
            int[] iArr = new int[OverSeaSource.values().length];
            f32945a = iArr;
            try {
                iArr[OverSeaSource.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32945a[OverSeaSource.SPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public sq(sx sxVar, OverSeaSource overSeaSource, hg hgVar) {
        super(sxVar.f32979a, sxVar.f32982d);
        this.f32943c = Language.zh;
        this.f32942b = hgVar;
        this.f32944d = overSeaSource;
        this.f32941a = sxVar;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.OverSeaTileProvider
    public final Bitmap getLogo(boolean z16) {
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.UrlTileProvider
    public final URL getTileUrl(int i16, int i17, int i18) {
        sx sxVar = this.f32941a;
        String strName = this.f32943c.name();
        String str = sxVar.f32983e;
        int[] iArr = sxVar.f32984f;
        String strReplaceFirst = (iArr.length == 0 ? str.replaceFirst("\\{range\\}", "") : str.replaceFirst("\\{range\\}", Integer.toString(sx.a(i16 + i17, iArr.length)))).replaceFirst("\\{z\\}", Integer.toString(i18)).replaceFirst("\\{x\\}", Integer.toString(i16)).replaceFirst("\\{y\\}", Integer.toString(i17)).replaceFirst("\\{style\\}", Integer.toString(sxVar.f32980b)).replaceFirst("\\{scene\\}", Integer.toString(sxVar.f32981c)).replaceFirst("\\{version\\}", Integer.toString(sxVar.f32982d)).replaceFirst("\\{ch\\}", strName);
        if (strReplaceFirst != null) {
            LogUtil.c(kx.f31646i, "\u8bf7\u6c42\u6d77\u5916\u56fe\u74e6\u7247\uff1a".concat(strReplaceFirst));
            try {
                return new URL(strReplaceFirst);
            } catch (MalformedURLException e16) {
                LogUtil.d(Log.getStackTraceString(e16));
            }
        }
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.OverSeaTileProvider
    public final boolean onLanguageChange(Language language) {
        this.f32943c = language;
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.UrlTileProvider
    public final NetResponse requestTileData(String str) {
        NetResponse netResponseDoGet = NetManager.getInstance().builder().url(str).doGet();
        byte[] bArr = netResponseDoGet != null ? netResponseDoGet.data : null;
        if (bArr != null && bArr.length != 0 && this.f32942b != null) {
            int i16 = AnonymousClass1.f32945a[this.f32944d.ordinal()];
            if (i16 == 1) {
                this.f32942b.b().f31175a++;
            } else if (i16 == 2) {
                this.f32942b.b().f31176b++;
            }
        }
        return netResponseDoGet;
    }
}
