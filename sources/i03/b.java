package i03;

import bv4.n0;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.libwxaudio.WxAudioNative;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import i40.g0;

/* loaded from: classes8.dex */
public class b implements WxAudioNative.NativeCallBackInterface {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f265987a;

    public b(c cVar) {
        this.f265987a = cVar;
    }

    @Override // com.tencent.mm.libwxaudio.WxAudioNative.NativeCallBackInterface
    public String getFilePath(String str) {
        boolean zJc = ((i) ((g0) n0.c(g0.class))).Jc(str);
        c cVar = this.f265987a;
        if (zJc) {
            String strQb = ((i) ((g0) n0.c(g0.class))).Qb(cVar.f265991b, cVar.f265993d, str);
            if (w6.k(strQb)) {
                return strQb;
            }
        } else {
            if (w6.k(str)) {
                return str;
            }
            if (w6.k(cVar.f265992c + str)) {
                return cVar.f265992c + str;
            }
        }
        m2.e("MicroMsg.LiteAppAudioBinding", "LiteApp audio file not exist in %s", str);
        return "";
    }

    @Override // com.tencent.mm.libwxaudio.WxAudioNative.NativeCallBackInterface
    public void onCallBack(long j16, String str) {
    }
}
