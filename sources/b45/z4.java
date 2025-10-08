package b45;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class z4 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ String f12491d;

    /* renamed from: e */
    public final /* synthetic */ WXMediaMessage f12492e;

    /* renamed from: f */
    public final /* synthetic */ List f12493f;

    /* renamed from: g */
    public final /* synthetic */ SendAppMessageWrapperUI f12494g;

    public z4(SendAppMessageWrapperUI sendAppMessageWrapperUI, String str, WXMediaMessage wXMediaMessage, List list) {
        this.f12494g = sendAppMessageWrapperUI;
        this.f12491d = str;
        this.f12492e = wXMediaMessage;
        this.f12493f = list;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        String str2 = this.f12491d;
        if (i16 == 0 && gVar != null && gVar.field_retCode == 0) {
            Bitmap bitmap = null;
            try {
                if (com.tencent.mm.vfs.w6.k(str2)) {
                    InputStream inputStreamF = com.tencent.mm.vfs.w6.F(str2);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(inputStreamF);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/transmit/SendAppMessageWrapperUI$17", "callback", "(Ljava/lang/String;ILcom/tencent/mm/cdn/keep_ProgressInfo;Lcom/tencent/mm/cdn/keep_SceneResult;Z)I", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList.get(0));
                    ie0.a.e(obj, bitmapDecodeStream, "com/tencent/mm/ui/transmit/SendAppMessageWrapperUI$17", "callback", "(Ljava/lang/String;ILcom/tencent/mm/cdn/keep_ProgressInfo;Lcom/tencent/mm/cdn/keep_SceneResult;Z)I", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                    bitmap = bitmapDecodeStream;
                }
            } catch (FileNotFoundException unused) {
            }
            WXMediaMessage wXMediaMessage = this.f12492e;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                wXMediaMessage.thumbData = byteArrayOutputStream.toByteArray();
            }
            int i17 = SendAppMessageWrapperUI.C;
            this.f12494g.Y6(this.f12493f, wXMediaMessage);
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
