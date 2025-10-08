package bh3;

import android.os.Looper;
import com.tencent.mm.autogen.events.NeedVerifyQQEvent;
import com.tencent.mm.plugin.qqmail.ui.CompressPreviewUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import dl.nk;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class w0 extends ug3.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CompressPreviewUI f16139a;

    public w0(CompressPreviewUI compressPreviewUI) {
        this.f16139a = compressPreviewUI;
    }

    @Override // ug3.j
    public void b(int i16, String str) {
        CompressPreviewUI compressPreviewUI = this.f16139a;
        if (i16 != -5) {
            compressPreviewUI.f145652q.setVisibility(8);
            compressPreviewUI.f145651p.setVisibility(0);
            compressPreviewUI.f145650o.setVisibility(8);
            return;
        }
        m3 m3Var = compressPreviewUI.f145647i;
        m3Var.f16053d = new v0(this);
        NeedVerifyQQEvent needVerifyQQEvent = new NeedVerifyQQEvent();
        nk nkVar = needVerifyQQEvent.f51862g;
        nkVar.f213674a = m3Var.f16054e;
        nkVar.f213675b = new j3(m3Var, needVerifyQQEvent);
        needVerifyQQEvent.b(Looper.myLooper());
    }

    @Override // ug3.j
    public void d(String str, Map map) throws UnsupportedEncodingException {
        String str2;
        w0 w0Var = this;
        Map map2 = map;
        String str3 = (String) map2.get(".Response.result.compressfilepath");
        CompressPreviewUI compressPreviewUI = w0Var.f16139a;
        compressPreviewUI.f145649n = str3;
        int i16 = 0;
        int iO = x8.O((String) map2.get(".Response.result.filelist.count"), 0);
        int i17 = 0;
        while (i17 < iO) {
            try {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(".Response.result.filelist.list.item");
                sb6.append(i17 > 0 ? Integer.valueOf(i17) : "");
                String string = sb6.toString();
                String str4 = (String) map2.get(string + ".path");
                if (str4 != null) {
                    String strDecode = URLDecoder.decode(str4, ProtocolPackage.ServerEncoding);
                    String str5 = (String) map2.get(string + ".parentpath");
                    int iO2 = x8.O((String) map2.get(string + ".size"), i16);
                    int iO3 = x8.O((String) map2.get(string + ".type"), i16);
                    boolean zEquals = ((String) map2.get(string + ".preview")).equals("1");
                    String str6 = (String) map2.get(string + ".name");
                    CompressPreviewUI compressPreviewUI2 = w0Var.f16139a;
                    List list = compressPreviewUI2.f145648m;
                    if (iO2 == 0) {
                        str2 = "";
                    } else {
                        str2 = "(" + x8.e0(iO2) + ")";
                    }
                    ((ArrayList) list).add(new x0(compressPreviewUI2, strDecode, str6, str5, iO3, str2, zEquals));
                }
                i17++;
                w0Var = this;
                map2 = map;
                i16 = 0;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CompressPreviewUI", e16, "", new Object[0]);
            }
        }
        compressPreviewUI.L6("");
    }
}
