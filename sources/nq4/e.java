package nq4;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ds.i0;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import rj.k;

/* loaded from: classes7.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f313362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f313363e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f313364f;

    public e(Context context, Bundle bundle, d dVar) {
        this.f313362d = context;
        this.f313363e = bundle;
        this.f313364f = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException, IOException {
        i iVar = i.f313373a;
        d dVar = this.f313364f;
        Bundle bundle = this.f313363e;
        int i16 = bundle.getInt("verify_ability", 1);
        m2.j("MicroMsg.WxImeHelper", "verifyFile verifyAbility:" + i16, null);
        if (i16 == 1) {
            String string = bundle.getString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
            if (!x8.W0(Uri.parse(string))) {
                d.b(dVar, 3L, null, null, 6, null);
                m2.s("MicroMsg.WxImeHelper", "verifyFile: VERIFY_ABILITY_FOR_FILE_PROVIDER isUriSafeToBeCopySrc false: no safe", null);
                return;
            }
            ((cs.c) ((i0) n0.c(i0.class))).getClass();
            if (w.d(string)) {
                d.b(dVar, 0L, null, null, 6, null);
                m2.s("MicroMsg.WxImeHelper", "verifyFile: VERIFY_ABILITY_FOR_FILE_PROVIDER success", null);
                return;
            } else {
                d.b(dVar, 3L, null, null, 6, null);
                m2.s("MicroMsg.WxImeHelper", "verifyFile: VERIFY_ABILITY_FOR_FILE_PROVIDER checkFileValid is false ", null);
                return;
            }
        }
        if (i16 != 2) {
            d.b(dVar, -1L, null, null, 6, null);
            m2.s("MicroMsg.WxImeHelper", "verifyFile UNKNOWN_ERR", null);
            return;
        }
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable("pfd");
        String string2 = bundle.getString("content", "");
        if (parcelFileDescriptor != null) {
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i17 = fileInputStream.read(bArr);
                if (i17 <= 0) {
                    break;
                } else {
                    byteArrayOutputStream.write(bArr, 0, i17);
                }
            }
            fileInputStream.close();
            byteArrayOutputStream.close();
            parcelFileDescriptor.close();
            String strG = k.g(byteArrayOutputStream.toByteArray());
            Bundle bundle2 = dVar.f313360c;
            if (bundle2 != null) {
                bundle2.remove("pfd");
            }
            m2.j("MicroMsg.WxImeHelper", "verifyFile contentMd5:" + string2 + ", generateMd5:" + strG, null);
            if (x8.D0(string2, strG)) {
                d.b(dVar, 0L, null, null, 6, null);
                m2.s("MicroMsg.WxImeHelper", "verifyFile: VERIFY_ABILITY_FOR_PARCEL_FILE_DESCRIPTOR success", null);
            } else {
                d.b(dVar, 5L, null, null, 6, null);
                m2.s("MicroMsg.WxImeHelper", "verifyFile: VERIFY_ABILITY_FOR_PARCEL_FILE_DESCRIPTOR checkFileValid is false ", null);
            }
        }
    }
}
