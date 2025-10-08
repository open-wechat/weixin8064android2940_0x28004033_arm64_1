package uv2;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import d30.y;
import d30.z;
import dl.jt;
import dl.mt;
import ds.i0;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import nt0.b2;
import tw4.e1;

/* loaded from: classes7.dex */
public final class e implements y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f376245a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f376246b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f376247c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f376248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f376249e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f376250f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f376251g;

    public e(i iVar, MMFragmentActivity mMFragmentActivity, String str, String str2, String str3, HashMap map, String str4) {
        this.f376245a = iVar;
        this.f376246b = mMFragmentActivity;
        this.f376247c = str;
        this.f376248d = str2;
        this.f376249e = str3;
        this.f376250f = map;
        this.f376251g = str4;
    }

    @Override // d30.y
    public final void a(Bitmap bitmap, byte[] bArr) {
        String str = this.f376249e;
        o.d(str);
        i iVar = this.f376245a;
        iVar.getClass();
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        String str2 = this.f376247c;
        wXWebpageObject.webpageUrl = str2;
        wXMediaMessage.mediaObject = wXWebpageObject;
        HashMap map = this.f376250f;
        String str3 = (String) map.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (str3 == null) {
            str3 = "";
        }
        wXMediaMessage.title = str3;
        wXMediaMessage.description = (String) map.get("desc");
        Bitmap bitmapFa = ((c30.i) ((z) n0.c(z.class))).fa(this.f376248d);
        if (bitmapFa != null && !bitmapFa.isRecycled()) {
            m2.j("MiniGameVideoShareProcessor", "gamelog.share , share video ,thumb image is not null", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapFa.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            wXMediaMessage.thumbData = byteArrayOutputStream.toByteArray();
        }
        i0 i0Var = (i0) n0.c(i0.class);
        String str4 = iVar.f376261a.f386084a;
        ((cs.c) i0Var).getClass();
        m mVarG = w.g(str4);
        SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
        jt jtVar = sendAppMsgEvent.f52091g;
        jtVar.f213309a = wXMediaMessage;
        jtVar.f213310b = "wx62d9035fd4fd2059";
        jtVar.f213311c = mVarG != null ? mVarG.field_appName : "";
        jtVar.f213312d = str;
        jtVar.f213313e = 2;
        jtVar.f213316h = null;
        jtVar.f213317i = str2;
        jtVar.f213318j = str2;
        sendAppMsgEvent.e();
        String str5 = this.f376251g;
        if (!x8.K0(str5)) {
            SendMsgEvent sendMsgEvent = new SendMsgEvent();
            mt mtVar = sendMsgEvent.f52094g;
            mtVar.f213611a = str;
            mtVar.f213612b = str5;
            mtVar.f213613c = b2.A(str);
            mtVar.f213614d = 0;
            sendMsgEvent.e();
        }
        MMFragmentActivity mMFragmentActivity = this.f376246b;
        e1.S(mMFragmentActivity, mMFragmentActivity.getResources().getString(R.string.f46532yi));
        a aVar = iVar.f376263c;
        if (aVar != null) {
            aVar.onSuccess();
        }
        m2.j("MiniGameVideoShareProcessor", "gamelog.share , share video ,shareToFriend success", null);
    }
}
